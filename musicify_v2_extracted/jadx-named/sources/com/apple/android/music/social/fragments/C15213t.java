package com.apple.android.music.social.fragments;

import com.apple.android.music.model.CollectionItemView;
import kotlin.Unit;
import p032Ba.C0290M;
import p032Ba.C0291N;
import p581cb.C10253l1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15213t implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialUpsellFragment f51645a;

    public C15213t(SocialUpsellFragment socialUpsellFragment) {
        this.f51645a = socialUpsellFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            SocialUpsellFragment socialUpsellFragment = this.f51645a;
            CollectionItemView collectionItemView = socialUpsellFragment.f51460a;
            String imageUrl = collectionItemView != null ? collectionItemView.getImageUrl() : null;
            CollectionItemView collectionItemView2 = socialUpsellFragment.f51460a;
            String title = collectionItemView2 != null ? collectionItemView2.getTitle() : null;
            String str = (String) socialUpsellFragment.f51461b.getValue();
            interfaceC25604n2.mo31810P(804799962);
            boolean zMo31797C = interfaceC25604n2.mo31797C(socialUpsellFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C0290M(socialUpsellFragment, 7);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(804802186);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(socialUpsellFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0291N(socialUpsellFragment, 6);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C10253l1.m14738b(imageUrl, title, str, interfaceC21222a, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
