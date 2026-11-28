package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.applemediaservices.onboardingkit.PrivacyBottomSheetTopBarKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView;
import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39043c;

    public /* synthetic */ V0(int i10, int i11, Object obj) {
        this.f39041a = i11;
        this.f39043c = obj;
        this.f39042b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f39042b;
        Object obj3 = this.f39043c;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f39041a) {
            case 0:
                num.intValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((PlaylistEditFragment) obj3).u1(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                return Unit.f62964a;
            case 1:
                return PrivacyBottomSheetTopBarKt.PrivacyBottomSheetTopBar$lambda$1((p308oi.a) obj3, i10, interfaceC6988n, num.intValue());
            default:
                return UIKitNavigationView.Render$lambda$2((UIKitNavigationView) obj3, i10, interfaceC6988n, num.intValue());
        }
    }
}
