package p418U;

import bi.C10083v;
import p039Bh.C0404b;
import p293O.EnumC4150D0;
import p457W.InterfaceC7344p;

/* JADX INFO: renamed from: U.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6521g implements InterfaceC7344p {

    /* JADX INFO: renamed from: a */
    public final C6509L f21935a;

    public C6521g(C6509L c6509l) {
        this.f21935a = c6509l;
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: a */
    public final int mo8780a() {
        int i10;
        C6509L c6509l = this.f21935a;
        if (c6509l.m8759j().mo8799h().isEmpty()) {
            return 0;
        }
        InterfaceC6537w interfaceC6537wM8759j = c6509l.m8759j();
        int iMo8796c = (int) (interfaceC6537wM8759j.mo8794a() == EnumC4150D0.Vertical ? interfaceC6537wM8759j.mo8796c() & 4294967295L : interfaceC6537wM8759j.mo8796c() >> 32);
        int iM731l = C0404b.m731l(c6509l.m8759j());
        if (iM731l != 0 && (i10 = iMo8796c / iM731l) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: b */
    public final boolean mo8781b() {
        return !this.f21935a.m8759j().mo8799h().isEmpty();
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: c */
    public final int mo8782c() {
        return Math.max(0, this.f21935a.m8757h());
    }

    @Override // p457W.InterfaceC7344p
    /* JADX INFO: renamed from: d */
    public final int mo8783d() {
        return Math.min(getItemCount() - 1, ((InterfaceC6526l) C10083v.m14456l0(this.f21935a.m8759j().mo8799h())).getIndex());
    }

    @Override // p457W.InterfaceC7344p
    public final int getItemCount() {
        return this.f21935a.m8759j().mo8801k();
    }
}
