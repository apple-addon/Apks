package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C8837a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p000A.C0001b;
import p612e2.AbstractC18230d;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18362e extends AbstractC18361d {

    /* JADX INFO: renamed from: e */
    public int f59010e = -1;

    /* JADX INFO: renamed from: f */
    public float f59011f = Float.NaN;

    /* JADX INFO: renamed from: g */
    public float f59012g = Float.NaN;

    /* JADX INFO: renamed from: h */
    public float f59013h = Float.NaN;

    /* JADX INFO: renamed from: i */
    public float f59014i = Float.NaN;

    /* JADX INFO: renamed from: j */
    public float f59015j = Float.NaN;

    /* JADX INFO: renamed from: k */
    public float f59016k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public float f59017l = Float.NaN;

    /* JADX INFO: renamed from: m */
    public float f59018m = Float.NaN;

    /* JADX INFO: renamed from: n */
    public float f59019n = Float.NaN;

    /* JADX INFO: renamed from: o */
    public float f59020o = Float.NaN;

    /* JADX INFO: renamed from: p */
    public float f59021p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public float f59022q = Float.NaN;

    /* JADX INFO: renamed from: r */
    public float f59023r = Float.NaN;

    /* JADX INFO: renamed from: s */
    public float f59024s = Float.NaN;

    /* JADX INFO: renamed from: f2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final SparseIntArray f59025a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f59025a = sparseIntArray;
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

    public C18362e() {
        this.f59009d = new HashMap<>();
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: a */
    public final void mo24464a(HashMap<String, AbstractC18230d> map) {
        for (String str : map.keySet()) {
            AbstractC18230d abstractC18230d = map.get(str);
            if (abstractC18230d != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f59014i)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59014i, this.f59006a);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f59015j)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59015j, this.f59006a);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f59021p)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59021p, this.f59006a);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f59022q)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59022q, this.f59006a);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f59023r)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59023r, this.f59006a);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f59024s)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59024s, this.f59006a);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f59019n)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59019n, this.f59006a);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f59020o)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59020o, this.f59006a);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f59014i)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59016k, this.f59006a);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f59015j)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59017l, this.f59006a);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f59013h)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59013h, this.f59006a);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f59012g)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59012g, this.f59006a);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f59018m)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59018m, this.f59006a);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f59011f)) {
                                break;
                            } else {
                                abstractC18230d.mo10081b(this.f59011f, this.f59006a);
                                break;
                            }
                            break;
                    }
                } else {
                    C8837a c8837a = this.f59009d.get(str.substring(7));
                    if (c8837a != null) {
                        ((AbstractC18230d.b) abstractC18230d).f58600f.append(this.f59006a, c8837a);
                    }
                }
            }
        }
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: b */
    public final AbstractC18361d clone() {
        C18362e c18362e = new C18362e();
        super.m24466c(this);
        c18362e.f59010e = this.f59010e;
        c18362e.f59011f = this.f59011f;
        c18362e.f59012g = this.f59012g;
        c18362e.f59013h = this.f59013h;
        c18362e.f59014i = this.f59014i;
        c18362e.f59015j = this.f59015j;
        c18362e.f59016k = this.f59016k;
        c18362e.f59017l = this.f59017l;
        c18362e.f59018m = this.f59018m;
        c18362e.f59019n = this.f59019n;
        c18362e.f59020o = this.f59020o;
        c18362e.f59021p = this.f59021p;
        c18362e.f59022q = this.f59022q;
        c18362e.f59023r = this.f59023r;
        c18362e.f59024s = this.f59024s;
        return c18362e;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: d */
    public final void mo24467d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f59011f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f59012g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f59013h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f59014i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f59015j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f59016k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f59017l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f59021p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f59022q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f59023r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f59018m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f59019n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f59020o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f59024s)) {
            hashSet.add("progress");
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60065g);
        SparseIntArray sparseIntArray = a.f59025a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f59025a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f59011f = typedArrayObtainStyledAttributes.getFloat(index, this.f59011f);
                    break;
                case 2:
                    this.f59012g = typedArrayObtainStyledAttributes.getDimension(index, this.f59012g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f59013h = typedArrayObtainStyledAttributes.getFloat(index, this.f59013h);
                    break;
                case 5:
                    this.f59014i = typedArrayObtainStyledAttributes.getFloat(index, this.f59014i);
                    break;
                case 6:
                    this.f59015j = typedArrayObtainStyledAttributes.getFloat(index, this.f59015j);
                    break;
                case 7:
                    this.f59019n = typedArrayObtainStyledAttributes.getFloat(index, this.f59019n);
                    break;
                case 8:
                    this.f59018m = typedArrayObtainStyledAttributes.getFloat(index, this.f59018m);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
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
                case 12:
                    this.f59006a = typedArrayObtainStyledAttributes.getInt(index, this.f59006a);
                    break;
                case 13:
                    this.f59010e = typedArrayObtainStyledAttributes.getInteger(index, this.f59010e);
                    break;
                case 14:
                    this.f59020o = typedArrayObtainStyledAttributes.getFloat(index, this.f59020o);
                    break;
                case 15:
                    this.f59021p = typedArrayObtainStyledAttributes.getDimension(index, this.f59021p);
                    break;
                case 16:
                    this.f59022q = typedArrayObtainStyledAttributes.getDimension(index, this.f59022q);
                    break;
                case 17:
                    this.f59023r = typedArrayObtainStyledAttributes.getDimension(index, this.f59023r);
                    break;
                case 18:
                    this.f59024s = typedArrayObtainStyledAttributes.getFloat(index, this.f59024s);
                    break;
                case 19:
                    this.f59016k = typedArrayObtainStyledAttributes.getDimension(index, this.f59016k);
                    break;
                case 20:
                    this.f59017l = typedArrayObtainStyledAttributes.getDimension(index, this.f59017l);
                    break;
            }
        }
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: f */
    public final void mo24469f(HashMap<String, Integer> map) {
        if (this.f59010e == -1) {
            return;
        }
        if (!Float.isNaN(this.f59011f)) {
            map.put("alpha", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59012g)) {
            map.put("elevation", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59013h)) {
            map.put("rotation", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59014i)) {
            map.put("rotationX", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59015j)) {
            map.put("rotationY", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59016k)) {
            map.put("transformPivotX", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59017l)) {
            map.put("transformPivotY", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59021p)) {
            map.put("translationX", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59022q)) {
            map.put("translationY", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59023r)) {
            map.put("translationZ", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59018m)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59019n)) {
            map.put("scaleX", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59020o)) {
            map.put("scaleY", Integer.valueOf(this.f59010e));
        }
        if (!Float.isNaN(this.f59024s)) {
            map.put("progress", Integer.valueOf(this.f59010e));
        }
        if (this.f59009d.size() > 0) {
            Iterator<String> it = this.f59009d.keySet().iterator();
            while (it.hasNext()) {
                map.put(C0001b.m5e("CUSTOM,", it.next()), Integer.valueOf(this.f59010e));
            }
        }
    }
}
