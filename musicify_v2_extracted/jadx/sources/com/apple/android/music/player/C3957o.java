package com.apple.android.music.player;

import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.ui.modal.C4089b0;
import com.apple.android.music.ui.modal.C4091c0;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.player.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3957o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47038b;

    public /* synthetic */ C3957o(C4091c0 c4091c0, int i10) {
        this.f47037a = 1;
        this.f47038b = c4091c0;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f47037a) {
            case 0:
                List maskSet = (List) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                kotlin.jvm.internal.l.g(maskSet, "maskSet");
                Iterator it = maskSet.iterator();
                while (it.hasNext()) {
                    ((FullWidthAlphaGradientFlexboxLayout.a) it.next()).b((int[]) this.f47038b, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
                }
                return Unit.f62964a;
            case 1:
                ((Integer) obj2).getClass();
                C4089b0.a((C4091c0) this.f47038b, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                return UIKitNavigationBarKt.NavigationBarContent_ikp_DcA$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4((AnimationSpec) this.f47038b, (String) obj, (String) obj2);
        }
    }

    public /* synthetic */ C3957o(Object obj, int i10) {
        this.f47037a = i10;
        this.f47038b = obj;
    }
}
