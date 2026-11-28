package p437V;

import bi.C10083v;
import com.apple.android.music.library3.C12960X0;
import p293O.EnumC4150D0;
import p457W.InterfaceC7344p;

/* JADX INFO: renamed from: V.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6933e implements InterfaceC7344p {

    /* JADX INFO: renamed from: a */
    public final C6924Z f23419a;

    public C6933e(C6924Z c6924z) {
        this.f23419a = c6924z;
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: a */
    public final int mo8780a() {
        int i10;
        C6924Z c6924z = this.f23419a;
        if (c6924z.m9318i().mo9285h().isEmpty()) {
            return 0;
        }
        InterfaceC6904E interfaceC6904EM9318i = c6924z.m9318i();
        int iMo9282c = (int) (interfaceC6904EM9318i.mo9280a() == EnumC4150D0.Vertical ? interfaceC6904EM9318i.mo9282c() & 4294967295L : interfaceC6904EM9318i.mo9282c() >> 32);
        int iM16707i = C12960X0.m16707i(c6924z.m9318i());
        if (iM16707i != 0 && (i10 = iMo9282c / iM16707i) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: b */
    public final boolean mo8781b() {
        return !this.f23419a.m9318i().mo9285h().isEmpty();
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: c */
    public final int mo8782c() {
        return this.f23419a.m9316g();
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: d */
    public final int mo8783d() {
        return ((InterfaceC6942n) C10083v.m14456l0(this.f23419a.m9318i().mo9285h())).getIndex();
    }

    @Override // p457W.InterfaceC7344p
    public final int getItemCount() {
        return this.f23419a.m9318i().mo9287k();
    }
}
