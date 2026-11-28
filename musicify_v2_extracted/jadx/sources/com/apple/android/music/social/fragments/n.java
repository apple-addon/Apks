package com.apple.android.music.social.fragments;

import I.C1265t0;
import I.C1273x0;
import Sb.C2307w1;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import kotlin.Unit;
import p057cb.C3177n0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialProfileFollowRequestsFragment f50131a;

    public n(SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment) {
        this.f50131a = socialProfileFollowRequestsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = 7;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i11 = SocialProfileFollowRequestsFragment.f50059b;
            SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment = this.f50131a;
            InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(socialProfileFollowRequestsFragment.r1().getUiState(), com.apple.android.music.social.viewmodel.b.c.f50512a, interfaceC6988n2, 48);
            com.apple.android.music.social.viewmodel.b bVar = (com.apple.android.music.social.viewmodel.b) interfaceC7000t0F.getValue();
            interfaceC6988n2.P(965481255);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0F) | interfaceC6988n2.C(socialProfileFollowRequestsFragment);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new l(socialProfileFollowRequestsFragment, interfaceC7000t0F, null);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            V.g(bVar, (p308oi.p) objA, interfaceC6988n2);
            com.apple.android.music.social.viewmodel.b bVar2 = (com.apple.android.music.social.viewmodel.b) interfaceC7000t0F.getValue();
            interfaceC6988n2.P(965495177);
            boolean zO2 = interfaceC6988n2.O(interfaceC7000t0F) | interfaceC6988n2.C(socialProfileFollowRequestsFragment);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new m(socialProfileFollowRequestsFragment, interfaceC7000t0F, null);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            V.g(bVar2, (p308oi.p) objA2, interfaceC6988n2);
            com.apple.android.music.social.viewmodel.b bVar3 = (com.apple.android.music.social.viewmodel.b) interfaceC7000t0F.getValue();
            interfaceC6988n2.P(965504291);
            boolean zC = interfaceC6988n2.C(socialProfileFollowRequestsFragment);
            Object objA3 = interfaceC6988n2.A();
            if (zC || objA3 == c0912a) {
                objA3 = new C2307w1(socialProfileFollowRequestsFragment, 7);
                interfaceC6988n2.t(objA3);
            }
            p308oi.a aVar = (p308oi.a) objA3;
            interfaceC6988n2.J();
            interfaceC6988n2.P(965507212);
            boolean zC2 = interfaceC6988n2.C(socialProfileFollowRequestsFragment);
            Object objA4 = interfaceC6988n2.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new C3282g(socialProfileFollowRequestsFragment, 5);
                interfaceC6988n2.t(objA4);
            }
            p308oi.l lVar = (p308oi.l) objA4;
            interfaceC6988n2.J();
            interfaceC6988n2.P(965509420);
            boolean zC3 = interfaceC6988n2.C(socialProfileFollowRequestsFragment);
            Object objA5 = interfaceC6988n2.A();
            if (zC3 || objA5 == c0912a) {
                objA5 = new C1265t0(socialProfileFollowRequestsFragment, i10);
                interfaceC6988n2.t(objA5);
            }
            p308oi.l lVar2 = (p308oi.l) objA5;
            interfaceC6988n2.J();
            interfaceC6988n2.P(965511719);
            boolean zC4 = interfaceC6988n2.C(socialProfileFollowRequestsFragment);
            Object objA6 = interfaceC6988n2.A();
            if (zC4 || objA6 == c0912a) {
                objA6 = new C1273x0(socialProfileFollowRequestsFragment, 7);
                interfaceC6988n2.t(objA6);
            }
            interfaceC6988n2.J();
            C3177n0.e(bVar3, aVar, lVar, lVar2, (p308oi.a) objA6, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
