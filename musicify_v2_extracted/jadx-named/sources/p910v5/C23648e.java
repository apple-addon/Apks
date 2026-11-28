package p910v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: v5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23648e extends AbstractC23659p {

    /* JADX INFO: renamed from: h0 */
    public static final String[] f79031h0 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* JADX INFO: renamed from: i0 */
    public static final a f79032i0 = new a(float[].class, "nonTranslations");

    /* JADX INFO: renamed from: j0 */
    public static final b f79033j0 = new b(PointF.class, "translations");

    /* JADX INFO: renamed from: k0 */
    public static final boolean f79034k0 = true;

    /* JADX INFO: renamed from: e0 */
    public final boolean f79035e0 = true;

    /* JADX INFO: renamed from: f0 */
    public final boolean f79036f0 = true;

    /* JADX INFO: renamed from: g0 */
    public final Matrix f79037g0 = new Matrix();

    /* JADX INFO: renamed from: v5.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<e, float[]> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ float[] get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(e eVar, float[] fArr) {
            e eVar2 = eVar;
            float[] fArr2 = fArr;
            eVar2.getClass();
            System.arraycopy(fArr2, 0, eVar2.f79050c, 0, fArr2.length);
            eVar2.m29998a();
        }
    }

    /* JADX INFO: renamed from: v5.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Property<e, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(e eVar, PointF pointF) {
            e eVar2 = eVar;
            PointF pointF2 = pointF;
            eVar2.getClass();
            eVar2.f79051d = pointF2.x;
            eVar2.f79052e = pointF2.y;
            eVar2.m29998a();
        }
    }

    /* JADX INFO: renamed from: v5.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends C23662s {

        /* JADX INFO: renamed from: a */
        public View f79038a;

        /* JADX INFO: renamed from: b */
        public C23655l f79039b;

        @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: a */
        public final void mo29991a() {
            this.f79039b.setVisibility(4);
        }

        @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: d */
        public final void mo29992d() {
            this.f79039b.setVisibility(0);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
            abstractC23659p.mo30032y(this);
            View view = this.f79038a;
            int i10 = C23655l.f79075g;
            C23655l c23655l = (C23655l) view.getTag(R.id.ghost_view);
            if (c23655l != null) {
                int i11 = c23655l.f79079d - 1;
                c23655l.f79079d = i11;
                if (i11 <= 0) {
                    ((C23654k) c23655l.getParent()).removeView(c23655l);
                }
            }
            view.setTag(R.id.transition_transform, null);
            view.setTag(R.id.parent_matrix, null);
        }
    }

    /* JADX INFO: renamed from: v5.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f79040a;

        /* JADX INFO: renamed from: b */
        public final Matrix f79041b = new Matrix();

        /* JADX INFO: renamed from: c */
        public final boolean f79042c;

        /* JADX INFO: renamed from: d */
        public final boolean f79043d;

        /* JADX INFO: renamed from: e */
        public final View f79044e;

        /* JADX INFO: renamed from: f */
        public final f f79045f;

        /* JADX INFO: renamed from: g */
        public final e f79046g;

        /* JADX INFO: renamed from: h */
        public final Matrix f79047h;

        public d(View view, f fVar, e eVar, Matrix matrix, boolean z10, boolean z11) {
            this.f79042c = z10;
            this.f79043d = z11;
            this.f79044e = view;
            this.f79045f = fVar;
            this.f79046g = eVar;
            this.f79047h = matrix;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f79040a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z10 = this.f79040a;
            f fVar = this.f79045f;
            View view = this.f79044e;
            if (!z10) {
                if (this.f79042c && this.f79043d) {
                    Matrix matrix = this.f79041b;
                    matrix.set(this.f79047h);
                    view.setTag(R.id.transition_transform, matrix);
                    fVar.getClass();
                    String[] strArr = C23648e.f79031h0;
                    view.setTranslationX(fVar.f79053a);
                    view.setTranslationY(fVar.f79054b);
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    C24861E.d.m30946o(view, fVar.f79055c);
                    view.setScaleX(fVar.f79056d);
                    view.setScaleY(fVar.f79057e);
                    view.setRotationX(fVar.f79058f);
                    view.setRotationY(fVar.f79059g);
                    view.setRotation(fVar.f79060h);
                } else {
                    view.setTag(R.id.transition_transform, null);
                    view.setTag(R.id.parent_matrix, null);
                }
            }
            C23667x.a aVar = C23667x.f79149a;
            view.setAnimationMatrix(null);
            fVar.getClass();
            String[] strArr2 = C23648e.f79031h0;
            view.setTranslationX(fVar.f79053a);
            view.setTranslationY(fVar.f79054b);
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            C24861E.d.m30946o(view, fVar.f79055c);
            view.setScaleX(fVar.f79056d);
            view.setScaleY(fVar.f79057e);
            view.setRotationX(fVar.f79058f);
            view.setRotationY(fVar.f79059g);
            view.setRotation(fVar.f79060h);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            Matrix matrix = this.f79046g.f79048a;
            Matrix matrix2 = this.f79041b;
            matrix2.set(matrix);
            View view = this.f79044e;
            view.setTag(R.id.transition_transform, matrix2);
            f fVar = this.f79045f;
            fVar.getClass();
            String[] strArr = C23648e.f79031h0;
            view.setTranslationX(fVar.f79053a);
            view.setTranslationY(fVar.f79054b);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30946o(view, fVar.f79055c);
            view.setScaleX(fVar.f79056d);
            view.setScaleY(fVar.f79057e);
            view.setRotationX(fVar.f79058f);
            view.setRotationY(fVar.f79059g);
            view.setRotation(fVar.f79060h);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            View view = this.f79044e;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30946o(view, 0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotationX(0.0f);
            view.setRotationY(0.0f);
            view.setRotation(0.0f);
        }
    }

    /* JADX INFO: renamed from: v5.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final Matrix f79048a = new Matrix();

        /* JADX INFO: renamed from: b */
        public final View f79049b;

        /* JADX INFO: renamed from: c */
        public final float[] f79050c;

        /* JADX INFO: renamed from: d */
        public float f79051d;

        /* JADX INFO: renamed from: e */
        public float f79052e;

        public e(View view, float[] fArr) {
            this.f79049b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f79050c = fArr2;
            this.f79051d = fArr2[2];
            this.f79052e = fArr2[5];
            m29998a();
        }

        /* JADX INFO: renamed from: a */
        public final void m29998a() {
            float f10 = this.f79051d;
            float[] fArr = this.f79050c;
            fArr[2] = f10;
            fArr[5] = this.f79052e;
            Matrix matrix = this.f79048a;
            matrix.setValues(fArr);
            C23667x.a aVar = C23667x.f79149a;
            this.f79049b.setAnimationMatrix(matrix);
        }
    }

    /* JADX INFO: renamed from: v5.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final float f79053a;

        /* JADX INFO: renamed from: b */
        public final float f79054b;

        /* JADX INFO: renamed from: c */
        public final float f79055c;

        /* JADX INFO: renamed from: d */
        public final float f79056d;

        /* JADX INFO: renamed from: e */
        public final float f79057e;

        /* JADX INFO: renamed from: f */
        public final float f79058f;

        /* JADX INFO: renamed from: g */
        public final float f79059g;

        /* JADX INFO: renamed from: h */
        public final float f79060h;

        public f(View view) {
            this.f79053a = view.getTranslationX();
            this.f79054b = view.getTranslationY();
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            this.f79055c = C24861E.d.m30937f(view);
            this.f79056d = view.getScaleX();
            this.f79057e = view.getScaleY();
            this.f79058f = view.getRotationX();
            this.f79059g = view.getRotationY();
            this.f79060h = view.getRotation();
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.f79053a == this.f79053a && fVar.f79054b == this.f79054b && fVar.f79055c == this.f79055c && fVar.f79056d == this.f79056d && fVar.f79057e == this.f79057e && fVar.f79058f == this.f79058f && fVar.f79059g == this.f79059g && fVar.f79060h == this.f79060h;
        }

        public final int hashCode() {
            float f10 = this.f79053a;
            int iFloatToIntBits = (f10 != 0.0f ? Float.floatToIntBits(f10) : 0) * 31;
            float f11 = this.f79054b;
            int iFloatToIntBits2 = (iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
            float f12 = this.f79055c;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
            float f13 = this.f79056d;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f13 != 0.0f ? Float.floatToIntBits(f13) : 0)) * 31;
            float f14 = this.f79057e;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f14 != 0.0f ? Float.floatToIntBits(f14) : 0)) * 31;
            float f15 = this.f79058f;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f15 != 0.0f ? Float.floatToIntBits(f15) : 0)) * 31;
            float f16 = this.f79059g;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f16 != 0.0f ? Float.floatToIntBits(f16) : 0)) * 31;
            float f17 = this.f79060h;
            return iFloatToIntBits7 + (f17 != 0.0f ? Float.floatToIntBits(f17) : 0);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m29997K(C23665v c23665v) {
        View view = c23665v.f79143b;
        if (view.getVisibility() == 8) {
            return;
        }
        HashMap map = c23665v.f79142a;
        map.put("android:changeTransform:parent", view.getParent());
        map.put("android:changeTransform:transforms", new f(view));
        Matrix matrix = view.getMatrix();
        map.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.f79036f0) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            C23667x.a aVar = C23667x.f79149a;
            viewGroup.transformMatrixToGlobal(matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            map.put("android:changeTransform:parentMatrix", matrix2);
            map.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.transition_transform));
            map.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.parent_matrix));
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        m29997K(c23665v);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        m29997K(c23665v);
        if (f79034k0) {
            return;
        }
        View view = c23665v.f79143b;
        ((ViewGroup) view.getParent()).startViewTransition(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x029a, code lost:
    
        if (r4.getZ() > r1.getZ()) goto L84;
     */
    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder;
        int i10;
        boolean z10;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z11;
        C23654k c23654k;
        C23665v c23665vM30026o;
        if (c23665v == null || c23665v2 == null) {
            return null;
        }
        HashMap map = c23665v.f79142a;
        if (!map.containsKey("android:changeTransform:parent")) {
            return null;
        }
        HashMap map2 = c23665v2.f79142a;
        if (!map2.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeTransform:parent");
        View view = (ViewGroup) map2.get("android:changeTransform:parent");
        boolean z12 = this.f79036f0 && (!(m30029v(viewGroup2) && m30029v(view)) ? viewGroup2 == view : !((c23665vM30026o = m30026o(viewGroup2, true)) == null || view != c23665vM30026o.f79143b));
        Matrix matrix = (Matrix) map.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            map.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) map.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            map.put("android:changeTransform:parentMatrix", matrix2);
        }
        View view2 = c23665v2.f79143b;
        if (z12) {
            Matrix matrix3 = (Matrix) map2.get("android:changeTransform:parentMatrix");
            view2.setTag(R.id.parent_matrix, matrix3);
            Matrix matrix4 = this.f79037g0;
            matrix4.reset();
            matrix3.invert(matrix4);
            Matrix matrix5 = (Matrix) map.get("android:changeTransform:matrix");
            if (matrix5 == null) {
                matrix5 = new Matrix();
                map.put("android:changeTransform:matrix", matrix5);
            }
            matrix5.postConcat((Matrix) map.get("android:changeTransform:parentMatrix"));
            matrix5.postConcat(matrix4);
        }
        Matrix matrix6 = (Matrix) map.get("android:changeTransform:matrix");
        Matrix matrix7 = (Matrix) map2.get("android:changeTransform:matrix");
        if (matrix6 == null) {
            matrix6 = C23656m.f79083a;
        }
        if (matrix7 == null) {
            matrix7 = C23656m.f79083a;
        }
        if (matrix6.equals(matrix7)) {
            objectAnimatorOfPropertyValuesHolder = null;
        } else {
            f fVar = (f) map2.get("android:changeTransform:transforms");
            view2.setTranslationX(0.0f);
            view2.setTranslationY(0.0f);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30946o(view2, 0.0f);
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            view2.setRotationX(0.0f);
            view2.setRotationY(0.0f);
            view2.setRotation(0.0f);
            float[] fArr = new float[9];
            matrix6.getValues(fArr);
            float[] fArr2 = new float[9];
            matrix7.getValues(fArr2);
            e eVar = new e(view2, fArr);
            C23650g c23650g = new C23650g();
            c23650g.f79063a = new float[9];
            Matrix matrix8 = matrix7;
            objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(eVar, PropertyValuesHolder.ofObject(f79032i0, c23650g, fArr, fArr2), PropertyValuesHolder.ofObject(f79033j0, (TypeConverter) null, this.f79099Z.m30034d(fArr[2], fArr[5], fArr2[2], fArr2[5])));
            d dVar = new d(view2, fVar, eVar, matrix8, z12, this.f79035e0);
            objectAnimatorOfPropertyValuesHolder.addListener(dVar);
            objectAnimatorOfPropertyValuesHolder.addPauseListener(dVar);
        }
        View view3 = c23665v.f79143b;
        boolean z13 = f79034k0;
        if (z12 && objectAnimatorOfPropertyValuesHolder != null && this.f79035e0) {
            Matrix matrix9 = new Matrix((Matrix) map2.get("android:changeTransform:parentMatrix"));
            C23667x.a aVar = C23667x.f79149a;
            viewGroup.transformMatrixToLocal(matrix9);
            int i11 = C23655l.f79075g;
            if (!(view2.getParent() instanceof ViewGroup)) {
                throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
            }
            int i12 = C23654k.f79072c;
            C23654k c23654k2 = (C23654k) viewGroup.getTag(R.id.ghost_view_holder);
            C23655l c23655l = (C23655l) view2.getTag(R.id.ghost_view);
            if (c23655l == null || (c23654k = (C23654k) c23655l.getParent()) == c23654k2) {
                i10 = 0;
            } else {
                i10 = c23655l.f79079d;
                c23654k.removeView(c23655l);
                c23655l = null;
            }
            if (c23655l == null) {
                c23655l = new C23655l(view2);
                c23655l.f79080e = matrix9;
                if (c23654k2 == null) {
                    c23654k2 = new C23654k(viewGroup.getContext());
                    c23654k2.setClipChildren(false);
                    c23654k2.f79073a = viewGroup;
                    viewGroup.setTag(R.id.ghost_view_holder, c23654k2);
                    C24861E.m30916a(viewGroup, c23654k2);
                    c23654k2.f79074b = true;
                } else {
                    if (!c23654k2.f79074b) {
                        throw new IllegalStateException("This GhostViewHolder is detached!");
                    }
                    ViewGroup viewGroup3 = c23654k2.f79073a;
                    viewGroup3.getOverlay().remove(c23654k2);
                    viewGroup3.getOverlay().add(c23654k2);
                }
                c23654k2.setLeftTopRightBottom(c23654k2.getLeft(), c23654k2.getTop(), viewGroup.getWidth() + c23654k2.getLeft(), viewGroup.getHeight() + c23654k2.getTop());
                c23655l.setLeftTopRightBottom(c23655l.getLeft(), c23655l.getTop(), viewGroup.getWidth() + c23655l.getLeft(), viewGroup.getHeight() + c23655l.getTop());
                ArrayList arrayList3 = new ArrayList();
                C23654k.m30003a(c23655l.f79078c, arrayList3);
                ArrayList arrayList4 = new ArrayList();
                int childCount = c23654k2.getChildCount() - 1;
                int i13 = 0;
                while (i13 <= childCount) {
                    int i14 = (i13 + childCount) / 2;
                    C23654k.m30003a(((C23655l) c23654k2.getChildAt(i14)).f79078c, arrayList4);
                    if (arrayList3.isEmpty() || arrayList4.isEmpty()) {
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        z11 = z13;
                    } else {
                        z11 = z13;
                        if (arrayList3.get(0) != arrayList4.get(0)) {
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                        } else {
                            int iMin = Math.min(arrayList3.size(), arrayList4.size());
                            int i15 = 1;
                            while (true) {
                                if (i15 < iMin) {
                                    View view4 = (View) arrayList3.get(i15);
                                    arrayList = arrayList3;
                                    View view5 = (View) arrayList4.get(i15);
                                    if (view4 != view5) {
                                        ViewGroup viewGroup4 = (ViewGroup) view4.getParent();
                                        int childCount2 = viewGroup4.getChildCount();
                                        if (view4.getZ() != view5.getZ()) {
                                            arrayList2 = arrayList4;
                                        } else {
                                            arrayList2 = arrayList4;
                                            int i16 = 0;
                                            while (true) {
                                                if (i16 < childCount2) {
                                                    int i17 = childCount2;
                                                    View childAt = viewGroup4.getChildAt(viewGroup4.getChildDrawingOrder(i16));
                                                    if (childAt != view4) {
                                                        if (childAt != view5) {
                                                            i16++;
                                                            childCount2 = i17;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        arrayList2.clear();
                                        arrayList3 = arrayList;
                                        z13 = z11;
                                        arrayList4 = arrayList2;
                                    } else {
                                        i15++;
                                        arrayList3 = arrayList;
                                    }
                                } else {
                                    arrayList = arrayList3;
                                    arrayList2 = arrayList4;
                                    if (arrayList2.size() == iMin) {
                                        i13 = i14 + 1;
                                    }
                                    arrayList2.clear();
                                    arrayList3 = arrayList;
                                    z13 = z11;
                                    arrayList4 = arrayList2;
                                }
                                childCount = i14 - 1;
                                arrayList2.clear();
                                arrayList3 = arrayList;
                                z13 = z11;
                                arrayList4 = arrayList2;
                            }
                        }
                    }
                    i13 = i14 + 1;
                    arrayList2.clear();
                    arrayList3 = arrayList;
                    z13 = z11;
                    arrayList4 = arrayList2;
                }
                z10 = z13;
                if (i13 < 0 || i13 >= c23654k2.getChildCount()) {
                    c23654k2.addView(c23655l);
                } else {
                    c23654k2.addView(c23655l, i13);
                }
                c23655l.f79079d = i10;
            } else {
                z10 = z13;
                c23655l.f79080e = matrix9;
            }
            c23655l.f79079d++;
            c23655l.f79076a = (ViewGroup) map.get("android:changeTransform:parent");
            c23655l.f79077b = view3;
            AbstractC23659p abstractC23659p = this;
            while (true) {
                AbstractC23659p abstractC23659p2 = abstractC23659p.f79109k;
                if (abstractC23659p2 == null) {
                    break;
                }
                abstractC23659p = abstractC23659p2;
            }
            c cVar = new c();
            cVar.f79038a = view2;
            cVar.f79039b = c23655l;
            abstractC23659p.m30017a(cVar);
            if (z10) {
                if (view3 != view2) {
                    view3.setTransitionAlpha(0.0f);
                }
                view2.setTransitionAlpha(1.0f);
                return objectAnimatorOfPropertyValuesHolder;
            }
        } else if (!z13) {
            viewGroup2.endViewTransition(view3);
        }
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: r */
    public final String[] mo25124r() {
        return f79031h0;
    }
}
