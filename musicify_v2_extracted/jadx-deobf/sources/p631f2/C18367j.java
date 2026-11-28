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
import p612e2.AbstractC18231e;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18367j extends AbstractC18361d {

    /* JADX INFO: renamed from: e */
    public int f59060e = -1;

    /* JADX INFO: renamed from: f */
    public float f59061f = Float.NaN;

    /* JADX INFO: renamed from: g */
    public float f59062g = Float.NaN;

    /* JADX INFO: renamed from: h */
    public float f59063h = Float.NaN;

    /* JADX INFO: renamed from: i */
    public float f59064i = Float.NaN;

    /* JADX INFO: renamed from: j */
    public float f59065j = Float.NaN;

    /* JADX INFO: renamed from: k */
    public float f59066k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public float f59067l = Float.NaN;

    /* JADX INFO: renamed from: m */
    public float f59068m = Float.NaN;

    /* JADX INFO: renamed from: n */
    public float f59069n = Float.NaN;

    /* JADX INFO: renamed from: o */
    public float f59070o = Float.NaN;

    /* JADX INFO: renamed from: p */
    public float f59071p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public float f59072q = Float.NaN;

    /* JADX INFO: renamed from: r */
    public int f59073r = 0;

    /* JADX INFO: renamed from: s */
    public float f59074s = Float.NaN;

    /* JADX INFO: renamed from: t */
    public float f59075t = 0.0f;

    /* JADX INFO: renamed from: f2.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final SparseIntArray f59076a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f59076a = sparseIntArray;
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

    public C18367j() {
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
        C18367j c18367j = new C18367j();
        super.m24466c(this);
        c18367j.f59060e = this.f59060e;
        c18367j.f59073r = this.f59073r;
        c18367j.f59074s = this.f59074s;
        c18367j.f59075t = this.f59075t;
        c18367j.f59072q = this.f59072q;
        c18367j.f59061f = this.f59061f;
        c18367j.f59062g = this.f59062g;
        c18367j.f59063h = this.f59063h;
        c18367j.f59066k = this.f59066k;
        c18367j.f59064i = this.f59064i;
        c18367j.f59065j = this.f59065j;
        c18367j.f59067l = this.f59067l;
        c18367j.f59068m = this.f59068m;
        c18367j.f59069n = this.f59069n;
        c18367j.f59070o = this.f59070o;
        c18367j.f59071p = this.f59071p;
        return c18367j;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: d */
    public final void mo24467d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f59061f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f59062g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f59063h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f59064i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f59065j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f59069n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f59070o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f59071p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f59066k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f59067l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f59068m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f59072q)) {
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60068j);
        SparseIntArray sparseIntArray = a.f59076a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f59076a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f59061f = typedArrayObtainStyledAttributes.getFloat(index, this.f59061f);
                    break;
                case 2:
                    this.f59062g = typedArrayObtainStyledAttributes.getDimension(index, this.f59062g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f59063h = typedArrayObtainStyledAttributes.getFloat(index, this.f59063h);
                    break;
                case 5:
                    this.f59064i = typedArrayObtainStyledAttributes.getFloat(index, this.f59064i);
                    break;
                case 6:
                    this.f59065j = typedArrayObtainStyledAttributes.getFloat(index, this.f59065j);
                    break;
                case 7:
                    this.f59067l = typedArrayObtainStyledAttributes.getFloat(index, this.f59067l);
                    break;
                case 8:
                    this.f59066k = typedArrayObtainStyledAttributes.getFloat(index, this.f59066k);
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
                    this.f59060e = typedArrayObtainStyledAttributes.getInteger(index, this.f59060e);
                    break;
                case 14:
                    this.f59068m = typedArrayObtainStyledAttributes.getFloat(index, this.f59068m);
                    break;
                case 15:
                    this.f59069n = typedArrayObtainStyledAttributes.getDimension(index, this.f59069n);
                    break;
                case 16:
                    this.f59070o = typedArrayObtainStyledAttributes.getDimension(index, this.f59070o);
                    break;
                case 17:
                    this.f59071p = typedArrayObtainStyledAttributes.getDimension(index, this.f59071p);
                    break;
                case 18:
                    this.f59072q = typedArrayObtainStyledAttributes.getFloat(index, this.f59072q);
                    break;
                case 19:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                        this.f59073r = 7;
                    } else {
                        this.f59073r = typedArrayObtainStyledAttributes.getInt(index, this.f59073r);
                    }
                    break;
                case 20:
                    this.f59074s = typedArrayObtainStyledAttributes.getFloat(index, this.f59074s);
                    break;
                case 21:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 5) {
                        this.f59075t = typedArrayObtainStyledAttributes.getDimension(index, this.f59075t);
                    } else {
                        this.f59075t = typedArrayObtainStyledAttributes.getFloat(index, this.f59075t);
                    }
                    break;
            }
        }
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: f */
    public final void mo24469f(HashMap<String, Integer> map) {
        if (this.f59060e == -1) {
            return;
        }
        if (!Float.isNaN(this.f59061f)) {
            map.put("alpha", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59062g)) {
            map.put("elevation", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59063h)) {
            map.put("rotation", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59064i)) {
            map.put("rotationX", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59065j)) {
            map.put("rotationY", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59069n)) {
            map.put("translationX", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59070o)) {
            map.put("translationY", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59071p)) {
            map.put("translationZ", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59066k)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59067l)) {
            map.put("scaleX", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59067l)) {
            map.put("scaleY", Integer.valueOf(this.f59060e));
        }
        if (!Float.isNaN(this.f59072q)) {
            map.put("progress", Integer.valueOf(this.f59060e));
        }
        if (this.f59009d.size() > 0) {
            Iterator<String> it = this.f59009d.keySet().iterator();
            while (it.hasNext()) {
                map.put(C0001b.m5e("CUSTOM,", it.next()), Integer.valueOf(this.f59060e));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24473g(HashMap<String, AbstractC18231e> map) {
        for (String str : map.keySet()) {
            AbstractC18231e abstractC18231e = map.get(str);
            if (abstractC18231e != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f59064i)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59064i, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f59065j)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59065j, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f59069n)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59069n, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f59070o)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59070o, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f59071p)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59071p, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f59072q)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59072q, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f59067l)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59067l, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f59068m)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59068m, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f59063h)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59063h, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f59062g)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59062g, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f59066k)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59066k, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f59061f)) {
                                break;
                            } else {
                                abstractC18231e.mo10088b(this.f59061f, this.f59074s, this.f59075t, this.f59006a, this.f59073r);
                                break;
                            }
                            break;
                    }
                } else {
                    C8837a c8837a = this.f59009d.get(str.substring(7));
                    if (c8837a != null) {
                        AbstractC18231e.b bVar = (AbstractC18231e.b) abstractC18231e;
                        int i10 = this.f59006a;
                        float f10 = this.f59074s;
                        int i11 = this.f59073r;
                        float f11 = this.f59075t;
                        bVar.f58604j.append(i10, c8837a);
                        bVar.f58605k.append(i10, new float[]{f10, f11});
                        bVar.f25823b = Math.max(bVar.f25823b, i11);
                    }
                }
            }
        }
    }
}
