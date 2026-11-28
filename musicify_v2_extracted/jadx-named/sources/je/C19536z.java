package je;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import ne.AbstractBinderC20817K;
import ne.C20816J;
import ne.C20856m;
import ne.InterfaceC20818L;
import ve.BinderC23744b;

/* JADX INFO: renamed from: je.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19536z {

    /* JADX INFO: renamed from: a */
    public static final BinderC19529s f62769a;

    /* JADX INFO: renamed from: b */
    public static final BinderC19530t f62770b;

    /* JADX INFO: renamed from: c */
    public static volatile InterfaceC20818L f62771c;

    /* JADX INFO: renamed from: d */
    public static final Object f62772d;

    /* JADX INFO: renamed from: e */
    public static Context f62773e;

    static {
        new BinderC19525o(AbstractBinderC19531u.m25898j1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));
        new BinderC19526p(AbstractBinderC19531u.m25898j1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));
        new BinderC19527q(AbstractBinderC19531u.m25898j1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new BinderC19528r(AbstractBinderC19531u.m25898j1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f62769a = new BinderC19529s(AbstractBinderC19531u.m25898j1("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f62770b = new BinderC19530t(AbstractBinderC19531u.m25898j1("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        f62772d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static void m25902a() throws DynamiteModule.C16482a {
        InterfaceC20818L c20816j;
        if (f62771c != null) {
            return;
        }
        C20856m.m27427h(f62773e);
        synchronized (f62772d) {
            try {
                if (f62771c == null) {
                    IBinder iBinderM20361b = DynamiteModule.m20355c(f62773e, DynamiteModule.f54281d, "com.google.android.gms.googlecertificates").m20361b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i10 = AbstractBinderC20817K.f67570f;
                    if (iBinderM20361b == null) {
                        c20816j = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderM20361b.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        c20816j = iInterfaceQueryLocalInterface instanceof InterfaceC20818L ? (InterfaceC20818L) iInterfaceQueryLocalInterface : new C20816J(iBinderM20361b, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
                    }
                    f62771c = c20816j;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static C19510H m25903b(String str, BinderC19532v binderC19532v, boolean z10, boolean z11) {
        try {
            m25902a();
            C20856m.m27427h(f62773e);
            try {
                return f62771c.mo27392h3(new C19507E(str, binderC19532v, z10, z11), new BinderC23744b(f62773e.getPackageManager())) ? C19510H.f62723c : new C19509G(new CallableC19533w(z10, str, binderC19532v));
            } catch (RemoteException e10) {
                return C19510H.m25879c("module call", e10);
            }
        } catch (DynamiteModule.C16482a e11) {
            return C19510H.m25879c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }
}
