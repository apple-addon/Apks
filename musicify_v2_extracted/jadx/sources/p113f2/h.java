package p113f2;

import X1.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import p092e2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f57524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f57526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f57527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57529k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f57532o;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f57533a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f57533a = sparseIntArray;
            sparseIntArray.append(4, 1);
            sparseIntArray.append(2, 2);
            sparseIntArray.append(11, 3);
            sparseIntArray.append(0, 4);
            sparseIntArray.append(1, 5);
            sparseIntArray.append(8, 6);
            sparseIntArray.append(9, 7);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(10, 8);
            sparseIntArray.append(7, 11);
            sparseIntArray.append(6, 12);
            sparseIntArray.append(5, 10);
        }
    }

    public h() {
        this.f57534e = -1;
        this.f57524f = null;
        this.f57525g = -1;
        this.f57526h = 0;
        this.f57527i = Float.NaN;
        this.f57528j = Float.NaN;
        this.f57529k = Float.NaN;
        this.l = Float.NaN;
        this.f57530m = Float.NaN;
        this.f57531n = Float.NaN;
        this.f57532o = 0;
    }

    @Override // p113f2.d
    public final void a(HashMap<String, d> map) {
        throw null;
    }

    @Override // p113f2.d
    /* JADX INFO: renamed from: b */
    public final d clone() {
        h hVar = new h();
        super.c(this);
        hVar.f57524f = this.f57524f;
        hVar.f57525g = this.f57525g;
        hVar.f57526h = this.f57526h;
        hVar.f57527i = this.f57527i;
        hVar.f57528j = Float.NaN;
        hVar.f57529k = this.f57529k;
        hVar.l = this.l;
        hVar.f57530m = this.f57530m;
        hVar.f57531n = this.f57531n;
        return hVar;
    }

    @Override // p113f2.d
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58514i);
        SparseIntArray sparseIntArray = a.f57533a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f57533a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (q.f57622i1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f57486b);
                        this.f57486b = resourceId;
                        if (resourceId == -1) {
                            this.f57487c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f57487c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f57486b = typedArrayObtainStyledAttributes.getResourceId(index, this.f57486b);
                    }
                    break;
                case 2:
                    this.f57485a = typedArrayObtainStyledAttributes.getInt(index, this.f57485a);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f57524f = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f57524f = c.f25410c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f57534e = typedArrayObtainStyledAttributes.getInteger(index, this.f57534e);
                    break;
                case 5:
                    this.f57526h = typedArrayObtainStyledAttributes.getInt(index, this.f57526h);
                    break;
                case 6:
                    this.f57529k = typedArrayObtainStyledAttributes.getFloat(index, this.f57529k);
                    break;
                case 7:
                    this.l = typedArrayObtainStyledAttributes.getFloat(index, this.l);
                    break;
                case 8:
                    float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f57528j);
                    this.f57527i = f10;
                    this.f57528j = f10;
                    break;
                case 9:
                    this.f57532o = typedArrayObtainStyledAttributes.getInt(index, this.f57532o);
                    break;
                case 10:
                    this.f57525g = typedArrayObtainStyledAttributes.getInt(index, this.f57525g);
                    break;
                case 11:
                    this.f57527i = typedArrayObtainStyledAttributes.getFloat(index, this.f57527i);
                    break;
                case 12:
                    this.f57528j = typedArrayObtainStyledAttributes.getFloat(index, this.f57528j);
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }
}
