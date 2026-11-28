package com.apple.android.music.library3;

import Gj.C1149a;
import V.C2512c;
import V.InterfaceC2532x;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.library.model.LibrarySections;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44527a;

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f44527a) {
            case 0:
                InterfaceC2532x itemsIndexed = (InterfaceC2532x) obj;
                ((Integer) obj2).intValue();
                kotlin.jvm.internal.l.g(itemsIndexed, "$this$itemsIndexed");
                kotlin.jvm.internal.l.g((LibrarySections) obj3, "<unused var>");
                return new C2512c(C1149a.b(12));
            default:
                int[] restingColor = (int[]) obj;
                FullWidthAlphaGradientFlexboxLayout flexbox = (FullWidthAlphaGradientFlexboxLayout) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                kotlin.jvm.internal.l.g(restingColor, "restingColor");
                kotlin.jvm.internal.l.g(flexbox, "flexbox");
                FullWidthAlphaGradientFlexboxLayout.a aVarA = FullWidthAlphaGradientFlexboxLayout.A(flexbox);
                if (aVarA != null) {
                    aVarA.b(restingColor, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
                }
                return Unit.f62964a;
        }
    }
}
