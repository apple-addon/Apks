package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.applemediaservices.onboardingkit.PrivacyBottomSheetTopBarKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView;
import java.util.HashMap;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10941V0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40217a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40218b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40219c;

    public /* synthetic */ C10941V0(int i10, int i11, Object obj) {
        this.f40217a = i11;
        this.f40219c = obj;
        this.f40218b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f40218b;
        Object obj3 = this.f40219c;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f40217a) {
            case 0:
                num.intValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((PlaylistEditFragment) obj3).m15522u1(interfaceC25604n, C13017o.m16738m(i10 | 1));
                return Unit.f64582a;
            case 1:
                return PrivacyBottomSheetTopBarKt.PrivacyBottomSheetTopBar$lambda$1((InterfaceC21222a) obj3, i10, interfaceC25604n, num.intValue());
            default:
                return UIKitNavigationView.Render$lambda$2((UIKitNavigationView) obj3, i10, interfaceC25604n, num.intValue());
        }
    }
}
