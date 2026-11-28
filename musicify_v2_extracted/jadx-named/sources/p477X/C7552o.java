package p477X;

import bi.C10083v;
import com.apple.android.music.library3.C12941N0;
import p457W.InterfaceC7344p;

/* JADX INFO: renamed from: X.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7552o implements InterfaceC7344p {

    /* JADX INFO: renamed from: a */
    public final C7541d f25669a;

    /* JADX INFO: renamed from: b */
    public final int f25670b;

    public C7552o(C7541d c7541d, int i10) {
        this.f25669a = c7541d;
        this.f25670b = i10;
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: a */
    public final int mo8780a() {
        int i10;
        C7541d c7541d = this.f25669a;
        if (c7541d.m9985n().mo9971i().size() == 0) {
            return 0;
        }
        int iM16659g = C12941N0.m16659g(c7541d.m9985n());
        int iMo9972k = c7541d.m9985n().mo9972k() + c7541d.m9985n().mo9970h();
        if (iMo9972k != 0 && (i10 = iM16659g / iMo9972k) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: b */
    public final boolean mo8781b() {
        return !this.f25669a.m9985n().mo9971i().isEmpty();
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: c */
    public final int mo8782c() {
        return Math.max(0, this.f25669a.f25574e - this.f25670b);
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: d */
    public final int mo8783d() {
        C7541d c7541d = this.f25669a;
        return Math.min(c7541d.mo9986o() - 1, ((InterfaceC7550m) C10083v.m14456l0(c7541d.m9985n().mo9971i())).getIndex() + this.f25670b);
    }

    @Override // p457W.InterfaceC7344p
    public final int getItemCount() {
        return this.f25669a.mo9986o();
    }
}
