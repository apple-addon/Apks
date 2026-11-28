package p910v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.HashMap;

/* JADX INFO: renamed from: v5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23647d extends AbstractC23659p {

    /* JADX INFO: renamed from: e0 */
    public static final String[] f79026e0 = {"android:clipBounds:clip"};

    /* JADX INFO: renamed from: f0 */
    public static final Rect f79027f0 = new Rect();

    /* JADX INFO: renamed from: v5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AnimatorListenerAdapter implements AbstractC23659p.d {

        /* JADX INFO: renamed from: a */
        public final Rect f79028a;

        /* JADX INFO: renamed from: b */
        public final Rect f79029b;

        /* JADX INFO: renamed from: c */
        public final View f79030c;

        public a(View view, Rect rect, Rect rect2) {
            this.f79030c = view;
            this.f79028a = rect;
            this.f79029b = rect2;
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: a */
        public final void mo29991a() {
            View view = this.f79030c;
            Rect clipBounds = view.getClipBounds();
            if (clipBounds == null) {
                clipBounds = C23647d.f79027f0;
            }
            view.setTag(R.id.transition_clip, clipBounds);
            view.setClipBounds(this.f79029b);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: d */
        public final void mo29992d() {
            View view = this.f79030c;
            view.setClipBounds((Rect) view.getTag(R.id.transition_clip));
            view.setTag(R.id.transition_clip, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            View view = this.f79030c;
            if (z10) {
                view.setClipBounds(this.f79028a);
            } else {
                view.setClipBounds(this.f79029b);
            }
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: c */
        public final void mo17451c(AbstractC23659p abstractC23659p) {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: f */
        public final void mo17324f(AbstractC23659p abstractC23659p) {
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m29996K(C23665v c23665v, boolean z10) {
        View view = c23665v.f79143b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z10 ? (Rect) view.getTag(R.id.transition_clip) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != f79027f0 ? clipBounds : null;
        HashMap map = c23665v.f79142a;
        map.put("android:clipBounds:clip", rect);
        if (rect == null) {
            map.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        m29996K(c23665v, false);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        m29996K(c23665v, true);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    public final Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        if (c23665v == null || c23665v2 == null) {
            return null;
        }
        HashMap map = c23665v.f79142a;
        if (!map.containsKey("android:clipBounds:clip")) {
            return null;
        }
        HashMap map2 = c23665v2.f79142a;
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
        View view = c23665v2.f79143b;
        view.setClipBounds(rect);
        Rect rect5 = new Rect();
        C23657n c23657n = new C23657n();
        c23657n.f79084a = rect5;
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, C23667x.f79150b, c23657n, rect3, rect4);
        a aVar = new a(view, rect, rect2);
        objectAnimatorOfObject.addListener(aVar);
        m30017a(aVar);
        return objectAnimatorOfObject;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: r */
    public final String[] mo25124r() {
        return f79026e0;
    }
}
