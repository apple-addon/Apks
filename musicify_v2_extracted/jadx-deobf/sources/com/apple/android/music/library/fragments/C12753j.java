package com.apple.android.music.library.fragments;

import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0106l;
import p047C3.C0532k;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5642x0;
import p397T.C6218a;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12753j implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Integer[] f45243a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0106l f45244b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f45245c;

    public C12753j(Integer[] numArr, C0106l c0106l, int i10) {
        this.f45243a = numArr;
        this.f45244b = c0106l;
        this.f45245c = i10;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        String strM1026b;
        InterfaceC6518d items = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(interfaceC25604n2);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            LibraryDetailsViewModel libraryDetailsViewModel = (LibraryDetailsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(LibraryDetailsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, interfaceC25604n2);
            final int iIntValue3 = this.f45243a[iIntValue].intValue();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C15375H.f52054b);
            interfaceC25604n2.mo31810P(-455000571);
            final C0106l c0106l = this.f45244b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c0106l) | interfaceC25604n2.mo31815e(iIntValue3);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.android.music.library.fragments.i
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        c0106l.invoke(Integer.valueOf(iIntValue3));
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8195f, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n2, 54);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            float fMo6325y1 = ((InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h)).mo6325y1();
            if (iIntValue3 == 100) {
                interfaceC25604n2.mo31810P(673997081);
                Integer allItemsMenuItemTitle = libraryDetailsViewModel.getAllItemsMenuItemTitle();
                strM1026b = allItemsMenuItemTitle != null ? C4303q.m6520s(interfaceC25604n2, allItemsMenuItemTitle.intValue()) : null;
                interfaceC25604n2.mo31804J();
            } else {
                strM1026b = C0532k.m1026b(interfaceC25604n2, 674112463, R.string.library_filter_favorites, interfaceC25604n2);
            }
            String str = strM1026b;
            boolean z10 = this.f45245c == iIntValue3;
            float f10 = C15375H.f52059g * fMo6325y1;
            InterfaceC4280i interfaceC4280iM8195f2 = C5589f1.m8195f(aVar, f10);
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8195f2, 0.0f, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36375g, 0.0f, 11);
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.ic_actionsheet_check, interfaceC25604n2, 54);
            interfaceC25604n2.mo31810P(-255331071);
            long j10 = z10 ? ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z : C7017y.f23611h;
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(c9743dM29694b, str, interfaceC4280iM8152j, j10, interfaceC25604n2, 0, 0);
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(C5589f1.m8195f(aVar, f10), 0.0f, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36375g, 0.0f, 11);
            C9743d c9743dM29694b2 = C23401f.m29694b(iIntValue3 == 100 ? libraryDetailsViewModel.getAllItemsMenuItemIcon() : R.drawable.library_menu_item_favorited, interfaceC25604n2, 6);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23984R1.m30322c(c9743dM29694b2, str, interfaceC4280iM8152j2, ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z, interfaceC25604n2, 0, 0);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            String str2 = str;
            C5642x0 c5642x0 = new C5642x0(1.0f, false);
            if (str2 == null) {
                str2 = "";
            }
            C23995S5.m30325b(str2, c5642x0, ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131064);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
