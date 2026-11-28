package p433v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.HashMap;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String[] f77275h0 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final a f77276i0 = new a(float[].class, "nonTranslations");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final b f77277j0 = new b(PointF.class, "translations");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f77278k0 = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f77279e0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f77280f0 = true;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Matrix f77281g0 = new Matrix();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<C0851e, float[]> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ float[] get(C0851e c0851e) {
            return null;
        }

        @Override // android.util.Property
        public final void set(C0851e c0851e, float[] fArr) {
            C0851e c0851e2 = c0851e;
            float[] fArr2 = fArr;
            c0851e2.getClass();
            System.arraycopy(fArr2, 0, c0851e2.f77294c, 0, fArr2.length);
            c0851e2.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Property<C0851e, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(C0851e c0851e) {
            return null;
        }

        @Override // android.util.Property
        public final void set(C0851e c0851e, PointF pointF) {
            C0851e c0851e2 = c0851e;
            PointF pointF2 = pointF;
            c0851e2.getClass();
            c0851e2.f77295d = pointF2.x;
            c0851e2.f77296e = pointF2.y;
            c0851e2.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f77282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l f77283b;

        @Override // p433v5.s, v5.p.d
        public final void a() {
            this.f77283b.setVisibility(4);
        }

        @Override // p433v5.s, v5.p.d
        public final void d() {
            this.f77283b.setVisibility(0);
        }

        @Override // v5.p.d
        public final void e(p pVar) {
            pVar.y(this);
            View view = this.f77282a;
            int i10 = l.f77319g;
            l lVar = (l) view.getTag(R.id.ghost_view);
            if (lVar != null) {
                int i11 = lVar.f77323d - 1;
                lVar.f77323d = i11;
                if (i11 <= 0) {
                    ((k) lVar.getParent()).removeView(lVar);
                }
            }
            view.setTag(R.id.transition_transform, null);
            view.setTag(R.id.parent_matrix, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f77284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Matrix f77285b = new Matrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f77286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f77287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f77288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final f f77289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final C0851e f77290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Matrix f77291h;

        public d(View view, f fVar, C0851e c0851e, Matrix matrix, boolean z10, boolean z11) {
            this.f77286c = z10;
            this.f77287d = z11;
            this.f77288e = view;
            this.f77289f = fVar;
            this.f77290g = c0851e;
            this.f77291h = matrix;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f77284a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z10 = this.f77284a;
            f fVar = this.f77289f;
            View view = this.f77288e;
            if (!z10) {
                if (this.f77286c && this.f77287d) {
                    Matrix matrix = this.f77285b;
                    matrix.set(this.f77291h);
                    view.setTag(R.id.transition_transform, matrix);
                    fVar.getClass();
                    String[] strArr = e.f77275h0;
                    view.setTranslationX(fVar.f77297a);
                    view.setTranslationY(fVar.f77298b);
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    E.d.o(view, fVar.f77299c);
                    view.setScaleX(fVar.f77300d);
                    view.setScaleY(fVar.f77301e);
                    view.setRotationX(fVar.f77302f);
                    view.setRotationY(fVar.f77303g);
                    view.setRotation(fVar.f77304h);
                } else {
                    view.setTag(R.id.transition_transform, null);
                    view.setTag(R.id.parent_matrix, null);
                }
            }
            x.a aVar = x.f77392a;
            view.setAnimationMatrix(null);
            fVar.getClass();
            String[] strArr2 = e.f77275h0;
            view.setTranslationX(fVar.f77297a);
            view.setTranslationY(fVar.f77298b);
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            E.d.o(view, fVar.f77299c);
            view.setScaleX(fVar.f77300d);
            view.setScaleY(fVar.f77301e);
            view.setRotationX(fVar.f77302f);
            view.setRotationY(fVar.f77303g);
            view.setRotation(fVar.f77304h);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            Matrix matrix = this.f77290g.f77292a;
            Matrix matrix2 = this.f77285b;
            matrix2.set(matrix);
            View view = this.f77288e;
            view.setTag(R.id.transition_transform, matrix2);
            f fVar = this.f77289f;
            fVar.getClass();
            String[] strArr = e.f77275h0;
            view.setTranslationX(fVar.f77297a);
            view.setTranslationY(fVar.f77298b);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.d.o(view, fVar.f77299c);
            view.setScaleX(fVar.f77300d);
            view.setScaleY(fVar.f77301e);
            view.setRotationX(fVar.f77302f);
            view.setRotationY(fVar.f77303g);
            view.setRotation(fVar.f77304h);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            View view = this.f77288e;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.d.o(view, 0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotationX(0.0f);
            view.setRotationY(0.0f);
            view.setRotation(0.0f);
        }
    }

    /* JADX INFO: renamed from: v5.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0851e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f77292a = new Matrix();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f77293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f77294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f77295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f77296e;

        public C0851e(View view, float[] fArr) {
            this.f77293b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f77294c = fArr2;
            this.f77295d = fArr2[2];
            this.f77296e = fArr2[5];
            a();
        }

        public final void a() {
            float f10 = this.f77295d;
            float[] fArr = this.f77294c;
            fArr[2] = f10;
            fArr[5] = this.f77296e;
            Matrix matrix = this.f77292a;
            matrix.setValues(fArr);
            x.a aVar = x.f77392a;
            this.f77293b.setAnimationMatrix(matrix);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f77297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f77298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f77299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f77300d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f77301e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f77302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f77303g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f77304h;

        public f(View view) {
            this.f77297a = view.getTranslationX();
            this.f77298b = view.getTranslationY();
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            this.f77299c = E.d.f(view);
            this.f77300d = view.getScaleX();
            this.f77301e = view.getScaleY();
            this.f77302f = view.getRotationX();
            this.f77303g = view.getRotationY();
            this.f77304h = view.getRotation();
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.f77297a == this.f77297a && fVar.f77298b == this.f77298b && fVar.f77299c == this.f77299c && fVar.f77300d == this.f77300d && fVar.f77301e == this.f77301e && fVar.f77302f == this.f77302f && fVar.f77303g == this.f77303g && fVar.f77304h == this.f77304h;
        }

        public final int hashCode() {
            float f10 = this.f77297a;
            int iFloatToIntBits = (f10 != 0.0f ? Float.floatToIntBits(f10) : 0) * 31;
            float f11 = this.f77298b;
            int iFloatToIntBits2 = (iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
            float f12 = this.f77299c;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
            float f13 = this.f77300d;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f13 != 0.0f ? Float.floatToIntBits(f13) : 0)) * 31;
            float f14 = this.f77301e;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f14 != 0.0f ? Float.floatToIntBits(f14) : 0)) * 31;
            float f15 = this.f77302f;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f15 != 0.0f ? Float.floatToIntBits(f15) : 0)) * 31;
            float f16 = this.f77303g;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f16 != 0.0f ? Float.floatToIntBits(f16) : 0)) * 31;
            float f17 = this.f77304h;
            return iFloatToIntBits7 + (f17 != 0.0f ? Float.floatToIntBits(f17) : 0);
        }
    }

    public final void K(v vVar) {
        View view = vVar.f77386b;
        if (view.getVisibility() == 8) {
            return;
        }
        HashMap map = vVar.f77385a;
        map.put("android:changeTransform:parent", view.getParent());
        map.put("android:changeTransform:transforms", new f(view));
        Matrix matrix = view.getMatrix();
        map.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.f77280f0) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            x.a aVar = x.f77392a;
            viewGroup.transformMatrixToGlobal(matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            map.put("android:changeTransform:parentMatrix", matrix2);
            map.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.transition_transform));
            map.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.parent_matrix));
        }
    }

    @Override // p433v5.p
    public final void e(v vVar) {
        K(vVar);
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        K(vVar);
        if (f77278k0) {
            return;
        }
        View view = vVar.f77386b;
        ((ViewGroup) view.getParent()).startViewTransition(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x029a, code lost:
    
        if (r4.getZ() > r1.getZ()) goto L84;
     */
    @Override // p433v5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator l(android.view.ViewGroup r25, p433v5.v r26, p433v5.v r27) {
        /*
            Method dump skipped, instruction units count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p433v5.e.l(android.view.ViewGroup, v5.v, v5.v):android.animation.Animator");
    }

    @Override // p433v5.p
    public final String[] r() {
        return f77275h0;
    }
}
