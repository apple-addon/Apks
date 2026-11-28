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
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: renamed from: androidx.fragment.app.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9034u {
    /* JADX INFO: renamed from: a */
    public static int m12353a(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Animation f31613a;

        /* JADX INFO: renamed from: b */
        public final Animator f31614b;

        public a(Animation animation) {
            this.f31613a = animation;
            this.f31614b = null;
        }

        public a(Animator animator) {
            this.f31613a = null;
            this.f31614b = animator;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f31615a;

        /* JADX INFO: renamed from: b */
        public final View f31616b;

        /* JADX INFO: renamed from: c */
        public boolean f31617c;

        /* JADX INFO: renamed from: d */
        public boolean f31618d;

        /* JADX INFO: renamed from: e */
        public boolean f31619e;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f31619e = true;
            this.f31615a = viewGroup;
            this.f31616b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j10, Transformation transformation) {
            this.f31619e = true;
            if (this.f31617c) {
                return !this.f31618d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f31617c = true;
                ViewTreeObserverOnPreDrawListenerC24898t.m31047a(this.f31615a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10 = this.f31617c;
            ViewGroup viewGroup = this.f31615a;
            if (z10 || !this.f31619e) {
                viewGroup.endViewTransition(this.f31616b);
                this.f31618d = true;
            } else {
                this.f31619e = false;
                viewGroup.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f31619e = true;
            if (this.f31617c) {
                return !this.f31618d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f31617c = true;
                ViewTreeObserverOnPreDrawListenerC24898t.m31047a(this.f31615a, this);
            }
            return true;
        }
    }
}
