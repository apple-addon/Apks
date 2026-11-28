package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18379v {

    /* JADX INFO: renamed from: E */
    public static final float[][] f59312E = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: F */
    public static final float[][] f59313F = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: A */
    public final float f59314A;

    /* JADX INFO: renamed from: B */
    public final float f59315B;

    /* JADX INFO: renamed from: C */
    public final int f59316C;

    /* JADX INFO: renamed from: D */
    public final int f59317D;

    /* JADX INFO: renamed from: a */
    public final int f59318a;

    /* JADX INFO: renamed from: b */
    public final int f59319b;

    /* JADX INFO: renamed from: c */
    public final int f59320c;

    /* JADX INFO: renamed from: d */
    public final int f59321d;

    /* JADX INFO: renamed from: e */
    public final int f59322e;

    /* JADX INFO: renamed from: f */
    public final int f59323f;

    /* JADX INFO: renamed from: g */
    public float f59324g;

    /* JADX INFO: renamed from: h */
    public float f59325h;

    /* JADX INFO: renamed from: i */
    public final int f59326i;

    /* JADX INFO: renamed from: j */
    public final boolean f59327j;

    /* JADX INFO: renamed from: k */
    public float f59328k;

    /* JADX INFO: renamed from: l */
    public float f59329l;

    /* JADX INFO: renamed from: m */
    public boolean f59330m = false;

    /* JADX INFO: renamed from: n */
    public final float[] f59331n = new float[2];

    /* JADX INFO: renamed from: o */
    public final int[] f59332o = new int[2];

    /* JADX INFO: renamed from: p */
    public float f59333p;

    /* JADX INFO: renamed from: q */
    public float f59334q;

    /* JADX INFO: renamed from: r */
    public final C18374q f59335r;

    /* JADX INFO: renamed from: s */
    public final float f59336s;

    /* JADX INFO: renamed from: t */
    public final float f59337t;

    /* JADX INFO: renamed from: u */
    public final boolean f59338u;

    /* JADX INFO: renamed from: v */
    public final float f59339v;

    /* JADX INFO: renamed from: w */
    public final int f59340w;

    /* JADX INFO: renamed from: x */
    public final float f59341x;

    /* JADX INFO: renamed from: y */
    public final float f59342y;

    /* JADX INFO: renamed from: z */
    public final float f59343z;

    public C18379v(Context context, C18374q c18374q, XmlResourceParser xmlResourceParser) {
        this.f59318a = 0;
        this.f59319b = 0;
        this.f59320c = 0;
        this.f59321d = -1;
        this.f59322e = -1;
        this.f59323f = -1;
        this.f59324g = 0.5f;
        this.f59325h = 0.5f;
        this.f59326i = -1;
        this.f59327j = false;
        this.f59328k = 0.0f;
        this.f59329l = 1.0f;
        this.f59336s = 4.0f;
        this.f59337t = 1.2f;
        this.f59338u = true;
        this.f59339v = 1.0f;
        this.f59340w = 0;
        this.f59341x = 10.0f;
        this.f59342y = 10.0f;
        this.f59343z = 1.0f;
        this.f59314A = Float.NaN;
        this.f59315B = Float.NaN;
        this.f59316C = 0;
        this.f59317D = 0;
        this.f59335r = c18374q;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60076r);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 16) {
                this.f59321d = typedArrayObtainStyledAttributes.getResourceId(index, this.f59321d);
            } else if (index == 17) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f59318a);
                this.f59318a = i11;
                float[] fArr = f59312E[i11];
                this.f59325h = fArr[0];
                this.f59324g = fArr[1];
            } else if (index == 1) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f59319b);
                this.f59319b = i12;
                if (i12 < 6) {
                    float[] fArr2 = f59313F[i12];
                    this.f59328k = fArr2[0];
                    this.f59329l = fArr2[1];
                } else {
                    this.f59329l = Float.NaN;
                    this.f59328k = Float.NaN;
                    this.f59327j = true;
                }
            } else if (index == 6) {
                this.f59336s = typedArrayObtainStyledAttributes.getFloat(index, this.f59336s);
            } else if (index == 5) {
                this.f59337t = typedArrayObtainStyledAttributes.getFloat(index, this.f59337t);
            } else if (index == 7) {
                this.f59338u = typedArrayObtainStyledAttributes.getBoolean(index, this.f59338u);
            } else if (index == 2) {
                this.f59339v = typedArrayObtainStyledAttributes.getFloat(index, this.f59339v);
            } else if (index == 3) {
                this.f59341x = typedArrayObtainStyledAttributes.getFloat(index, this.f59341x);
            } else if (index == 18) {
                this.f59322e = typedArrayObtainStyledAttributes.getResourceId(index, this.f59322e);
            } else if (index == 9) {
                this.f59320c = typedArrayObtainStyledAttributes.getInt(index, this.f59320c);
            } else if (index == 8) {
                this.f59340w = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 4) {
                this.f59323f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 10) {
                this.f59326i = typedArrayObtainStyledAttributes.getResourceId(index, this.f59326i);
            } else if (index == 12) {
                this.f59342y = typedArrayObtainStyledAttributes.getFloat(index, this.f59342y);
            } else if (index == 13) {
                this.f59343z = typedArrayObtainStyledAttributes.getFloat(index, this.f59343z);
            } else if (index == 14) {
                this.f59314A = typedArrayObtainStyledAttributes.getFloat(index, this.f59314A);
            } else if (index == 15) {
                this.f59315B = typedArrayObtainStyledAttributes.getFloat(index, this.f59315B);
            } else if (index == 11) {
                this.f59316C = typedArrayObtainStyledAttributes.getInt(index, this.f59316C);
            } else if (index == 0) {
                this.f59317D = typedArrayObtainStyledAttributes.getInt(index, this.f59317D);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final RectF m24541a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f59323f;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: renamed from: b */
    public final RectF m24542b(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f59322e;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: renamed from: c */
    public final void m24543c(boolean z10) {
        float[][] fArr = f59312E;
        float[][] fArr2 = f59313F;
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
        float[] fArr3 = fArr[this.f59318a];
        this.f59325h = fArr3[0];
        this.f59324g = fArr3[1];
        int i10 = this.f59319b;
        if (i10 >= 6) {
            return;
        }
        float[] fArr4 = fArr2[i10];
        this.f59328k = fArr4[0];
        this.f59329l = fArr4[1];
    }

    public final String toString() {
        if (Float.isNaN(this.f59328k)) {
            return "rotation";
        }
        return this.f59328k + " , " + this.f59329l;
    }
}
