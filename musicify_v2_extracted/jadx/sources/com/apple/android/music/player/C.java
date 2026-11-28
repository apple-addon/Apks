package com.apple.android.music.player;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.util.ArrayMap;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import java.util.List;
import kotlin.Unit;
import p338q8.AbstractC6045o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArgbEvaluator f45931a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f45932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int[] f45933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<Integer> f45934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewModel.e f45935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<ViewDataBinding> f45936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC6045o9 f45937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f45938h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int[] f45939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List<Integer> f45940k;
    public final /* synthetic */ A.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f45941x;

    /* JADX WARN: Multi-variable type inference failed */
    public C(A a10, int[] iArr, List<Integer> list, PlayerLyricsViewModel.e eVar, List<? extends ViewDataBinding> list2, AbstractC6045o9 abstractC6045o9, boolean z10, int[] iArr2, List<Integer> list3, A.a aVar, boolean z11) {
        this.f45932b = a10;
        this.f45933c = iArr;
        this.f45934d = list;
        this.f45935e = eVar;
        this.f45936f = list2;
        this.f45937g = abstractC6045o9;
        this.f45938h = z10;
        this.f45939j = iArr2;
        this.f45940k = list3;
        this.l = aVar;
        this.f45941x = z11;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        List<Integer> list;
        kotlin.jvm.internal.l.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ArgbEvaluator argbEvaluator = this.f45931a;
        A a10 = this.f45932b;
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(a10.f45834Y[0]), Integer.valueOf(a10.f45833X[0]));
        kotlin.jvm.internal.l.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        final int iIntValue = ((Integer) objEvaluate).intValue();
        p308oi.p pVar = new p308oi.p() { // from class: com.apple.android.music.player.B
            @Override // p308oi.p
            public final Object invoke(Object obj, Object obj2) {
                int[] gradientToUse = (int[]) obj;
                List highlightIndices = (List) obj2;
                kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                kotlin.jvm.internal.l.g(highlightIndices, "highlightIndices");
                int size = highlightIndices.size();
                for (int i10 = 0; i10 < size; i10++) {
                    gradientToUse[((Number) highlightIndices.get(i10)).intValue()] = iIntValue;
                }
                return Unit.f62964a;
            }
        };
        int[] iArr = this.f45933c;
        pVar.invoke(iArr, this.f45934d);
        AbstractC6045o9 abstractC6045o9 = this.f45937g;
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = abstractC6045o9.f73128X;
        kotlin.jvm.internal.l.f(bgLineFlexbox, "bgLineFlexbox");
        int[] iArr2 = new int[4];
        for (int i10 = 0; i10 < 4; i10++) {
            iArr2[i10] = iIntValue;
        }
        FullWidthAlphaGradientFlexboxLayout.b bVar = FullWidthAlphaGradientFlexboxLayout.b.TOP;
        PlayerLyricsViewModel.e eVar = this.f45935e;
        this.f45932b.X(eVar, this.f45936f, bgLineFlexbox, iArr2, iArr, this.f45938h, bVar);
        int[] iArr3 = this.f45939j;
        if (iArr3 == null || (list = this.f45940k) == null) {
            return;
        }
        pVar.invoke(iArr3, list);
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap = this.l.f45868J;
        PlayerLyricsViewModel.e eVar2 = arrayMap != null ? arrayMap.get(Integer.valueOf(eVar.f47126d)) : null;
        List<? extends ViewDataBinding> listI0 = A.i0(eVar2, true);
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox2 = abstractC6045o9.f73128X;
        kotlin.jvm.internal.l.f(bgLineFlexbox2, "bgLineFlexbox");
        int[] iArr4 = new int[4];
        for (int i11 = 0; i11 < 4; i11++) {
            iArr4[i11] = iIntValue;
        }
        this.f45932b.X(eVar2, listI0, bgLineFlexbox2, iArr4, this.f45939j, this.f45941x, FullWidthAlphaGradientFlexboxLayout.b.BOTTOM);
    }
}
