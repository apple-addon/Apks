package p161ha;

import android.animation.Animator;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import p433v5.p;
import p433v5.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends p {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String[] f59114g0 = {"ChangeTextureViewTransform:matrix"};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f59115e0 = new a(Matrix.class, "transform");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f59116f0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<View, Matrix> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ Matrix get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Matrix matrix) {
            View view2 = view;
            Matrix matrix2 = matrix;
            if (view2 instanceof TextureView) {
                ((TextureView) view2).setTransform(matrix2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements TypeEvaluator<Matrix> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FloatEvaluator f59117a;

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            float[] fArr2 = new float[9];
            matrix2.getValues(fArr2);
            FloatEvaluator floatEvaluator = this.f59117a;
            float[] fArr3 = {floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[0]), (Number) Float.valueOf(fArr2[0])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[1]), (Number) Float.valueOf(fArr2[1])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[2]), (Number) Float.valueOf(fArr2[2])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[3]), (Number) Float.valueOf(fArr2[3])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[4]), (Number) Float.valueOf(fArr2[4])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[5]), (Number) Float.valueOf(fArr2[5])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[6]), (Number) Float.valueOf(fArr2[6])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[7]), (Number) Float.valueOf(fArr2[7])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[8]), (Number) Float.valueOf(fArr2[8])).floatValue()};
            Matrix matrix3 = new Matrix();
            matrix3.setValues(fArr3);
            return matrix3;
        }
    }

    public d() {
        b bVar = new b();
        bVar.f59117a = new FloatEvaluator();
        this.f59116f0 = bVar;
    }

    @Override // p433v5.p
    public final void e(v vVar) {
        View view = vVar.f77386b;
        if (view instanceof TextureView) {
            vVar.f77385a.put("ChangeTextureViewTransform:matrix", ((TextureView) view).getTransform(null));
        }
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        View view = vVar.f77386b;
        if (view instanceof TextureView) {
            vVar.f77385a.put("ChangeTextureViewTransform:matrix", ((TextureView) view).getTransform(null));
        }
    }

    @Override // p433v5.p
    public final Animator l(ViewGroup viewGroup, v vVar, v vVar2) {
        if (vVar == null || vVar2 == null) {
            return null;
        }
        HashMap map = vVar.f77385a;
        if (!map.containsKey("ChangeTextureViewTransform:matrix")) {
            return null;
        }
        HashMap map2 = vVar2.f77385a;
        if (!map2.containsKey("ChangeTextureViewTransform:matrix")) {
            return null;
        }
        Matrix matrix = (Matrix) map.get("ChangeTextureViewTransform:matrix");
        Matrix matrix2 = (Matrix) map2.get("ChangeTextureViewTransform:matrix");
        return ObjectAnimator.ofObject(vVar2.f77386b, this.f59115e0, this.f59116f0, matrix, matrix2);
    }

    @Override // p433v5.p
    public final String[] r() {
        return f59114g0;
    }
}
