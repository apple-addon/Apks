package p352Qg;

import p393Sg.C6201a;
import p393Sg.C6203c;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Qg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4798i implements InterfaceC4802m {

    /* JADX INFO: renamed from: a */
    public final C4803n f16046a;

    /* JADX INFO: renamed from: b */
    public final C7202l<AbstractC4800k> f16047b;

    public C4798i(C4803n c4803n, C7202l<AbstractC4800k> c7202l) {
        this.f16046a = c4803n;
        this.f16047b = c7202l;
    }

    @Override // p352Qg.InterfaceC4802m
    /* JADX INFO: renamed from: a */
    public final boolean mo7080a(Exception exc) {
        this.f16047b.m9687c(exc);
        return true;
    }

    @Override // p352Qg.InterfaceC4802m
    /* JADX INFO: renamed from: b */
    public final boolean mo7081b(C6201a c6201a) {
        if (c6201a.mo8471f() != C6203c.a.REGISTERED || this.f16046a.m7083a(c6201a)) {
            return false;
        }
        String str = c6201a.f20890d;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f16047b.m9686b(new C4790a(str, c6201a.f20892f, c6201a.f20893g));
        return true;
    }
}
