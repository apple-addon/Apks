package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import p479X1.C7576c;
import p612e2.AbstractC18230d;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18365h extends AbstractC18366i {

    /* JADX INFO: renamed from: f */
    public String f59048f;

    /* JADX INFO: renamed from: g */
    public int f59049g;

    /* JADX INFO: renamed from: h */
    public int f59050h;

    /* JADX INFO: renamed from: i */
    public float f59051i;

    /* JADX INFO: renamed from: j */
    public float f59052j;

    /* JADX INFO: renamed from: k */
    public float f59053k;

    /* JADX INFO: renamed from: l */
    public float f59054l;

    /* JADX INFO: renamed from: m */
    public float f59055m;

    /* JADX INFO: renamed from: n */
    public float f59056n;

    /* JADX INFO: renamed from: o */
    public int f59057o;

    /* JADX INFO: renamed from: f2.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final SparseIntArray f59058a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f59058a = sparseIntArray;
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

    public C18365h() {
        this.f59059e = -1;
        this.f59048f = null;
        this.f59049g = -1;
        this.f59050h = 0;
        this.f59051i = Float.NaN;
        this.f59052j = Float.NaN;
        this.f59053k = Float.NaN;
        this.f59054l = Float.NaN;
        this.f59055m = Float.NaN;
        this.f59056n = Float.NaN;
        this.f59057o = 0;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: a */
    public final void mo24464a(HashMap<String, AbstractC18230d> map) {
        throw null;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: b */
    public final AbstractC18361d clone() {
        C18365h c18365h = new C18365h();
        super.m24466c(this);
        c18365h.f59048f = this.f59048f;
        c18365h.f59049g = this.f59049g;
        c18365h.f59050h = this.f59050h;
        c18365h.f59051i = this.f59051i;
        c18365h.f59052j = Float.NaN;
        c18365h.f59053k = this.f59053k;
        c18365h.f59054l = this.f59054l;
        c18365h.f59055m = this.f59055m;
        c18365h.f59056n = this.f59056n;
        return c18365h;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: e */
    public final void mo24468e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60067i);
        SparseIntArray sparseIntArray = a.f59058a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f59058a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (C18374q.f59154i1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f59007b);
                        this.f59007b = resourceId;
                        if (resourceId == -1) {
                            this.f59008c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f59008c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f59007b = typedArrayObtainStyledAttributes.getResourceId(index, this.f59007b);
                    }
                    break;
                case 2:
                    this.f59006a = typedArrayObtainStyledAttributes.getInt(index, this.f59006a);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f59048f = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f59048f = C7576c.f25754c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f59059e = typedArrayObtainStyledAttributes.getInteger(index, this.f59059e);
                    break;
                case 5:
                    this.f59050h = typedArrayObtainStyledAttributes.getInt(index, this.f59050h);
                    break;
                case 6:
                    this.f59053k = typedArrayObtainStyledAttributes.getFloat(index, this.f59053k);
                    break;
                case 7:
                    this.f59054l = typedArrayObtainStyledAttributes.getFloat(index, this.f59054l);
                    break;
                case 8:
                    float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f59052j);
                    this.f59051i = f10;
                    this.f59052j = f10;
                    break;
                case 9:
                    this.f59057o = typedArrayObtainStyledAttributes.getInt(index, this.f59057o);
                    break;
                case 10:
                    this.f59049g = typedArrayObtainStyledAttributes.getInt(index, this.f59049g);
                    break;
                case 11:
                    this.f59051i = typedArrayObtainStyledAttributes.getFloat(index, this.f59051i);
                    break;
                case 12:
                    this.f59052j = typedArrayObtainStyledAttributes.getFloat(index, this.f59052j);
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }
}
