package p917vh;

import java.security.Provider;
import java.security.Security;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: vh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23809b {

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f79647a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public static final boolean f79648b;

    static {
        boolean z10 = false;
        try {
            C23808a.m30171a("org.bouncycastle.jce.provider.BouncyCastleProvider");
            z10 = true;
        } catch (C23811d unused) {
        }
        f79648b = z10;
        m30174a();
    }

    /* JADX INFO: renamed from: a */
    public static void m30174a() {
        if (f79648b) {
            AtomicBoolean atomicBoolean = f79647a;
            if (atomicBoolean.get()) {
                return;
            }
            try {
                Class clsM30171a = C23808a.m30171a("org.bouncycastle.jce.provider.BouncyCastleProvider");
                for (Provider provider : Security.getProviders()) {
                    if (clsM30171a.isInstance(provider)) {
                        atomicBoolean.set(true);
                        return;
                    }
                }
                Security.addProvider((Provider) C23808a.m30172b(clsM30171a));
                atomicBoolean.set(true);
            } catch (C23811d unused) {
            }
        }
    }
}
