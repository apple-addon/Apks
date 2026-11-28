package p433v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String[] f77270e0 = {"android:clipBounds:clip"};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Rect f77271f0 = new Rect();

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AnimatorListenerAdapter implements p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f77272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f77273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f77274c;

        public a(View view, Rect rect, Rect rect2) {
            this.f77274c = view;
            this.f77272a = rect;
            this.f77273b = rect2;
        }

        @Override // v5.p.d
        public final void a() {
            View view = this.f77274c;
            Rect clipBounds = view.getClipBounds();
            if (clipBounds == null) {
                clipBounds = d.f77271f0;
            }
            view.setTag(R.id.transition_clip, clipBounds);
            view.setClipBounds(this.f77273b);
        }

        @Override // v5.p.d
        public final void d() {
            View view = this.f77274c;
            view.setClipBounds((Rect) view.getTag(R.id.transition_clip));
            view.setTag(R.id.transition_clip, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            View view = this.f77274c;
            if (z10) {
                view.setClipBounds(this.f77272a);
            } else {
                view.setClipBounds(this.f77273b);
            }
        }

        @Override // v5.p.d
        public final void c(p pVar) {
        }

        @Override // v5.p.d
        public final void e(p pVar) {
        }

        @Override // v5.p.d
        public final void f(p pVar) {
        }
    }

    public static void K(v vVar, boolean z10) {
        View view = vVar.f77386b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z10 ? (Rect) view.getTag(R.id.transition_clip) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != f77271f0 ? clipBounds : null;
        HashMap map = vVar.f77385a;
        map.put("android:clipBounds:clip", rect);
        if (rect == null) {
            map.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // p433v5.p
    public final void e(v vVar) {
        K(vVar, false);
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        K(vVar, true);
    }

    @Override // p433v5.p
    public final Animator l(ViewGroup viewGroup, v vVar, v vVar2) {
        if (vVar == null || vVar2 == null) {
            return null;
        }
        HashMap map = vVar.f77385a;
        if (!map.containsKey("android:clipBounds:clip")) {
            return null;
        }
        HashMap map2 = vVar2.f77385a;
        if (!map2.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) map.get("android:clipBounds:clip");
        Rect rect2 = (Rect) map2.get("android:clipBounds:clip");
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) map.get("android:clipBounds:bounds") : rect;
        Rect rect4 = rect2 == null ? (Rect) map2.get("android:clipBounds:bounds") : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        View view = vVar2.f77386b;
        view.setClipBounds(rect);
        Rect rect5 = new Rect();
        n nVar = new n();
        nVar.f77328a = rect5;
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, x.f77393b, nVar, rect3, rect4);
        a aVar = new a(view, rect, rect2);
        objectAnimatorOfObject.addListener(aVar);
        a(aVar);
        return objectAnimatorOfObject;
    }

    @Override // p433v5.p
    public final String[] r() {
        return f77270e0;
    }
}
