package p113f2;

import X1.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p092e2.c;
import p092e2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57504e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57505f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f57506g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57507h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f57508i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57509j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57510k = Float.NaN;
    public int l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57511m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57512n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f57513o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f57514p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f57515q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f57516r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f57517s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f57518t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f57519u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f57520v = Float.NaN;
    public float w = Float.NaN;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f57521a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f57521a = sparseIntArray;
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

    public f() {
        this.f57488d = new HashMap<>();
    }

    @Override // p113f2.d
    public final void a(HashMap<String, d> map) {
        throw null;
    }

    @Override // p113f2.d
    /* JADX INFO: renamed from: b */
    public final d clone() {
        f fVar = new f();
        super.c(this);
        fVar.f57504e = this.f57504e;
        fVar.f57505f = this.f57505f;
        fVar.f57506g = this.f57506g;
        fVar.f57507h = this.f57507h;
        fVar.f57508i = this.f57508i;
        fVar.f57509j = this.f57509j;
        fVar.f57510k = this.f57510k;
        fVar.l = this.l;
        fVar.f57511m = this.f57511m;
        fVar.f57512n = this.f57512n;
        fVar.f57513o = this.f57513o;
        fVar.f57514p = this.f57514p;
        fVar.f57515q = this.f57515q;
        fVar.f57516r = this.f57516r;
        fVar.f57517s = this.f57517s;
        fVar.f57518t = this.f57518t;
        fVar.f57519u = this.f57519u;
        fVar.f57520v = this.f57520v;
        fVar.w = this.w;
        return fVar;
    }

    @Override // p113f2.d
    public final void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f57511m)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f57512n)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f57513o)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f57515q)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f57516r)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f57517s)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f57518t)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f57514p)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f57519u)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f57520v)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.w)) {
            hashSet.add("translationZ");
        }
        if (this.f57488d.size() > 0) {
            Iterator<String> it = this.f57488d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // p113f2.d
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58513h);
        SparseIntArray sparseIntArray = a.f57521a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f57521a;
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
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f57504e = typedArrayObtainStyledAttributes.getInteger(index, this.f57504e);
                    break;
                case 5:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f57506g = typedArrayObtainStyledAttributes.getString(index);
                        this.f57505f = 7;
                    } else {
                        this.f57505f = typedArrayObtainStyledAttributes.getInt(index, this.f57505f);
                    }
                    break;
                case 6:
                    this.f57507h = typedArrayObtainStyledAttributes.getFloat(index, this.f57507h);
                    break;
                case 7:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 5) {
                        this.f57508i = typedArrayObtainStyledAttributes.getDimension(index, this.f57508i);
                    } else {
                        this.f57508i = typedArrayObtainStyledAttributes.getFloat(index, this.f57508i);
                    }
                    break;
                case 8:
                    this.l = typedArrayObtainStyledAttributes.getInt(index, this.l);
                    break;
                case 9:
                    this.f57511m = typedArrayObtainStyledAttributes.getFloat(index, this.f57511m);
                    break;
                case 10:
                    this.f57512n = typedArrayObtainStyledAttributes.getDimension(index, this.f57512n);
                    break;
                case 11:
                    this.f57513o = typedArrayObtainStyledAttributes.getFloat(index, this.f57513o);
                    break;
                case 12:
                    this.f57515q = typedArrayObtainStyledAttributes.getFloat(index, this.f57515q);
                    break;
                case 13:
                    this.f57516r = typedArrayObtainStyledAttributes.getFloat(index, this.f57516r);
                    break;
                case 14:
                    this.f57514p = typedArrayObtainStyledAttributes.getFloat(index, this.f57514p);
                    break;
                case 15:
                    this.f57517s = typedArrayObtainStyledAttributes.getFloat(index, this.f57517s);
                    break;
                case 16:
                    this.f57518t = typedArrayObtainStyledAttributes.getFloat(index, this.f57518t);
                    break;
                case 17:
                    this.f57519u = typedArrayObtainStyledAttributes.getDimension(index, this.f57519u);
                    break;
                case 18:
                    this.f57520v = typedArrayObtainStyledAttributes.getDimension(index, this.f57520v);
                    break;
                case 19:
                    this.w = typedArrayObtainStyledAttributes.getDimension(index, this.w);
                    break;
                case 20:
                    this.f57510k = typedArrayObtainStyledAttributes.getFloat(index, this.f57510k);
                    break;
                case 21:
                    this.f57509j = typedArrayObtainStyledAttributes.getFloat(index, this.f57509j) / 360.0f;
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }

    public final void g(HashMap<String, c> map) {
        float f10;
        c cVar;
        c cVar2;
        int i10 = 7;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = this.f57488d.get(str.substring(i10));
                if (aVar != null) {
                    if (aVar.f30275c == androidx.constraintlayout.widget.a.b.FLOAT_TYPE && (cVar2 = map.get(str)) != null) {
                        int i11 = this.f57485a;
                        int i12 = this.f57505f;
                        String str2 = this.f57506g;
                        int i13 = this.l;
                        cVar2.f25421f.add(new e.b(this.f57507h, this.f57508i, this.f57509j, aVar.a(), i11));
                        if (i13 != -1) {
                            cVar2.f25420e = i13;
                        }
                        cVar2.f25418c = i12;
                        cVar2.b(aVar);
                        cVar2.f25419d = str2;
                    }
                }
            } else {
                switch (str) {
                    case "rotationX":
                        f10 = this.f57515q;
                        break;
                    case "rotationY":
                        f10 = this.f57516r;
                        break;
                    case "translationX":
                        f10 = this.f57519u;
                        break;
                    case "translationY":
                        f10 = this.f57520v;
                        break;
                    case "translationZ":
                        f10 = this.w;
                        break;
                    case "progress":
                        f10 = this.f57510k;
                        break;
                    case "scaleX":
                        f10 = this.f57517s;
                        break;
                    case "scaleY":
                        f10 = this.f57518t;
                        break;
                    case "rotation":
                        f10 = this.f57513o;
                        break;
                    case "elevation":
                        f10 = this.f57512n;
                        break;
                    case "transitionPathRotate":
                        f10 = this.f57514p;
                        break;
                    case "alpha":
                        f10 = this.f57511m;
                        break;
                    case "waveOffset":
                        f10 = this.f57508i;
                        break;
                    case "wavePhase":
                        f10 = this.f57509j;
                        break;
                    default:
                        str.startsWith("CUSTOM");
                        f10 = Float.NaN;
                        break;
                }
                float f11 = f10;
                if (!Float.isNaN(f11) && (cVar = map.get(str)) != null) {
                    int i14 = this.f57485a;
                    int i15 = this.f57505f;
                    String str3 = this.f57506g;
                    int i16 = this.l;
                    cVar.f25421f.add(new e.b(this.f57507h, this.f57508i, this.f57509j, f11, i14));
                    if (i16 != -1) {
                        cVar.f25420e = i16;
                    }
                    cVar.f25418c = i15;
                    cVar.f25419d = str3;
                }
            }
            i10 = 7;
        }
    }
}
