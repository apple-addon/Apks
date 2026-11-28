package Ta;

import V0.C2558y;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z extends V0.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pair<Float, C2558y>[] f21251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f21252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f21253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f21254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f21255g;

    public Z(Pair<Float, C2558y>[] pairArr, float f10, float f11, float f12, float f13) {
        this.f21251c = pairArr;
        this.f21252d = f10;
        this.f21253e = f11;
        this.f21254f = f12;
        this.f21255g = f13;
    }

    @Override // V0.d0
    public final Shader b(long j10) {
        Pair<Float, C2558y>[] pairArr = this.f21251c;
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair<Float, C2558y> pair : pairArr) {
            arrayList.add(Float.valueOf(pair.getFirst().floatValue()));
        }
        float[] fArrK0 = p042bi.v.K0(arrayList);
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair<Float, C2558y> pair2 : pairArr) {
            arrayList2.add(Integer.valueOf(F3.m.L(pair2.getSecond().f23313a)));
        }
        RadialGradient radialGradient = new RadialGradient(this.f21252d, this.f21253e, 1.0f, p042bi.v.L0(arrayList2), fArrK0, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setScale(this.f21254f, this.f21255g, this.f21252d, this.f21253e);
        radialGradient.setLocalMatrix(matrix);
        return radialGradient;
    }
}
