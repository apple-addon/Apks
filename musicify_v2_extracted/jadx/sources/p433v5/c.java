package p433v5;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String[] f77255e0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final a f77256f0 = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final b f77257g0 = new b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final C0850c f77258h0 = new C0850c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final d f77259i0 = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final e f77260j0 = new e(PointF.class, "position");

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
            hVar2.f77263a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            hVar2.f77264b = iRound;
            int i10 = hVar2.f77268f + 1;
            hVar2.f77268f = i10;
            if (i10 == hVar2.f77269g) {
                int i11 = hVar2.f77263a;
                int i12 = hVar2.f77265c;
                int i13 = hVar2.f77266d;
                x.a aVar = x.f77392a;
                hVar2.f77267e.setLeftTopRightBottom(i11, iRound, i12, i13);
                hVar2.f77268f = 0;
                hVar2.f77269g = 0;
            }
        }
    }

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
            hVar2.f77265c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            hVar2.f77266d = iRound;
            int i10 = hVar2.f77269g + 1;
            hVar2.f77269g = i10;
            if (hVar2.f77268f == i10) {
                int i11 = hVar2.f77263a;
                int i12 = hVar2.f77264b;
                int i13 = hVar2.f77265c;
                x.a aVar = x.f77392a;
                hVar2.f77267e.setLeftTopRightBottom(i11, i12, i13, iRound);
                hVar2.f77268f = 0;
                hVar2.f77269g = 0;
            }
        }
    }

    /* JADX INFO: renamed from: v5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0850c extends Property<View, PointF> {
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
            x.a aVar = x.f77392a;
            view2.setLeftTopRightBottom(left, top, iRound, iRound2);
        }
    }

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
            x.a aVar = x.f77392a;
            view2.setLeftTopRightBottom(iRound, iRound2, right, bottom);
        }
    }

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
            x.a aVar = x.f77392a;
            view2.setLeftTopRightBottom(iRound, iRound2, width, height);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends AnimatorListenerAdapter {
        private final h mViewBounds;

        public f(h hVar) {
            this.mViewBounds = hVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f77261a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ViewGroup f77262b;

        public g(ViewGroup viewGroup) {
            this.f77262b = viewGroup;
        }

        @Override // p433v5.s, v5.p.d
        public final void a() {
            this.f77262b.suppressLayout(false);
        }

        @Override // p433v5.s, v5.p.d
        public final void c(p pVar) {
            this.f77262b.suppressLayout(false);
            this.f77261a = true;
        }

        @Override // p433v5.s, v5.p.d
        public final void d() {
            this.f77262b.suppressLayout(true);
        }

        @Override // v5.p.d
        public final void e(p pVar) {
            if (!this.f77261a) {
                this.f77262b.suppressLayout(false);
            }
            pVar.y(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f77264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f77265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f77267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f77268f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f77269g;

        public h(View view) {
            this.f77267e = view;
        }
    }

    public static void K(v vVar) {
        View view = vVar.f77386b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = vVar.f77385a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", vVar.f77386b.getParent());
    }

    @Override // p433v5.p
    public final void e(v vVar) {
        K(vVar);
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        K(vVar);
    }

    @Override // p433v5.p
    public final Animator l(ViewGroup viewGroup, v vVar, v vVar2) {
        int i10;
        c cVar;
        Animator animatorOfObject;
        if (vVar == null || vVar2 == null) {
            return null;
        }
        HashMap map = vVar.f77385a;
        HashMap map2 = vVar2.f77385a;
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
        x.a aVar = x.f77392a;
        View view = vVar2.f77386b;
        view.setLeftTopRightBottom(i11, i13, i15, i17);
        if (i10 != 2) {
            cVar = this;
            animatorOfObject = (i11 == i12 && i13 == i14) ? ObjectAnimator.ofObject(view, f77258h0, (TypeConverter) null, cVar.f77343Z.d(i15, i17, i16, i18)) : ObjectAnimator.ofObject(view, f77259i0, (TypeConverter) null, cVar.f77343Z.d(i11, i13, i12, i14));
        } else if (i19 == i21 && i20 == i22) {
            cVar = this;
            animatorOfObject = ObjectAnimator.ofObject(view, f77260j0, (TypeConverter) null, cVar.f77343Z.d(i11, i13, i12, i14));
        } else {
            cVar = this;
            h hVar = new h(view);
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(hVar, f77256f0, (TypeConverter) null, cVar.f77343Z.d(i11, i13, i12, i14));
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(hVar, f77257g0, (TypeConverter) null, cVar.f77343Z.d(i15, i17, i16, i18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new f(hVar));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            viewGroup4.suppressLayout(true);
            cVar.p().a(new g(viewGroup4));
        }
        return animatorOfObject;
    }

    @Override // p433v5.p
    public final String[] r() {
        return f77255e0;
    }
}
