package com.apple.android.music.common.views;

import android.animation.ValueAnimator;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42413b;

    public /* synthetic */ P(Object obj, int i10) {
        this.f42412a = i10;
        this.f42413b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f42413b;
        switch (this.f42412a) {
            case 0:
                DancingProgressBar.a aVar = ((DancingProgressBar.a.C0509a) obj).f42270a;
                ValueAnimator valueAnimator = aVar.f42268d;
                int i10 = aVar.f42269e.f42258c;
                valueAnimator.setIntValues(i10, i10);
                aVar.f42268d.end();
                break;
            case 1:
                int i11 = Search2LibraryFragment.f48885o0;
                ((Search2LibraryFragment) obj).onPageContentReady(null);
                break;
            default:
                Drawable drawable = ((ImageView) obj).getDrawable();
                if (drawable instanceof AnimatedVectorDrawable) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (!animatedVectorDrawable.isRunning()) {
                        animatedVectorDrawable.start();
                    }
                } else if (drawable instanceof p451w5.d) {
                    p451w5.d dVar = (p451w5.d) drawable;
                    if (!dVar.isRunning()) {
                        dVar.start();
                    }
                }
                break;
        }
    }
}
