package com.apple.android.music.player;

import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15416b0;
import com.apple.android.music.p586ui.modal.C15419c0;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13873o implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48315a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48316b;

    public /* synthetic */ C13873o(C15419c0 c15419c0, int i10) {
        this.f48315a = 1;
        this.f48316b = c15419c0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f48315a) {
            case 0:
                List maskSet = (List) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                C19981l.m26525g(maskSet, "maskSet");
                Iterator it = maskSet.iterator();
                while (it.hasNext()) {
                    ((FullWidthAlphaGradientFlexboxLayout.C12077a) it.next()).m16140b((int[]) this.f48316b, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
                }
                return Unit.f64582a;
            case 1:
                ((Integer) obj2).getClass();
                C15416b0.m19256a((C15419c0) this.f48316b, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                return UIKitNavigationBarKt.m19982x6532dc00((AnimationSpec) this.f48316b, (String) obj, (String) obj2);
        }
    }

    public /* synthetic */ C13873o(Object obj, int i10) {
        this.f48315a = i10;
        this.f48316b = obj;
    }
}
