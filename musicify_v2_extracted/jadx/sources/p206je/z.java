package p206je;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import p283ne.C5538m;
import p283ne.J;
import p283ne.K;
import p283ne.L;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f61180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f61181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile L f61182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f61183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f61184e;

    static {
        new o(u.j1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));
        new p(u.j1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));
        new q(u.j1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new r(u.j1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f61180a = new s(u.j1("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f61181b = new t(u.j1("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        f61183d = new Object();
    }

    public static void a() throws DynamiteModule.a {
        L j10;
        if (f61182c != null) {
            return;
        }
        C5538m.h(f61184e);
        synchronized (f61183d) {
            try {
                if (f61182c == null) {
                    IBinder iBinderB = DynamiteModule.c(f61184e, DynamiteModule.f52846d, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i10 = K.f65914f;
                    if (iBinderB == null) {
                        j10 = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        j10 = iInterfaceQueryLocalInterface instanceof L ? (L) iInterfaceQueryLocalInterface : new J(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
                    }
                    f61182c = j10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    public static H b(String str, v vVar, boolean z10, boolean z11) {
        try {
            a();
            C5538m.h(f61184e);
            try {
                return f61182c.h3(new E(str, vVar, z10, z11), new b(f61184e.getPackageManager())) ? H.f61134c : new G(new w(z10, str, vVar));
            } catch (RemoteException e10) {
                return H.c("module call", e10);
            }
        } catch (DynamiteModule.a e11) {
            return H.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }
}
