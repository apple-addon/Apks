package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C8837a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p479X1.AbstractC7578e;
import p612e2.AbstractC18229c;
import p612e2.AbstractC18230d;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18363f extends AbstractC18361d {

    /* JADX INFO: renamed from: e */
    public int f59026e = 0;

    /* JADX INFO: renamed from: f */
    public int f59027f = -1;

    /* JADX INFO: renamed from: g */
    public String f59028g = null;

    /* JADX INFO: renamed from: h */
    public float f59029h = Float.NaN;

    /* JADX INFO: renamed from: i */
    public float f59030i = 0.0f;

    /* JADX INFO: renamed from: j */
    public float f59031j = 0.0f;

    /* JADX INFO: renamed from: k */
    public float f59032k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public int f59033l = -1;

    /* JADX INFO: renamed from: m */
    public float f59034m = Float.NaN;

    /* JADX INFO: renamed from: n */
    public float f59035n = Float.NaN;

    /* JADX INFO: renamed from: o */
    public float f59036o = Float.NaN;

    /* JADX INFO: renamed from: p */
    public float f59037p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public float f59038q = Float.NaN;

    /* JADX INFO: renamed from: r */
    public float f59039r = Float.NaN;

    /* JADX INFO: renamed from: s */
    public float f59040s = Float.NaN;

    /* JADX INFO: renamed from: t */
    public float f59041t = Float.NaN;

    /* JADX INFO: renamed from: u */
    public float f59042u = Float.NaN;

    /* JADX INFO: renamed from: v */
    public float f59043v = Float.NaN;

    /* JADX INFO: renamed from: w */
    public float f59044w = Float.NaN;

    /* JADX INFO: renamed from: f2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final SparseIntArray f59045a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f59045a = sparseIntArray;
            sparseIntArray.append(13, 1);
            sparseIntArray.append(11, 2);
            sparseIntArray.append(14, 3);
            sparseIntArray.append(10, 4);
            sparseIntArray.append(19, 5);
            sparseIntArray.append(17, 6);
            sparseIntArray.append(16, 7);
            sparseIntArray.append(20, 8);
            sparseIntArray.append(0, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(5, 11);
            sparseIntArray.append(6, 12);
            sparseIntArray.append(7, 13);
            sparseIntArray.append(15, 14);
            sparseIntArray.append(3, 15);
            sparseIntArray.append(4, 16);
            sparseIntArray.append(1, 17);
            sparseIntArray.append(2, 18);
            sparseIntArray.append(8, 19);
            sparseIntArray.append(12, 20);
            sparseIntArray.append(18, 21);
        }
    }

    public C18363f() {
        this.f59009d = new HashMap<>();
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: a */
    public final void mo24464a(HashMap<String, AbstractC18230d> map) {
        throw null;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: b */
    public final AbstractC18361d clone() {
        C18363f c18363f = new C18363f();
        super.m24466c(this);
        c18363f.f59026e = this.f59026e;
        c18363f.f59027f = this.f59027f;
        c18363f.f59028g = this.f59028g;
        c18363f.f59029h = this.f59029h;
        c18363f.f59030i = this.f59030i;
        c18363f.f59031j = this.f59031j;
        c18363f.f59032k = this.f59032k;
        c18363f.f59033l = this.f59033l;
        c18363f.f59034m = this.f59034m;
        c18363f.f59035n = this.f59035n;
        c18363f.f59036o = this.f59036o;
        c18363f.f59037p = this.f59037p;
        c18363f.f59038q = this.f59038q;
        c18363f.f59039r = this.f59039r;
        c18363f.f59040s = this.f59040s;
        c18363f.f59041t = this.f59041t;
        c18363f.f59042u = this.f59042u;
        c18363f.f59043v = this.f59043v;
        c18363f.f59044w = this.f59044w;
        return c18363f;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: d */
    public final void mo24467d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f59034m)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f59035n)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f59036o)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f59038q)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f59039r)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f59040s)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f59041t)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f59037p)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f59042u)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f59043v)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f59044w)) {
            hashSet.add("translationZ");
        }
        if (this.f59009d.size() > 0) {
            Iterator<String> it = this.f59009d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: e */
    public final void mo24468e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60066h);
        SparseIntArray sparseIntArray = a.f59045a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f59045a;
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
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f59026e = typedArrayObtainStyledAttributes.getInteger(index, this.f59026e);
                    break;
                case 5:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f59028g = typedArrayObtainStyledAttributes.getString(index);
                        this.f59027f = 7;
                    } else {
                        this.f59027f = typedArrayObtainStyledAttributes.getInt(index, this.f59027f);
                    }
                    break;
                case 6:
                    this.f59029h = typedArrayObtainStyledAttributes.getFloat(index, this.f59029h);
                    break;
                case 7:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 5) {
                        this.f59030i = typedArrayObtainStyledAttributes.getDimension(index, this.f59030i);
                    } else {
                        this.f59030i = typedArrayObtainStyledAttributes.getFloat(index, this.f59030i);
                    }
                    break;
                case 8:
                    this.f59033l = typedArrayObtainStyledAttributes.getInt(index, this.f59033l);
                    break;
                case 9:
                    this.f59034m = typedArrayObtainStyledAttributes.getFloat(index, this.f59034m);
                    break;
                case 10:
                    this.f59035n = typedArrayObtainStyledAttributes.getDimension(index, this.f59035n);
                    break;
                case 11:
                    this.f59036o = typedArrayObtainStyledAttributes.getFloat(index, this.f59036o);
                    break;
                case 12:
                    this.f59038q = typedArrayObtainStyledAttributes.getFloat(index, this.f59038q);
                    break;
                case 13:
                    this.f59039r = typedArrayObtainStyledAttributes.getFloat(index, this.f59039r);
                    break;
                case 14:
                    this.f59037p = typedArrayObtainStyledAttributes.getFloat(index, this.f59037p);
                    break;
                case 15:
                    this.f59040s = typedArrayObtainStyledAttributes.getFloat(index, this.f59040s);
                    break;
                case 16:
                    this.f59041t = typedArrayObtainStyledAttributes.getFloat(index, this.f59041t);
                    break;
                case 17:
                    this.f59042u = typedArrayObtainStyledAttributes.getDimension(index, this.f59042u);
                    break;
                case 18:
                    this.f59043v = typedArrayObtainStyledAttributes.getDimension(index, this.f59043v);
                    break;
                case 19:
                    this.f59044w = typedArrayObtainStyledAttributes.getDimension(index, this.f59044w);
                    break;
                case 20:
                    this.f59032k = typedArrayObtainStyledAttributes.getFloat(index, this.f59032k);
                    break;
                case 21:
                    this.f59031j = typedArrayObtainStyledAttributes.getFloat(index, this.f59031j) / 360.0f;
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24470g(HashMap<String, AbstractC18229c> map) {
        float f10;
        AbstractC18229c abstractC18229c;
        AbstractC18229c abstractC18229c2;
        int i10 = 7;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                C8837a c8837a = this.f59009d.get(str.substring(i10));
                if (c8837a != null) {
                    if (c8837a.f30720c == C8837a.b.FLOAT_TYPE && (abstractC18229c2 = map.get(str)) != null) {
                        int i11 = this.f59006a;
                        int i12 = this.f59027f;
                        String str2 = this.f59028g;
                        int i13 = this.f59033l;
                        abstractC18229c2.f25765f.add(new AbstractC7578e.b(this.f59029h, this.f59030i, this.f59031j, c8837a.m11548a(), i11));
                        if (i13 != -1) {
                            abstractC18229c2.f25764e = i13;
                        }
                        abstractC18229c2.f25762c = i12;
                        abstractC18229c2.mo10073b(c8837a);
                        abstractC18229c2.f25763d = str2;
                    }
                }
            } else {
                switch (str) {
                    case "rotationX":
                        f10 = this.f59038q;
                        break;
                    case "rotationY":
                        f10 = this.f59039r;
                        break;
                    case "translationX":
                        f10 = this.f59042u;
                        break;
                    case "translationY":
                        f10 = this.f59043v;
                        break;
                    case "translationZ":
                        f10 = this.f59044w;
                        break;
                    case "progress":
                        f10 = this.f59032k;
                        break;
                    case "scaleX":
                        f10 = this.f59040s;
                        break;
                    case "scaleY":
                        f10 = this.f59041t;
                        break;
                    case "rotation":
                        f10 = this.f59036o;
                        break;
                    case "elevation":
                        f10 = this.f59035n;
                        break;
                    case "transitionPathRotate":
                        f10 = this.f59037p;
                        break;
                    case "alpha":
                        f10 = this.f59034m;
                        break;
                    case "waveOffset":
                        f10 = this.f59030i;
                        break;
                    case "wavePhase":
                        f10 = this.f59031j;
                        break;
                    default:
                        str.startsWith("CUSTOM");
                        f10 = Float.NaN;
                        break;
                }
                float f11 = f10;
                if (!Float.isNaN(f11) && (abstractC18229c = map.get(str)) != null) {
                    int i14 = this.f59006a;
                    int i15 = this.f59027f;
                    String str3 = this.f59028g;
                    int i16 = this.f59033l;
                    abstractC18229c.f25765f.add(new AbstractC7578e.b(this.f59029h, this.f59030i, this.f59031j, f11, i14));
                    if (i16 != -1) {
                        abstractC18229c.f25764e = i16;
                    }
                    abstractC18229c.f25762c = i15;
                    abstractC18229c.f25763d = str3;
                }
            }
            i10 = 7;
        }
    }
}
