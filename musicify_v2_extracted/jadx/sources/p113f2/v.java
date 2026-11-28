package p113f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import p134g2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final float[][] f57776E = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final float[][] f57777F = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final float f57778A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final float f57779B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f57780C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f57781D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f57790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f57791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57792k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f57793m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float[] f57794n = new float[2];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int[] f57795o = new int[2];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f57796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f57797q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q f57798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f57799s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f57800t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f57801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f57802v;
    public final int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f57803x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f57804y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f57805z;

    public v(Context context, q qVar, XmlResourceParser xmlResourceParser) {
        this.f57782a = 0;
        this.f57783b = 0;
        this.f57784c = 0;
        this.f57785d = -1;
        this.f57786e = -1;
        this.f57787f = -1;
        this.f57788g = 0.5f;
        this.f57789h = 0.5f;
        this.f57790i = -1;
        this.f57791j = false;
        this.f57792k = 0.0f;
        this.l = 1.0f;
        this.f57799s = 4.0f;
        this.f57800t = 1.2f;
        this.f57801u = true;
        this.f57802v = 1.0f;
        this.w = 0;
        this.f57803x = 10.0f;
        this.f57804y = 10.0f;
        this.f57805z = 1.0f;
        this.f57778A = Float.NaN;
        this.f57779B = Float.NaN;
        this.f57780C = 0;
        this.f57781D = 0;
        this.f57798r = qVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58522r);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 16) {
                this.f57785d = typedArrayObtainStyledAttributes.getResourceId(index, this.f57785d);
            } else if (index == 17) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f57782a);
                this.f57782a = i11;
                float[] fArr = f57776E[i11];
                this.f57789h = fArr[0];
                this.f57788g = fArr[1];
            } else if (index == 1) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f57783b);
                this.f57783b = i12;
                if (i12 < 6) {
                    float[] fArr2 = f57777F[i12];
                    this.f57792k = fArr2[0];
                    this.l = fArr2[1];
                } else {
                    this.l = Float.NaN;
                    this.f57792k = Float.NaN;
                    this.f57791j = true;
                }
            } else if (index == 6) {
                this.f57799s = typedArrayObtainStyledAttributes.getFloat(index, this.f57799s);
            } else if (index == 5) {
                this.f57800t = typedArrayObtainStyledAttributes.getFloat(index, this.f57800t);
            } else if (index == 7) {
                this.f57801u = typedArrayObtainStyledAttributes.getBoolean(index, this.f57801u);
            } else if (index == 2) {
                this.f57802v = typedArrayObtainStyledAttributes.getFloat(index, this.f57802v);
            } else if (index == 3) {
                this.f57803x = typedArrayObtainStyledAttributes.getFloat(index, this.f57803x);
            } else if (index == 18) {
                this.f57786e = typedArrayObtainStyledAttributes.getResourceId(index, this.f57786e);
            } else if (index == 9) {
                this.f57784c = typedArrayObtainStyledAttributes.getInt(index, this.f57784c);
            } else if (index == 8) {
                this.w = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 4) {
                this.f57787f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 10) {
                this.f57790i = typedArrayObtainStyledAttributes.getResourceId(index, this.f57790i);
            } else if (index == 12) {
                this.f57804y = typedArrayObtainStyledAttributes.getFloat(index, this.f57804y);
            } else if (index == 13) {
                this.f57805z = typedArrayObtainStyledAttributes.getFloat(index, this.f57805z);
            } else if (index == 14) {
                this.f57778A = typedArrayObtainStyledAttributes.getFloat(index, this.f57778A);
            } else if (index == 15) {
                this.f57779B = typedArrayObtainStyledAttributes.getFloat(index, this.f57779B);
            } else if (index == 11) {
                this.f57780C = typedArrayObtainStyledAttributes.getInt(index, this.f57780C);
            } else if (index == 0) {
                this.f57781D = typedArrayObtainStyledAttributes.getInt(index, this.f57781D);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f57787f;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final RectF b(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f57786e;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final void c(boolean z10) {
        float[][] fArr = f57776E;
        float[][] fArr2 = f57777F;
        if (z10) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f57782a];
        this.f57789h = fArr3[0];
        this.f57788g = fArr3[1];
        int i10 = this.f57783b;
        if (i10 >= 6) {
            return;
        }
        float[] fArr4 = fArr2[i10];
        this.f57792k = fArr4[0];
        this.l = fArr4[1];
    }

    public final String toString() {
        if (Float.isNaN(this.f57792k)) {
            return "rotation";
        }
        return this.f57792k + " , " + this.l;
    }
}
