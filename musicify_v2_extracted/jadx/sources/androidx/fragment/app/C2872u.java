package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2872u {
    public static int a(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f31150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f31151b;

        public a(Animation animation) {
            this.f31150a = animation;
            this.f31151b = null;
        }

        public a(Animator animator) {
            this.f31150a = null;
            this.f31151b = animator;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f31152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f31153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f31155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f31156e;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f31156e = true;
            this.f31152a = viewGroup;
            this.f31153b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j10, Transformation transformation) {
            this.f31156e = true;
            if (this.f31154c) {
                return !this.f31155d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f31154c = true;
                ViewTreeObserverOnPreDrawListenerC6775t.a(this.f31152a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10 = this.f31154c;
            ViewGroup viewGroup = this.f31152a;
            if (z10 || !this.f31156e) {
                viewGroup.endViewTransition(this.f31153b);
                this.f31155d = true;
            } else {
                this.f31156e = false;
                viewGroup.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f31156e = true;
            if (this.f31154c) {
                return !this.f31155d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f31154c = true;
                ViewTreeObserverOnPreDrawListenerC6775t.a(this.f31152a, this);
            }
            return true;
        }
    }
}
