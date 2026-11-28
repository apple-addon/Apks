package Wi;

import Ki.C1633f;
import p348qj.C6245h;
import p348qj.InterfaceC6246i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements InterfaceC6246i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ji.g f25130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f25131b;

    public n(Ji.g gVar, m mVar) {
        this.f25130a = gVar;
        this.f25131b = mVar;
    }

    @Override // p348qj.InterfaceC6246i
    public final C6245h a(p087dj.b classId) {
        kotlin.jvm.internal.l.g(classId, "classId");
        m mVar = this.f25131b;
        u uVarA = t.a(this.f25130a, classId, Bf.d.d(mVar.c().f74443c));
        if (uVarA == null) {
            return null;
        }
        C1633f.a(((Ji.f) uVarA).f9412a).equals(classId);
        return mVar.f(uVarA);
    }
}
