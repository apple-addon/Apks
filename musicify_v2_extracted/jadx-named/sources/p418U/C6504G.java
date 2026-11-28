package p418U;

import bi.C10083v;
import java.util.List;
import p039Bh.C0404b;
import p293O.InterfaceC4172O0;
import p457W.InterfaceC7333j0;

/* JADX INFO: renamed from: U.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6504G implements InterfaceC7333j0, InterfaceC4172O0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4172O0 f21862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6509L f21863b;

    public C6504G(InterfaceC4172O0 interfaceC4172O0, C6509L c6509l) {
        this.f21863b = c6509l;
        this.f21862a = interfaceC4172O0;
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: a */
    public final int mo8749a() {
        InterfaceC6526l interfaceC6526l = (InterfaceC6526l) C10083v.m14457m0(this.f21863b.m8759j().mo8799h());
        if (interfaceC6526l != null) {
            return interfaceC6526l.getIndex();
        }
        return 0;
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: b */
    public final int mo8750b(int i10) {
        InterfaceC6526l interfaceC6526l;
        C6509L c6509l = this.f21863b;
        InterfaceC6537w interfaceC6537wM8759j = c6509l.m8759j();
        if (!interfaceC6537wM8759j.mo8799h().isEmpty()) {
            int iM8757h = c6509l.m8757h();
            if (i10 > mo8749a() || iM8757h > i10) {
                return ((i10 - c6509l.m8757h()) * C0404b.m731l(interfaceC6537wM8759j)) - c6509l.m8758i();
            }
            List<InterfaceC6526l> listMo8799h = interfaceC6537wM8759j.mo8799h();
            int size = listMo8799h.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    interfaceC6526l = null;
                    break;
                }
                interfaceC6526l = listMo8799h.get(i11);
                if (interfaceC6526l.getIndex() == i10) {
                    break;
                }
                i11++;
            }
            InterfaceC6526l interfaceC6526l2 = interfaceC6526l;
            if (interfaceC6526l2 != null) {
                return interfaceC6526l2.mo8727a();
            }
        }
        return 0;
    }

    @Override // p293O.InterfaceC4172O0
    /* JADX INFO: renamed from: c */
    public final float mo6310c(float f10) {
        return this.f21862a.mo6310c(f10);
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: d */
    public final void mo8751d(int i10) {
        this.f21863b.m8761l(i10, 0, true);
    }

    @Override // p457W.InterfaceC7333j0
    public final int getItemCount() {
        return this.f21863b.m8759j().mo8801k();
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: t */
    public final int mo8752t() {
        return this.f21863b.m8758i();
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: u */
    public final int mo8753u() {
        return this.f21863b.m8757h();
    }
}
