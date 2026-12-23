package btc.wallet.finder;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;

import org.junit.Test;

public class ApplicationTest {

  /** Private key 1 has a well-known address, and needs padding to 64 digits. */
  @Test
  public void privateKeyOneGivesItsKnownAddress() throws Exception {
    Application.generateKeys(); // loads Application, which registers Bouncy Castle
    AlgorithmParameters params = AlgorithmParameters.getInstance("EC", "BC");
    params.init(new ECGenParameterSpec("secp256k1"));
    ECParameterSpec curve = params.getParameterSpec(ECParameterSpec.class);
    KeyFactory factory = KeyFactory.getInstance("EC", "BC");
    KeyPair pair = new KeyPair(
        factory.generatePublic(new ECPublicKeySpec(curve.getGenerator(), curve)),
        factory.generatePrivate(new ECPrivateKeySpec(BigInteger.ONE, curve)));

    assertEquals("0".repeat(63) + "1", Application.getPrivateKey(pair));
    assertEquals("1EHNa6Q4Jz2uvNExL497mE43ikXhwF6kZm", Application.getPublicKey(pair));
  }

  @Test
  public void generatedKeysAreWellFormed() throws Exception {
    KeyPair pair = Application.generateKeys();

    assertEquals(64, Application.getPrivateKey(pair).length());
    assertTrue(Application.getPublicKey(pair).startsWith("1"));
  }
}
