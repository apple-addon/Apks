package com.apple.android.music.library3;

import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.library.model.LibrarySections;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.library3.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12955V implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45757a;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f45757a) {
            case 0:
                InterfaceC6952x itemsIndexed = (InterfaceC6952x) obj;
                ((Integer) obj2).intValue();
                C19981l.m26525g(itemsIndexed, "$this$itemsIndexed");
                C19981l.m26525g((LibrarySections) obj3, "<unused var>");
                return new C6929c(C1710a.m2888b(12));
            default:
                int[] restingColor = (int[]) obj;
                FullWidthAlphaGradientFlexboxLayout flexbox = (FullWidthAlphaGradientFlexboxLayout) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                C19981l.m26525g(restingColor, "restingColor");
                C19981l.m26525g(flexbox, "flexbox");
                FullWidthAlphaGradientFlexboxLayout.C12077a c12077aM16132A = FullWidthAlphaGradientFlexboxLayout.m16132A(flexbox);
                if (c12077aM16132A != null) {
                    c12077aM16132A.m16140b(restingColor, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
                }
                return Unit.f64582a;
        }
    }
}
