package p408Ta;

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import bi.C10083v;
import java.util.ArrayList;
import kotlin.Pair;
import p112F3.C1255m;
import p438V0.AbstractC6987d0;
import p438V0.C7017y;

/* JADX INFO: renamed from: Ta.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6396Z extends AbstractC6987d0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Pair<Float, C7017y>[] f21516c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f21517d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f21518e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f21519f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f21520g;

    public C6396Z(Pair<Float, C7017y>[] pairArr, float f10, float f11, float f12, float f13) {
        this.f21516c = pairArr;
        this.f21517d = f10;
        this.f21518e = f11;
        this.f21519f = f12;
        this.f21520g = f13;
    }

    @Override // p438V0.AbstractC6987d0
    /* JADX INFO: renamed from: b */
    public final Shader mo8653b(long j10) {
        Pair<Float, C7017y>[] pairArr = this.f21516c;
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair<Float, C7017y> pair : pairArr) {
            arrayList.add(Float.valueOf(pair.getFirst().floatValue()));
        }
        float[] fArrM14424K0 = C10083v.m14424K0(arrayList);
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair<Float, C7017y> pair2 : pairArr) {
            arrayList2.add(Integer.valueOf(C1255m.m2187L(pair2.getSecond().f23614a)));
        }
        RadialGradient radialGradient = new RadialGradient(this.f21517d, this.f21518e, 1.0f, C10083v.m14425L0(arrayList2), fArrM14424K0, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setScale(this.f21519f, this.f21520g, this.f21517d, this.f21518e);
        radialGradient.setLocalMatrix(matrix);
        return radialGradient;
    }
}
