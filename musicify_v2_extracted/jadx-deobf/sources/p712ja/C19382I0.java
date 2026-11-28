package p712ja;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: ja.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19382I0 {

    /* JADX INFO: renamed from: a */
    public static final C19382I0 f62053a = new C19382I0();

    /* JADX INFO: renamed from: ja.I0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C19382I0 c19382i0 = C19382I0.f62053a;
        }
    }

    static {
        C7858c c7858c = C4087Y.f13770a;
        C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()).plus(new a(InterfaceC4046D.a.f13735a)));
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m25684a(String name) {
        C19981l.m26525g(name, "name");
        AbstractC4310e.a<Boolean> aVarM6542a = C4313h.m6542a(name);
        Boolean bool = Boolean.FALSE;
        C19376F0 c19376f0 = new C19376F0(aVarM6542a, null);
        f62053a.getClass();
        C7858c c7858c = C4087Y.f13770a;
        return ((Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19380H0(aVarM6542a, bool, c19376f0, null))).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static final String m25685b(AbstractC4310e.a key) {
        C19981l.m26525g(key, "key");
        C19378G0 c19378g0 = new C19378G0(key, null);
        f62053a.getClass();
        C7858c c7858c = C4087Y.f13770a;
        return (String) C4101g.m6222d(ExecutorC7857b.f26834b, new C19380H0(key, null, c19378g0, null));
    }
}
