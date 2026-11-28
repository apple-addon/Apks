package p444vh;

import java.security.Provider;
import java.security.Security;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f77883a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f77884b;

    static {
        boolean z10 = false;
        try {
            a.a("org.bouncycastle.jce.provider.BouncyCastleProvider");
            z10 = true;
        } catch (d unused) {
        }
        f77884b = z10;
        a();
    }

    public static void a() {
        if (f77884b) {
            AtomicBoolean atomicBoolean = f77883a;
            if (atomicBoolean.get()) {
                return;
            }
            try {
                Class clsA = a.a("org.bouncycastle.jce.provider.BouncyCastleProvider");
                for (Provider provider : Security.getProviders()) {
                    if (clsA.isInstance(provider)) {
                        atomicBoolean.set(true);
                        return;
                    }
                }
                Security.addProvider((Provider) a.b(clsA));
                atomicBoolean.set(true);
            } catch (d unused) {
            }
        }
    }
}
