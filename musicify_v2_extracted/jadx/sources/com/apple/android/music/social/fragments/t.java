package com.apple.android.music.social.fragments;

import Ba.M;
import Ba.N;
import com.apple.android.music.model.CollectionItemView;
import kotlin.Unit;
import p057cb.l1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialUpsellFragment f50274a;

    public t(SocialUpsellFragment socialUpsellFragment) {
        this.f50274a = socialUpsellFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            SocialUpsellFragment socialUpsellFragment = this.f50274a;
            CollectionItemView collectionItemView = socialUpsellFragment.f50089a;
            String imageUrl = collectionItemView != null ? collectionItemView.getImageUrl() : null;
            CollectionItemView collectionItemView2 = socialUpsellFragment.f50089a;
            String title = collectionItemView2 != null ? collectionItemView2.getTitle() : null;
            String str = (String) socialUpsellFragment.f50090b.getValue();
            interfaceC6988n2.P(804799962);
            boolean zC = interfaceC6988n2.C(socialUpsellFragment);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new M(socialUpsellFragment, 7);
                interfaceC6988n2.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(804802186);
            boolean zC2 = interfaceC6988n2.C(socialUpsellFragment);
            Object objA2 = interfaceC6988n2.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new N(socialUpsellFragment, 6);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            l1.b(imageUrl, title, str, aVar, (p308oi.a) objA2, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
