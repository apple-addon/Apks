package com.apple.android.music.social.fragments;

import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.social.viewmodel.AbstractC15303b;
import kotlin.Unit;
import p170I.C2150t0;
import p170I.C2162x0;
import p389Sb.C6166w1;
import p581cb.C10258n0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15164n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialProfileFollowRequestsFragment f51502a;

    public C15164n(SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment) {
        this.f51502a = socialProfileFollowRequestsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = 7;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i11 = SocialProfileFollowRequestsFragment.f51430b;
            SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment = this.f51502a;
            InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(socialProfileFollowRequestsFragment.m19140r1().getUiState(), AbstractC15303b.c.f51883a, interfaceC25604n2, 48);
            AbstractC15303b abstractC15303b = (AbstractC15303b) interfaceC25623t0M16721f.getValue();
            interfaceC25604n2.mo31810P(965481255);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0M16721f) | interfaceC25604n2.mo31797C(socialProfileFollowRequestsFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C15162l(socialProfileFollowRequestsFragment, interfaceC25623t0M16721f, null);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31754g(abstractC15303b, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
            AbstractC15303b abstractC15303b2 = (AbstractC15303b) interfaceC25623t0M16721f.getValue();
            interfaceC25604n2.mo31810P(965495177);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC25623t0M16721f) | interfaceC25604n2.mo31797C(socialProfileFollowRequestsFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C15163m(socialProfileFollowRequestsFragment, interfaceC25623t0M16721f, null);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31754g(abstractC15303b2, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
            AbstractC15303b abstractC15303b3 = (AbstractC15303b) interfaceC25623t0M16721f.getValue();
            interfaceC25604n2.mo31810P(965504291);
            boolean zMo31797C = interfaceC25604n2.mo31797C(socialProfileFollowRequestsFragment);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C6166w1(socialProfileFollowRequestsFragment, 7);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(965507212);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(socialProfileFollowRequestsFragment);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C10979g(socialProfileFollowRequestsFragment, 5);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A4;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(965509420);
            boolean zMo31797C3 = interfaceC25604n2.mo31797C(socialProfileFollowRequestsFragment);
            Object objMo31795A5 = interfaceC25604n2.mo31795A();
            if (zMo31797C3 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C2150t0(socialProfileFollowRequestsFragment, i10);
                interfaceC25604n2.mo31830t(objMo31795A5);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A5;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(965511719);
            boolean zMo31797C4 = interfaceC25604n2.mo31797C(socialProfileFollowRequestsFragment);
            Object objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31797C4 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C2162x0(socialProfileFollowRequestsFragment, 7);
                interfaceC25604n2.mo31830t(objMo31795A6);
            }
            interfaceC25604n2.mo31804J();
            C10258n0.m14748e(abstractC15303b3, interfaceC21222a, interfaceC21233l, interfaceC21233l2, (InterfaceC21222a) objMo31795A6, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
