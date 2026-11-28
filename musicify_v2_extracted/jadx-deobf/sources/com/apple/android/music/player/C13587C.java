package com.apple.android.music.player;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.util.ArrayMap;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22569o9;

/* JADX INFO: renamed from: com.apple.android.music.player.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13587C implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final ArgbEvaluator f47195a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13583A f47196b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int[] f47197c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<Integer> f47198d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PlayerLyricsViewModel.C13896e f47199e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List<ViewDataBinding> f47200f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC22569o9 f47201g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f47202h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int[] f47203j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List<Integer> f47204k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C13583A.a f47205l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ boolean f47206x;

    /* JADX WARN: Multi-variable type inference failed */
    public C13587C(C13583A c13583a, int[] iArr, List<Integer> list, PlayerLyricsViewModel.C13896e c13896e, List<? extends ViewDataBinding> list2, AbstractC22569o9 abstractC22569o9, boolean z10, int[] iArr2, List<Integer> list3, C13583A.a aVar, boolean z11) {
        this.f47196b = c13583a;
        this.f47197c = iArr;
        this.f47198d = list;
        this.f47199e = c13896e;
        this.f47200f = list2;
        this.f47201g = abstractC22569o9;
        this.f47202h = z10;
        this.f47203j = iArr2;
        this.f47204k = list3;
        this.f47205l = aVar;
        this.f47206x = z11;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        List<Integer> list;
        C19981l.m26525g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ArgbEvaluator argbEvaluator = this.f47195a;
        C13583A c13583a = this.f47196b;
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(c13583a.f47095Y[0]), Integer.valueOf(c13583a.f47094X[0]));
        C19981l.m26523e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        final int iIntValue = ((Integer) objEvaluate).intValue();
        InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: com.apple.android.music.player.B
            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj, Object obj2) {
                int[] gradientToUse = (int[]) obj;
                List highlightIndices = (List) obj2;
                C19981l.m26525g(gradientToUse, "gradientToUse");
                C19981l.m26525g(highlightIndices, "highlightIndices");
                int size = highlightIndices.size();
                for (int i10 = 0; i10 < size; i10++) {
                    gradientToUse[((Number) highlightIndices.get(i10)).intValue()] = iIntValue;
                }
                return Unit.f64582a;
            }
        };
        int[] iArr = this.f47197c;
        interfaceC21237p.invoke(iArr, this.f47198d);
        AbstractC22569o9 abstractC22569o9 = this.f47201g;
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = abstractC22569o9.f74836X;
        C19981l.m26524f(bgLineFlexbox, "bgLineFlexbox");
        int[] iArr2 = new int[4];
        for (int i10 = 0; i10 < 4; i10++) {
            iArr2[i10] = iIntValue;
        }
        FullWidthAlphaGradientFlexboxLayout.EnumC12078b enumC12078b = FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP;
        PlayerLyricsViewModel.C13896e c13896e = this.f47199e;
        this.f47196b.m17180X(c13896e, this.f47200f, bgLineFlexbox, iArr2, iArr, this.f47202h, enumC12078b);
        int[] iArr3 = this.f47203j;
        if (iArr3 == null || (list = this.f47204k) == null) {
            return;
        }
        interfaceC21237p.invoke(iArr3, list);
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap = this.f47205l.f47131J;
        PlayerLyricsViewModel.C13896e c13896e2 = arrayMap != null ? arrayMap.get(Integer.valueOf(c13896e.f48404d)) : null;
        List<? extends ViewDataBinding> listM17155i0 = C13583A.m17155i0(c13896e2, true);
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox2 = abstractC22569o9.f74836X;
        C19981l.m26524f(bgLineFlexbox2, "bgLineFlexbox");
        int[] iArr4 = new int[4];
        for (int i11 = 0; i11 < 4; i11++) {
            iArr4[i11] = iIntValue;
        }
        this.f47196b.m17180X(c13896e2, listM17155i0, bgLineFlexbox2, iArr4, this.f47203j, this.f47206x, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM);
    }
}
