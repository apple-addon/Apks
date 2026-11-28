package p671ha;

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
import p910v5.AbstractC23659p;
import p910v5.C23665v;

/* JADX INFO: renamed from: ha.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18894d extends AbstractC23659p {

    /* JADX INFO: renamed from: g0 */
    public static final String[] f60674g0 = {"ChangeTextureViewTransform:matrix"};

    /* JADX INFO: renamed from: e0 */
    public final a f60675e0 = new a(Matrix.class, "transform");

    /* JADX INFO: renamed from: f0 */
    public final b f60676f0;

    /* JADX INFO: renamed from: ha.d$a */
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

    /* JADX INFO: renamed from: ha.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements TypeEvaluator<Matrix> {

        /* JADX INFO: renamed from: a */
        public FloatEvaluator f60677a;

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            float[] fArr2 = new float[9];
            matrix2.getValues(fArr2);
            FloatEvaluator floatEvaluator = this.f60677a;
            float[] fArr3 = {floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[0]), (Number) Float.valueOf(fArr2[0])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[1]), (Number) Float.valueOf(fArr2[1])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[2]), (Number) Float.valueOf(fArr2[2])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[3]), (Number) Float.valueOf(fArr2[3])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[4]), (Number) Float.valueOf(fArr2[4])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[5]), (Number) Float.valueOf(fArr2[5])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[6]), (Number) Float.valueOf(fArr2[6])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[7]), (Number) Float.valueOf(fArr2[7])).floatValue(), floatEvaluator.evaluate(f10, (Number) Float.valueOf(fArr[8]), (Number) Float.valueOf(fArr2[8])).floatValue()};
            Matrix matrix3 = new Matrix();
            matrix3.setValues(fArr3);
            return matrix3;
        }
    }

    public C18894d() {
        b bVar = new b();
        bVar.f60677a = new FloatEvaluator();
        this.f60676f0 = bVar;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        View view = c23665v.f79143b;
        if (view instanceof TextureView) {
            c23665v.f79142a.put("ChangeTextureViewTransform:matrix", ((TextureView) view).getTransform(null));
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        View view = c23665v.f79143b;
        if (view instanceof TextureView) {
            c23665v.f79142a.put("ChangeTextureViewTransform:matrix", ((TextureView) view).getTransform(null));
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    public final Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        if (c23665v == null || c23665v2 == null) {
            return null;
        }
        HashMap map = c23665v.f79142a;
        if (!map.containsKey("ChangeTextureViewTransform:matrix")) {
            return null;
        }
        HashMap map2 = c23665v2.f79142a;
        if (!map2.containsKey("ChangeTextureViewTransform:matrix")) {
            return null;
        }
        Matrix matrix = (Matrix) map.get("ChangeTextureViewTransform:matrix");
        Matrix matrix2 = (Matrix) map2.get("ChangeTextureViewTransform:matrix");
        return ObjectAnimator.ofObject(c23665v2.f79143b, this.f60675e0, this.f60676f0, matrix, matrix2);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: r */
    public final String[] mo25124r() {
        return f60674g0;
    }
}
