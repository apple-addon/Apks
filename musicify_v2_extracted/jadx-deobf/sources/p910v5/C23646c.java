package p910v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: renamed from: v5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23646c extends AbstractC23659p {

    /* JADX INFO: renamed from: e0 */
    public static final String[] f79011e0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: f0 */
    public static final a f79012f0 = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: g0 */
    public static final b f79013g0 = new b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: h0 */
    public static final c f79014h0 = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: i0 */
    public static final d f79015i0 = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: j0 */
    public static final e f79016j0 = new e(PointF.class, "position");

    /* JADX INFO: renamed from: v5.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<h, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(h hVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(h hVar, PointF pointF) {
            h hVar2 = hVar;
            PointF pointF2 = pointF;
            hVar2.getClass();
            hVar2.f79019a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            hVar2.f79020b = iRound;
            int i10 = hVar2.f79024f + 1;
            hVar2.f79024f = i10;
            if (i10 == hVar2.f79025g) {
                int i11 = hVar2.f79019a;
                int i12 = hVar2.f79021c;
                int i13 = hVar2.f79022d;
                C23667x.a aVar = C23667x.f79149a;
                hVar2.f79023e.setLeftTopRightBottom(i11, iRound, i12, i13);
                hVar2.f79024f = 0;
                hVar2.f79025g = 0;
            }
        }
    }

    /* JADX INFO: renamed from: v5.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Property<h, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(h hVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(h hVar, PointF pointF) {
            h hVar2 = hVar;
            PointF pointF2 = pointF;
            hVar2.getClass();
            hVar2.f79021c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            hVar2.f79022d = iRound;
            int i10 = hVar2.f79025g + 1;
            hVar2.f79025g = i10;
            if (hVar2.f79024f == i10) {
                int i11 = hVar2.f79019a;
                int i12 = hVar2.f79020b;
                int i13 = hVar2.f79021c;
                C23667x.a aVar = C23667x.f79149a;
                hVar2.f79023e.setLeftTopRightBottom(i11, i12, i13, iRound);
                hVar2.f79024f = 0;
                hVar2.f79025g = 0;
            }
        }
    }

    /* JADX INFO: renamed from: v5.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends Property<View, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int left = view2.getLeft();
            int top = view2.getTop();
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            C23667x.a aVar = C23667x.f79149a;
            view2.setLeftTopRightBottom(left, top, iRound, iRound2);
        }
    }

    /* JADX INFO: renamed from: v5.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends Property<View, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            int right = view2.getRight();
            int bottom = view2.getBottom();
            C23667x.a aVar = C23667x.f79149a;
            view2.setLeftTopRightBottom(iRound, iRound2, right, bottom);
        }
    }

    /* JADX INFO: renamed from: v5.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends Property<View, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            int width = view2.getWidth() + iRound;
            int height = view2.getHeight() + iRound2;
            C23667x.a aVar = C23667x.f79149a;
            view2.setLeftTopRightBottom(iRound, iRound2, width, height);
        }
    }

    /* JADX INFO: renamed from: v5.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends AnimatorListenerAdapter {
        private final h mViewBounds;

        public f(h hVar) {
            this.mViewBounds = hVar;
        }
    }

    /* JADX INFO: renamed from: v5.c$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends C23662s {

        /* JADX INFO: renamed from: a */
        public boolean f79017a = false;

        /* JADX INFO: renamed from: b */
        public final ViewGroup f79018b;

        public g(ViewGroup viewGroup) {
            this.f79018b = viewGroup;
        }

        @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: a */
        public final void mo29991a() {
            this.f79018b.suppressLayout(false);
        }

        @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: c */
        public final void mo17451c(AbstractC23659p abstractC23659p) {
            this.f79018b.suppressLayout(false);
            this.f79017a = true;
        }

        @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: d */
        public final void mo29992d() {
            this.f79018b.suppressLayout(true);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
            if (!this.f79017a) {
                this.f79018b.suppressLayout(false);
            }
            abstractC23659p.mo30032y(this);
        }
    }

    /* JADX INFO: renamed from: v5.c$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a */
        public int f79019a;

        /* JADX INFO: renamed from: b */
        public int f79020b;

        /* JADX INFO: renamed from: c */
        public int f79021c;

        /* JADX INFO: renamed from: d */
        public int f79022d;

        /* JADX INFO: renamed from: e */
        public final View f79023e;

        /* JADX INFO: renamed from: f */
        public int f79024f;

        /* JADX INFO: renamed from: g */
        public int f79025g;

        public h(View view) {
            this.f79023e = view;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m29995K(C23665v c23665v) {
        View view = c23665v.f79143b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = c23665v.f79142a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", c23665v.f79143b.getParent());
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        m29995K(c23665v);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        m29995K(c23665v);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    public final Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        int i10;
        C23646c c23646c;
        Animator animatorOfObject;
        if (c23665v == null || c23665v2 == null) {
            return null;
        }
        HashMap map = c23665v.f79142a;
        HashMap map2 = c23665v2.f79142a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i11 = rect.left;
        int i12 = rect2.left;
        int i13 = rect.top;
        int i14 = rect2.top;
        int i15 = rect.right;
        int i16 = rect2.right;
        int i17 = rect.bottom;
        int i18 = rect2.bottom;
        int i19 = i15 - i11;
        int i20 = i17 - i13;
        int i21 = i16 - i12;
        int i22 = i18 - i14;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i19 == 0 || i20 == 0) && (i21 == 0 || i22 == 0)) {
            i10 = 0;
        } else {
            i10 = (i11 == i12 && i13 == i14) ? 0 : 1;
            if (i15 != i16 || i17 != i18) {
                i10++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        C23667x.a aVar = C23667x.f79149a;
        View view = c23665v2.f79143b;
        view.setLeftTopRightBottom(i11, i13, i15, i17);
        if (i10 != 2) {
            c23646c = this;
            animatorOfObject = (i11 == i12 && i13 == i14) ? ObjectAnimator.ofObject(view, f79014h0, (TypeConverter) null, c23646c.f79099Z.m30034d(i15, i17, i16, i18)) : ObjectAnimator.ofObject(view, f79015i0, (TypeConverter) null, c23646c.f79099Z.m30034d(i11, i13, i12, i14));
        } else if (i19 == i21 && i20 == i22) {
            c23646c = this;
            animatorOfObject = ObjectAnimator.ofObject(view, f79016j0, (TypeConverter) null, c23646c.f79099Z.m30034d(i11, i13, i12, i14));
        } else {
            c23646c = this;
            h hVar = new h(view);
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(hVar, f79012f0, (TypeConverter) null, c23646c.f79099Z.m30034d(i11, i13, i12, i14));
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(hVar, f79013g0, (TypeConverter) null, c23646c.f79099Z.m30034d(i15, i17, i16, i18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new f(hVar));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            viewGroup4.suppressLayout(true);
            c23646c.m30027p().m30017a(new g(viewGroup4));
        }
        return animatorOfObject;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: r */
    public final String[] mo25124r() {
        return f79011e0;
    }
}
