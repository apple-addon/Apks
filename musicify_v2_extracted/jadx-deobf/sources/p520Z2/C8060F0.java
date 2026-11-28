package p520Z2;

import android.content.Context;
import bi.C10085x;
import java.io.File;
import p035Bd.C0354c;
import p149Gj.C1722m;
import p149Gj.C1725p;
import p194J2.C2443a;
import p215K2.C3099P;
import p215K2.C3119f;
import p215K2.C3133m;
import p236L2.C3440a;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p574c3.C10126f;
import p574c3.C10132l;
import p726k3.InterfaceC19671g;

/* JADX INFO: renamed from: Z2.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8060F0 implements InterfaceC19671g<C10126f> {

    /* JADX INFO: renamed from: a */
    public static final C8060F0 f28036a = new C8060F0();

    @Override // p726k3.InterfaceC19671g
    /* JADX INFO: renamed from: a */
    public final File mo10613a(Context context, String str) {
        return C2443a.m3841d(context, str);
    }

    @Override // p726k3.InterfaceC19671g
    /* JADX INFO: renamed from: b */
    public final Object mo10614b(Context context, String str) {
        C10132l c10132l = C10132l.f37127a;
        C1722m c1722m = new C1722m(context, 2, str);
        C10085x c10085x = C10085x.f36819a;
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()));
        return new C3133m(new C3099P(c10132l, c1722m), C0354c.m568l(new C3119f(c10085x, null)), new C3440a(), c6877dM6142a);
    }
}
