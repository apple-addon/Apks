package p540a1;

import p295O1.EnumC4300n;
import p438V0.C7018z;
import p438V0.InterfaceC6991f0;
import p478X0.InterfaceC7568e;
import p518Z0.AbstractC8041c;
import p902ui.C23539j;

/* JADX INFO: renamed from: a1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8369d extends AbstractC8041c {

    /* JADX INFO: renamed from: f */
    public final InterfaceC6991f0 f29052f;

    /* JADX INFO: renamed from: g */
    public final C8375j f29053g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC8371f f29054h;

    /* JADX INFO: renamed from: j */
    public float f29055j = 1.0f;

    /* JADX INFO: renamed from: k */
    public C7018z f29056k;

    public C8369d(InterfaceC6991f0 interfaceC6991f0, C8375j c8375j, InterfaceC8371f interfaceC8371f) {
        this.f29052f = interfaceC6991f0;
        this.f29053g = c8375j;
        this.f29054h = interfaceC8371f;
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: a */
    public final boolean mo1179a(float f10) {
        this.f29055j = f10;
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: b */
    public final boolean mo1180b(C7018z c7018z) {
        this.f29056k = c7018z;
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
        C8370e c8370eMo10889d = this.f29054h.mo10889d(this.f29052f, interfaceC7568e.mo10050c(), interfaceC7568e.getLayoutDirection(), interfaceC7568e, this.f29053g);
        C8375j c8375j = c8370eMo10889d.f29057i;
        C8375j c8375j2 = this.f29053g;
        float fMo6312A1 = interfaceC7568e.mo6312A1(Float.intBitsToFloat((int) (c8375j2.f29076c >> 32)));
        float fMo6312A2 = interfaceC7568e.mo6312A1(Float.intBitsToFloat((int) (c8375j2.f29076c & 4294967295L)));
        interfaceC7568e.mo10004E1().f25717a.mo10027a(fMo6312A1, fMo6312A2);
        try {
            c8370eMo10889d.m10895b(interfaceC7568e, this.f29056k, interfaceC7568e.mo10050c(), c8375j.f29078e, C23539j.m29859g(this.f29055j * c8375j.f29079f, 0.0f, 1.0f), c8375j.f29077d);
        } finally {
            interfaceC7568e.mo10004E1().f25717a.mo10027a(-fMo6312A1, -fMo6312A2);
        }
    }
}
