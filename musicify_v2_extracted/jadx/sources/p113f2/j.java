package p113f2;

import A.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p092e2.d;
import p092e2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57535e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f57536f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57537g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57538h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f57539i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57540j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57541k = Float.NaN;
    public float l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57542m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57543n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f57544o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f57545p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f57546q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f57547r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f57548s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f57549t = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f57550a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f57550a = sparseIntArray;
            sparseIntArray.append(0, 1);
            sparseIntArray.append(9, 2);
            sparseIntArray.append(5, 4);
            sparseIntArray.append(6, 5);
            sparseIntArray.append(7, 6);
            sparseIntArray.append(3, 7);
            sparseIntArray.append(15, 8);
            sparseIntArray.append(14, 9);
            sparseIntArray.append(13, 10);
            sparseIntArray.append(11, 12);
            sparseIntArray.append(10, 13);
            sparseIntArray.append(4, 14);
            sparseIntArray.append(1, 15);
            sparseIntArray.append(2, 16);
            sparseIntArray.append(8, 17);
            sparseIntArray.append(12, 18);
            sparseIntArray.append(18, 20);
            sparseIntArray.append(17, 21);
            sparseIntArray.append(20, 19);
        }
    }

    public j() {
        this.f57488d = new HashMap<>();
    }

    @Override // p113f2.d
    public final void a(HashMap<String, d> map) {
        throw null;
    }

    @Override // p113f2.d
    /* JADX INFO: renamed from: b */
    public final d clone() {
        j jVar = new j();
        super.c(this);
        jVar.f57535e = this.f57535e;
        jVar.f57547r = this.f57547r;
        jVar.f57548s = this.f57548s;
        jVar.f57549t = this.f57549t;
        jVar.f57546q = this.f57546q;
        jVar.f57536f = this.f57536f;
        jVar.f57537g = this.f57537g;
        jVar.f57538h = this.f57538h;
        jVar.f57541k = this.f57541k;
        jVar.f57539i = this.f57539i;
        jVar.f57540j = this.f57540j;
        jVar.l = this.l;
        jVar.f57542m = this.f57542m;
        jVar.f57543n = this.f57543n;
        jVar.f57544o = this.f57544o;
        jVar.f57545p = this.f57545p;
        return jVar;
    }

    @Override // p113f2.d
    public final void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f57536f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f57537g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f57538h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f57539i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f57540j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f57543n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f57544o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f57545p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f57541k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f57542m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f57546q)) {
            hashSet.add("progress");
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58515j);
        SparseIntArray sparseIntArray = a.f57550a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f57550a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f57536f = typedArrayObtainStyledAttributes.getFloat(index, this.f57536f);
                    break;
                case 2:
                    this.f57537g = typedArrayObtainStyledAttributes.getDimension(index, this.f57537g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f57538h = typedArrayObtainStyledAttributes.getFloat(index, this.f57538h);
                    break;
                case 5:
                    this.f57539i = typedArrayObtainStyledAttributes.getFloat(index, this.f57539i);
                    break;
                case 6:
                    this.f57540j = typedArrayObtainStyledAttributes.getFloat(index, this.f57540j);
                    break;
                case 7:
                    this.l = typedArrayObtainStyledAttributes.getFloat(index, this.l);
                    break;
                case 8:
                    this.f57541k = typedArrayObtainStyledAttributes.getFloat(index, this.f57541k);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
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
                case 12:
                    this.f57485a = typedArrayObtainStyledAttributes.getInt(index, this.f57485a);
                    break;
                case 13:
                    this.f57535e = typedArrayObtainStyledAttributes.getInteger(index, this.f57535e);
                    break;
                case 14:
                    this.f57542m = typedArrayObtainStyledAttributes.getFloat(index, this.f57542m);
                    break;
                case 15:
                    this.f57543n = typedArrayObtainStyledAttributes.getDimension(index, this.f57543n);
                    break;
                case 16:
                    this.f57544o = typedArrayObtainStyledAttributes.getDimension(index, this.f57544o);
                    break;
                case 17:
                    this.f57545p = typedArrayObtainStyledAttributes.getDimension(index, this.f57545p);
                    break;
                case 18:
                    this.f57546q = typedArrayObtainStyledAttributes.getFloat(index, this.f57546q);
                    break;
                case 19:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                        this.f57547r = 7;
                    } else {
                        this.f57547r = typedArrayObtainStyledAttributes.getInt(index, this.f57547r);
                    }
                    break;
                case 20:
                    this.f57548s = typedArrayObtainStyledAttributes.getFloat(index, this.f57548s);
                    break;
                case 21:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 5) {
                        this.f57549t = typedArrayObtainStyledAttributes.getDimension(index, this.f57549t);
                    } else {
                        this.f57549t = typedArrayObtainStyledAttributes.getFloat(index, this.f57549t);
                    }
                    break;
            }
        }
    }

    @Override // p113f2.d
    public final void f(HashMap<String, Integer> map) {
        if (this.f57535e == -1) {
            return;
        }
        if (!Float.isNaN(this.f57536f)) {
            map.put("alpha", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57537g)) {
            map.put("elevation", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57538h)) {
            map.put("rotation", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57539i)) {
            map.put("rotationX", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57540j)) {
            map.put("rotationY", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57543n)) {
            map.put("translationX", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57544o)) {
            map.put("translationY", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57545p)) {
            map.put("translationZ", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57541k)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.l)) {
            map.put("scaleX", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.l)) {
            map.put("scaleY", Integer.valueOf(this.f57535e));
        }
        if (!Float.isNaN(this.f57546q)) {
            map.put("progress", Integer.valueOf(this.f57535e));
        }
        if (this.f57488d.size() > 0) {
            Iterator<String> it = this.f57488d.keySet().iterator();
            while (it.hasNext()) {
                map.put(b.e("CUSTOM,", it.next()), Integer.valueOf(this.f57535e));
            }
        }
    }

    public final void g(HashMap<String, e> map) {
        for (String str : map.keySet()) {
            e eVar = map.get(str);
            if (eVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f57539i)) {
                                break;
                            } else {
                                eVar.b(this.f57539i, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f57540j)) {
                                break;
                            } else {
                                eVar.b(this.f57540j, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f57543n)) {
                                break;
                            } else {
                                eVar.b(this.f57543n, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f57544o)) {
                                break;
                            } else {
                                eVar.b(this.f57544o, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f57545p)) {
                                break;
                            } else {
                                eVar.b(this.f57545p, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f57546q)) {
                                break;
                            } else {
                                eVar.b(this.f57546q, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.l)) {
                                break;
                            } else {
                                eVar.b(this.l, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f57542m)) {
                                break;
                            } else {
                                eVar.b(this.f57542m, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f57538h)) {
                                break;
                            } else {
                                eVar.b(this.f57538h, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f57537g)) {
                                break;
                            } else {
                                eVar.b(this.f57537g, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f57541k)) {
                                break;
                            } else {
                                eVar.b(this.f57541k, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f57536f)) {
                                break;
                            } else {
                                eVar.b(this.f57536f, this.f57548s, this.f57549t, this.f57485a, this.f57547r);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f57488d.get(str.substring(7));
                    if (aVar != null) {
                        e.b bVar = (e.b) eVar;
                        int i10 = this.f57485a;
                        float f10 = this.f57548s;
                        int i11 = this.f57547r;
                        float f11 = this.f57549t;
                        bVar.f57091j.append(i10, aVar);
                        bVar.f57092k.append(i10, new float[]{f10, f11});
                        bVar.f25478b = Math.max(bVar.f25478b, i11);
                    }
                }
            }
        }
    }
}
