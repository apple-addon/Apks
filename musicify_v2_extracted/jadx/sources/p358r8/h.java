package p358r8;

import android.security.keystore.KeyGenParameterSpec;
import com.google.android.gms.internal.measurement.C4609h0;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;
import p042bi.n;
import p042bi.p;
import p042bi.x;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f74871a = new h();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b STRONGBOX;
        public static final b TEE;

        static {
            b bVar = new b("STRONGBOX", 0);
            STRONGBOX = bVar;
            b bVar2 = new b("TEE", 1);
            TEE = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends Exception {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    public static Object a(byte[] bArr, b backing) {
        try {
            String str = "ka_probe_" + UUID.randomUUID();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            ?? arrayList = 0;
            keyStore.load(null);
            try {
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(str, 4).setAttestationChallenge(bArr).setDigests("SHA-256").setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setIsStrongBoxBacked(backing == b.STRONGBOX).build();
                l.f(keyGenParameterSpecBuild, "build(...)");
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                keyPairGenerator.initialize(keyGenParameterSpecBuild);
                keyPairGenerator.generateKeyPair();
                Certificate[] certificateChain = keyStore.getCertificateChain(str);
                if (certificateChain != null) {
                    arrayList = new ArrayList();
                    for (Certificate certificate : certificateChain) {
                        if (certificate instanceof X509Certificate) {
                            arrayList.add(certificate);
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = x.f36258a;
                }
                if (arrayList.isEmpty()) {
                    l.g(backing, "backing");
                    throw new d(backing + " keystore returned no chain for the probe key");
                }
                if (((X509Certificate) arrayList.get(0)).getExtensionValue("1.3.6.1.4.1.11129.2.1.17") == null) {
                    int size = arrayList.size();
                    l.g(backing, "backing");
                    throw new e(backing + " leaf has no attestation extension (" + size + "-cert chain)");
                }
                Iterable iterable = (Iterable) arrayList;
                ArrayList arrayList2 = new ArrayList(p.A(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((X509Certificate) it.next()).getEncoded());
                }
                l.g(backing, "backing");
                a aVar = new a();
                try {
                    keyStore.deleteEntry(str);
                    Unit unit = Unit.f62964a;
                    return aVar;
                } catch (Throwable th2) {
                    r.a(th2);
                    return aVar;
                }
            } catch (Throwable th3) {
                try {
                    keyStore.deleteEntry(str);
                    Unit unit2 = Unit.f62964a;
                } catch (Throwable th4) {
                    r.a(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            return r.a(th5);
        }
    }

    public static List b() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        Object objA = a(bArr, b.STRONGBOX);
        boolean z10 = objA instanceof q.a;
        x xVar = x.f36258a;
        if (z10) {
            Object objA2 = a(bArr, b.TEE);
            if (objA2 instanceof q.a) {
                List<Throwable> listP = n.P(new Throwable[]{q.a(objA), q.a(objA2)});
                ArrayList arrayList = new ArrayList(p.A(listP, 10));
                for (Throwable cause : listP) {
                    l.g(cause, "cause");
                    c cVar = new c(cause.toString(), cause);
                    StackTraceElement[] stackTraceElementArr = {new StackTraceElement(h.class.getName(), cause.getClass().getSimpleName(), "KeyAttestation.kt", 0)};
                    StackTraceElement[] stackTrace = cVar.getStackTrace();
                    l.f(stackTrace, "getStackTrace(...)");
                    cVar.setStackTrace((StackTraceElement[]) C5335f0.F(stackTraceElementArr, stackTrace));
                    arrayList.add(cVar);
                }
                return arrayList;
            }
        }
        return xVar;
    }
}
