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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f32278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f32279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f32280c;

    public j(i iVar, HashMap map, HashMap map2) {
        this.f32280c = iVar;
        this.f32278a = map;
        this.f32279b = map2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap map;
        HashMap map2;
        OverlayListView.a aVar;
        i iVar = this.f32280c;
        iVar.f32231g0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = iVar.f32236j0;
        if (hashSet == null || iVar.f32238k0 == null) {
            return;
        }
        int size = hashSet.size() - iVar.f32238k0.size();
        k kVar = new k(iVar);
        int firstVisiblePosition = iVar.f32231g0.getFirstVisiblePosition();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            int childCount = iVar.f32231g0.getChildCount();
            map = this.f32278a;
            map2 = this.f32279b;
            if (i10 >= childCount) {
                break;
            }
            View childAt = iVar.f32231g0.getChildAt(i10);
            N4.m.g item = iVar.f32233h0.getItem(firstVisiblePosition + i10);
            Rect rect = (Rect) map.get(item);
            int top = childAt.getTop();
            int i11 = rect != null ? rect.top : (iVar.f32244q0 * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            HashSet hashSet2 = iVar.f32236j0;
            if (hashSet2 != null && hashSet2.contains(item)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(iVar.f32207K0);
                animationSet.addAnimation(alphaAnimation);
                i11 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i11 - top, 0.0f);
            translateAnimation.setDuration(iVar.f32206J0);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(iVar.f32211M0);
            if (!z10) {
                animationSet.setAnimationListener(kVar);
                z10 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            map.remove(item);
            map2.remove(item);
            i10++;
        }
        for (Map.Entry entry : map2.entrySet()) {
            N4.m.g gVar = (N4.m.g) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) map.get(gVar);
            if (iVar.f32238k0.contains(gVar)) {
                aVar = new OverlayListView.a(bitmapDrawable, rect2);
                aVar.f32150h = 0.0f;
                aVar.f32147e = iVar.f32209L0;
                aVar.f32146d = iVar.f32211M0;
            } else {
                int i12 = iVar.f32244q0 * size;
                OverlayListView.a aVar2 = new OverlayListView.a(bitmapDrawable, rect2);
                aVar2.f32149g = i12;
                aVar2.f32147e = iVar.f32206J0;
                aVar2.f32146d = iVar.f32211M0;
                aVar2.l = new f(iVar, gVar);
                iVar.f32239l0.add(gVar);
                aVar = aVar2;
            }
            iVar.f32231g0.f32142a.add(aVar);
        }
    }
}
