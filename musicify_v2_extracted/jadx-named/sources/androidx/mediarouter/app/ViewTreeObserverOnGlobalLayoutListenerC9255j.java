package androidx.mediarouter.app;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p278N4.C3832m;

/* JADX INFO: renamed from: androidx.mediarouter.app.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC9255j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HashMap f32765a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HashMap f32766b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DialogC9254i f32767c;

    public ViewTreeObserverOnGlobalLayoutListenerC9255j(DialogC9254i dialogC9254i, HashMap map, HashMap map2) {
        this.f32767c = dialogC9254i;
        this.f32765a = map;
        this.f32766b = map2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap map;
        HashMap map2;
        OverlayListView.C9245a c9245a;
        DialogC9254i dialogC9254i = this.f32767c;
        dialogC9254i.f32717g0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = dialogC9254i.f32722j0;
        if (hashSet == null || dialogC9254i.f32724k0 == null) {
            return;
        }
        int size = hashSet.size() - dialogC9254i.f32724k0.size();
        AnimationAnimationListenerC9256k animationAnimationListenerC9256k = new AnimationAnimationListenerC9256k(dialogC9254i);
        int firstVisiblePosition = dialogC9254i.f32717g0.getFirstVisiblePosition();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            int childCount = dialogC9254i.f32717g0.getChildCount();
            map = this.f32765a;
            map2 = this.f32766b;
            if (i10 >= childCount) {
                break;
            }
            View childAt = dialogC9254i.f32717g0.getChildAt(i10);
            C3832m.g item = dialogC9254i.f32719h0.getItem(firstVisiblePosition + i10);
            Rect rect = (Rect) map.get(item);
            int top = childAt.getTop();
            int i11 = rect != null ? rect.top : (dialogC9254i.f32731q0 * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            HashSet hashSet2 = dialogC9254i.f32722j0;
            if (hashSet2 != null && hashSet2.contains(item)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(dialogC9254i.f32693K0);
                animationSet.addAnimation(alphaAnimation);
                i11 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i11 - top, 0.0f);
            translateAnimation.setDuration(dialogC9254i.f32692J0);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(dialogC9254i.f32697M0);
            if (!z10) {
                animationSet.setAnimationListener(animationAnimationListenerC9256k);
                z10 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            map.remove(item);
            map2.remove(item);
            i10++;
        }
        for (Map.Entry entry : map2.entrySet()) {
            C3832m.g gVar = (C3832m.g) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) map.get(gVar);
            if (dialogC9254i.f32724k0.contains(gVar)) {
                c9245a = new OverlayListView.C9245a(bitmapDrawable, rect2);
                c9245a.f32634h = 0.0f;
                c9245a.f32631e = dialogC9254i.f32695L0;
                c9245a.f32630d = dialogC9254i.f32697M0;
            } else {
                int i12 = dialogC9254i.f32731q0 * size;
                OverlayListView.C9245a c9245a2 = new OverlayListView.C9245a(bitmapDrawable, rect2);
                c9245a2.f32633g = i12;
                c9245a2.f32631e = dialogC9254i.f32692J0;
                c9245a2.f32630d = dialogC9254i.f32697M0;
                c9245a2.f32638l = new C9251f(dialogC9254i, gVar);
                dialogC9254i.f32726l0.add(gVar);
                c9245a = c9245a2;
            }
            dialogC9254i.f32717g0.f32626a.add(c9245a);
        }
    }
}
