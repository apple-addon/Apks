package p849r8;

import ai.C8540q;
import ai.C8541r;
import android.security.keystore.KeyGenParameterSpec;
import bi.C10075n;
import bi.C10077p;
import bi.C10085x;
import com.google.android.gms.internal.measurement.C17167h0;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: r8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22930h {

    /* JADX INFO: renamed from: a */
    public static final C22930h f76593a = new C22930h();

    /* JADX INFO: renamed from: r8.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: r8.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

    /* JADX INFO: renamed from: r8.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {
    }

    /* JADX INFO: renamed from: r8.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Exception {
    }

    /* JADX INFO: renamed from: r8.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends Exception {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: a */
    public static Object m29263a(byte[] bArr, b backing) {
        try {
            String str = "ka_probe_" + UUID.randomUUID();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            ?? arrayList = 0;
            keyStore.load(null);
            try {
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(str, 4).setAttestationChallenge(bArr).setDigests("SHA-256").setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setIsStrongBoxBacked(backing == b.STRONGBOX).build();
                C19981l.m26524f(keyGenParameterSpecBuild, "build(...)");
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
                    arrayList = C10085x.f36819a;
                }
                if (arrayList.isEmpty()) {
                    C19981l.m26525g(backing, "backing");
                    throw new d(backing + " keystore returned no chain for the probe key");
                }
                if (((X509Certificate) arrayList.get(0)).getExtensionValue("1.3.6.1.4.1.11129.2.1.17") == null) {
                    int size = arrayList.size();
                    C19981l.m26525g(backing, "backing");
                    throw new e(backing + " leaf has no attestation extension (" + size + "-cert chain)");
                }
                Iterable iterable = (Iterable) arrayList;
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((X509Certificate) it.next()).getEncoded());
                }
                C19981l.m26525g(backing, "backing");
                a aVar = new a();
                try {
                    keyStore.deleteEntry(str);
                    Unit unit = Unit.f64582a;
                    return aVar;
                } catch (Throwable th2) {
                    C8541r.m11033a(th2);
                    return aVar;
                }
            } catch (Throwable th3) {
                try {
                    keyStore.deleteEntry(str);
                    Unit unit2 = Unit.f64582a;
                } catch (Throwable th4) {
                    C8541r.m11033a(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            return C8541r.m11033a(th5);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List m29264b() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        Object objM29263a = m29263a(bArr, b.STRONGBOX);
        boolean z10 = objM29263a instanceof C8540q.a;
        C10085x c10085x = C10085x.f36819a;
        if (z10) {
            Object objM29263a2 = m29263a(bArr, b.TEE);
            if (objM29263a2 instanceof C8540q.a) {
                List<Throwable> listM14356P = C10075n.m14356P(new Throwable[]{C8540q.m11032a(objM29263a), C8540q.m11032a(objM29263a2)});
                ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14356P, 10));
                for (Throwable cause : listM14356P) {
                    C19981l.m26525g(cause, "cause");
                    c cVar = new c(cause.toString(), cause);
                    StackTraceElement[] stackTraceElementArr = {new StackTraceElement(C22930h.class.getName(), cause.getClass().getSimpleName(), "KeyAttestation.kt", 0)};
                    StackTraceElement[] stackTrace = cVar.getStackTrace();
                    C19981l.m26524f(stackTrace, "getStackTrace(...)");
                    cVar.setStackTrace((StackTraceElement[]) C20236f0.m26715F(stackTraceElementArr, stackTrace));
                    arrayList.add(cVar);
                }
                return arrayList;
            }
        }
        return c10085x;
    }
}
