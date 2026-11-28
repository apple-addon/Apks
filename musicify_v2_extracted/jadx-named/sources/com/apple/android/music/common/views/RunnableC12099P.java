package com.apple.android.music.common.views;

import android.animation.ValueAnimator;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import p925w5.C24315d;

/* JADX INFO: renamed from: com.apple.android.music.common.views.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC12099P implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43612a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f43613b;

    public /* synthetic */ RunnableC12099P(Object obj, int i10) {
        this.f43612a = i10;
        this.f43613b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f43613b;
        switch (this.f43612a) {
            case 0:
                DancingProgressBar.C12057a c12057a = ((DancingProgressBar.C12057a.a) obj).f43468a;
                ValueAnimator valueAnimator = c12057a.f43466d;
                int i10 = c12057a.f43467e.f43456c;
                valueAnimator.setIntValues(i10, i10);
                c12057a.f43466d.end();
                break;
            case 1:
                int i11 = Search2LibraryFragment.f50250o0;
                ((Search2LibraryFragment) obj).onPageContentReady(null);
                break;
            default:
                Drawable drawable = ((ImageView) obj).getDrawable();
                if (drawable instanceof AnimatedVectorDrawable) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (!animatedVectorDrawable.isRunning()) {
                        animatedVectorDrawable.start();
                    }
                } else if (drawable instanceof C24315d) {
                    C24315d c24315d = (C24315d) drawable;
                    if (!c24315d.isRunning()) {
                        c24315d.start();
                    }
                }
                break;
        }
    }
}
