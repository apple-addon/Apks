package p785o0;

import ai.C8531h;
import java.util.List;
import p067D1.AbstractC0751f;
import p356R.C4907d;
import p438V0.InterfaceC6957C;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C20962H;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC21022r;
import p786o1.InterfaceC21026t;
import p803oi.InterfaceC21233l;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: o0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20938h extends AbstractC21012m implements InterfaceC20950B, InterfaceC21022r, InterfaceC21026t {

    /* JADX INFO: renamed from: Q */
    public C20939i f68036Q;

    /* JADX INFO: renamed from: T */
    public final C20945o f68037T;

    public C20938h() {
        throw null;
    }

    public C20938h(C25672c c25672c, C25665X c25665x, AbstractC0751f.a aVar, InterfaceC21233l interfaceC21233l, int i10, boolean z10, int i11, int i12, List list, InterfaceC21233l interfaceC21233l2, C20939i c20939i, InterfaceC6957C interfaceC6957C) {
        this.f68036Q = c20939i;
        C20945o c20945o = new C20945o(c25672c, c25665x, aVar, interfaceC21233l, i10, z10, i11, i12, list, interfaceC21233l2, c20939i, interfaceC6957C, null);
        m27774r2(c20945o);
        this.f68037T = c20945o;
        if (this.f68036Q != null) {
            return;
        }
        C4907d.m7140b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        throw new C8531h();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f68037T.mo3007h(abstractC20970L, interfaceC20547u, i10);
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) throws Throwable {
        this.f68037T.mo4790i(c20962h);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f68037T.mo3008k(abstractC20970L, interfaceC20547u, i10);
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        C20939i c20939i = this.f68036Q;
        if (c20939i != null) {
            c20939i.f68041d = C20943m.m27534a(c20939i.f68041d, abstractC20995d0, null, 2);
            c20939i.f68039b.m28078f();
        }
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f68037T.mo3009n(abstractC20970L, interfaceC20547u, i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        return this.f68037T.mo2988o(interfaceC20514d0, interfaceC20506Z, j10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return this.f68037T.mo3010s(abstractC20970L, interfaceC20547u, i10);
    }
}
