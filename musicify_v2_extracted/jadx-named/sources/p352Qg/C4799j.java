package p352Qg;

import p393Sg.C6201a;
import p393Sg.C6203c;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Qg.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4799j implements InterfaceC4802m {

    /* JADX INFO: renamed from: a */
    public final C7202l<String> f16048a;

    public C4799j(C7202l<String> c7202l) {
        this.f16048a = c7202l;
    }

    @Override // p352Qg.InterfaceC4802m
    /* JADX INFO: renamed from: a */
    public final boolean mo7080a(Exception exc) {
        return false;
    }

    @Override // p352Qg.InterfaceC4802m
    /* JADX INFO: renamed from: b */
    public final boolean mo7081b(C6201a c6201a) {
        if (c6201a.mo8471f() != C6203c.a.UNREGISTERED && c6201a.mo8471f() != C6203c.a.REGISTERED && c6201a.mo8471f() != C6203c.a.REGISTER_ERROR) {
            return false;
        }
        this.f16048a.m9688d(c6201a.f20888b);
        return true;
    }
}
