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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57489e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f57490f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57491g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57492h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f57493i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57494j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57495k = Float.NaN;
    public float l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57496m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57497n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f57498o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f57499p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f57500q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f57501r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f57502s = Float.NaN;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f57503a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f57503a = sparseIntArray;
            sparseIntArray.append(0, 1);
            sparseIntArray.append(11, 2);
            sparseIntArray.append(7, 4);
            sparseIntArray.append(8, 5);
            sparseIntArray.append(9, 6);
            sparseIntArray.append(1, 19);
            sparseIntArray.append(2, 20);
            sparseIntArray.append(5, 7);
            sparseIntArray.append(18, 8);
            sparseIntArray.append(17, 9);
            sparseIntArray.append(15, 10);
            sparseIntArray.append(13, 12);
            sparseIntArray.append(12, 13);
            sparseIntArray.append(6, 14);
            sparseIntArray.append(3, 15);
            sparseIntArray.append(4, 16);
            sparseIntArray.append(10, 17);
            sparseIntArray.append(14, 18);
        }
    }

    public e() {
        this.f57488d = new HashMap<>();
    }

    @Override // p113f2.d
    public final void a(HashMap<String, d> map) {
        for (String str : map.keySet()) {
            d dVar = map.get(str);
            if (dVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f57493i)) {
                                break;
                            } else {
                                dVar.b(this.f57493i, this.f57485a);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f57494j)) {
                                break;
                            } else {
                                dVar.b(this.f57494j, this.f57485a);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f57499p)) {
                                break;
                            } else {
                                dVar.b(this.f57499p, this.f57485a);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f57500q)) {
                                break;
                            } else {
                                dVar.b(this.f57500q, this.f57485a);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f57501r)) {
                                break;
                            } else {
                                dVar.b(this.f57501r, this.f57485a);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f57502s)) {
                                break;
                            } else {
                                dVar.b(this.f57502s, this.f57485a);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f57497n)) {
                                break;
                            } else {
                                dVar.b(this.f57497n, this.f57485a);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f57498o)) {
                                break;
                            } else {
                                dVar.b(this.f57498o, this.f57485a);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f57493i)) {
                                break;
                            } else {
                                dVar.b(this.f57495k, this.f57485a);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f57494j)) {
                                break;
                            } else {
                                dVar.b(this.l, this.f57485a);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f57492h)) {
                                break;
                            } else {
                                dVar.b(this.f57492h, this.f57485a);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f57491g)) {
                                break;
                            } else {
                                dVar.b(this.f57491g, this.f57485a);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f57496m)) {
                                break;
                            } else {
                                dVar.b(this.f57496m, this.f57485a);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f57490f)) {
                                break;
                            } else {
                                dVar.b(this.f57490f, this.f57485a);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f57488d.get(str.substring(7));
                    if (aVar != null) {
                        ((d.b) dVar).f57087f.append(this.f57485a, aVar);
                    }
                }
            }
        }
    }

    @Override // p113f2.d
    /* JADX INFO: renamed from: b */
    public final d clone() {
        e eVar = new e();
        super.c(this);
        eVar.f57489e = this.f57489e;
        eVar.f57490f = this.f57490f;
        eVar.f57491g = this.f57491g;
        eVar.f57492h = this.f57492h;
        eVar.f57493i = this.f57493i;
        eVar.f57494j = this.f57494j;
        eVar.f57495k = this.f57495k;
        eVar.l = this.l;
        eVar.f57496m = this.f57496m;
        eVar.f57497n = this.f57497n;
        eVar.f57498o = this.f57498o;
        eVar.f57499p = this.f57499p;
        eVar.f57500q = this.f57500q;
        eVar.f57501r = this.f57501r;
        eVar.f57502s = this.f57502s;
        return eVar;
    }

    @Override // p113f2.d
    public final void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f57490f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f57491g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f57492h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f57493i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f57494j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f57495k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f57499p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f57500q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f57501r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f57496m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f57497n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f57498o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f57502s)) {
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58512g);
        SparseIntArray sparseIntArray = a.f57503a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f57503a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f57490f = typedArrayObtainStyledAttributes.getFloat(index, this.f57490f);
                    break;
                case 2:
                    this.f57491g = typedArrayObtainStyledAttributes.getDimension(index, this.f57491g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f57492h = typedArrayObtainStyledAttributes.getFloat(index, this.f57492h);
                    break;
                case 5:
                    this.f57493i = typedArrayObtainStyledAttributes.getFloat(index, this.f57493i);
                    break;
                case 6:
                    this.f57494j = typedArrayObtainStyledAttributes.getFloat(index, this.f57494j);
                    break;
                case 7:
                    this.f57497n = typedArrayObtainStyledAttributes.getFloat(index, this.f57497n);
                    break;
                case 8:
                    this.f57496m = typedArrayObtainStyledAttributes.getFloat(index, this.f57496m);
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
                    this.f57489e = typedArrayObtainStyledAttributes.getInteger(index, this.f57489e);
                    break;
                case 14:
                    this.f57498o = typedArrayObtainStyledAttributes.getFloat(index, this.f57498o);
                    break;
                case 15:
                    this.f57499p = typedArrayObtainStyledAttributes.getDimension(index, this.f57499p);
                    break;
                case 16:
                    this.f57500q = typedArrayObtainStyledAttributes.getDimension(index, this.f57500q);
                    break;
                case 17:
                    this.f57501r = typedArrayObtainStyledAttributes.getDimension(index, this.f57501r);
                    break;
                case 18:
                    this.f57502s = typedArrayObtainStyledAttributes.getFloat(index, this.f57502s);
                    break;
                case 19:
                    this.f57495k = typedArrayObtainStyledAttributes.getDimension(index, this.f57495k);
                    break;
                case 20:
                    this.l = typedArrayObtainStyledAttributes.getDimension(index, this.l);
                    break;
            }
        }
    }

    @Override // p113f2.d
    public final void f(HashMap<String, Integer> map) {
        if (this.f57489e == -1) {
            return;
        }
        if (!Float.isNaN(this.f57490f)) {
            map.put("alpha", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57491g)) {
            map.put("elevation", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57492h)) {
            map.put("rotation", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57493i)) {
            map.put("rotationX", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57494j)) {
            map.put("rotationY", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57495k)) {
            map.put("transformPivotX", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.l)) {
            map.put("transformPivotY", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57499p)) {
            map.put("translationX", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57500q)) {
            map.put("translationY", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57501r)) {
            map.put("translationZ", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57496m)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57497n)) {
            map.put("scaleX", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57498o)) {
            map.put("scaleY", Integer.valueOf(this.f57489e));
        }
        if (!Float.isNaN(this.f57502s)) {
            map.put("progress", Integer.valueOf(this.f57489e));
        }
        if (this.f57488d.size() > 0) {
            Iterator<String> it = this.f57488d.keySet().iterator();
            while (it.hasNext()) {
                map.put(b.e("CUSTOM,", it.next()), Integer.valueOf(this.f57489e));
            }
        }
    }
}
