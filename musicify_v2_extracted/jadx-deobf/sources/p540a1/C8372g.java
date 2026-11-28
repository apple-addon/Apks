package p540a1;

import p295O1.EnumC4300n;
import p438V0.C7018z;
import p438V0.InterfaceC6991f0;
import p478X0.InterfaceC7568e;
import p518Z0.AbstractC8041c;
import p902ui.C23539j;

/* JADX INFO: renamed from: a1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8372g extends AbstractC8041c {

    /* JADX INFO: renamed from: f */
    public final InterfaceC6991f0 f29063f;

    /* JADX INFO: renamed from: g */
    public final C8375j f29064g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC8374i f29065h;

    /* JADX INFO: renamed from: j */
    public float f29066j = 1.0f;

    /* JADX INFO: renamed from: k */
    public C7018z f29067k;

    public C8372g(InterfaceC6991f0 interfaceC6991f0, C8375j c8375j, InterfaceC8374i interfaceC8374i) {
        this.f29063f = interfaceC6991f0;
        this.f29064g = c8375j;
        this.f29065h = interfaceC8374i;
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: a */
    public final boolean mo1179a(float f10) {
        this.f29066j = f10;
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: b */
    public final boolean mo1180b(C7018z c7018z) {
        this.f29067k = c7018z;
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: h */
    public final long mo1185h() {
        return 9205357640488583168L;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: i */
    public final void mo1186i(InterfaceC7568e interfaceC7568e) {
        C8373h c8373hMo10887b = this.f29065h.mo10887b(this.f29063f, interfaceC7568e.mo10050c(), interfaceC7568e.getLayoutDirection(), interfaceC7568e, this.f29064g);
        C7018z c7018z = this.f29067k;
        long jMo10050c = interfaceC7568e.mo10050c();
        C8375j c8375j = this.f29064g;
        c8373hMo10887b.m10895b(interfaceC7568e, c7018z, jMo10050c, c8375j.f29078e, C23539j.m29859g(this.f29066j * c8375j.f29079f, 0.0f, 1.0f), c8375j.f29077d);
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: c */
    public final void mo1181c(EnumC4300n enumC4300n) {
    }
}
