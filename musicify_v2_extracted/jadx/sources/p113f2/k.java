package p113f2;

import A.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p092e2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f57562q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f57551e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57552f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f57553g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f57554h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f57555i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57556j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f57557k = null;
    public float l = 0.1f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f57558m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57559n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f57560o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f57561p = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f57563r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f57564s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f57565t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f57566u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RectF f57567v = new RectF();
    public RectF w = new RectF();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public HashMap<String, Method> f57568x = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f57569a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f57569a = sparseIntArray;
            sparseIntArray.append(0, 8);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 1);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(7, 6);
            sparseIntArray.append(9, 5);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(2, 10);
            sparseIntArray.append(8, 11);
            sparseIntArray.append(10, 12);
            sparseIntArray.append(11, 13);
            sparseIntArray.append(12, 14);
        }
    }

    public k() {
        this.f57488d = new HashMap<>();
    }

    public static void i(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // p113f2.d
    public final void a(HashMap<String, d> map) {
        throw null;
    }

    @Override // p113f2.d
    /* JADX INFO: renamed from: b */
    public final d clone() {
        k kVar = new k();
        super.c(this);
        kVar.f57551e = this.f57551e;
        kVar.f57552f = this.f57552f;
        kVar.f57553g = this.f57553g;
        kVar.f57554h = this.f57554h;
        kVar.f57555i = this.f57555i;
        kVar.f57556j = this.f57556j;
        kVar.f57557k = this.f57557k;
        kVar.l = this.l;
        kVar.f57558m = this.f57558m;
        kVar.f57559n = this.f57559n;
        kVar.f57560o = this.f57560o;
        kVar.f57561p = this.f57561p;
        kVar.f57562q = this.f57562q;
        kVar.f57563r = this.f57563r;
        kVar.f57567v = this.f57567v;
        kVar.w = this.w;
        kVar.f57568x = this.f57568x;
        return kVar;
    }

    @Override // p113f2.d
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58516k);
        SparseIntArray sparseIntArray = a.f57569a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f57569a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f57553g = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 2:
                    this.f57554h = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 3:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f57551e = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 5:
                    this.l = typedArrayObtainStyledAttributes.getFloat(index, this.l);
                    break;
                case 6:
                    this.f57555i = typedArrayObtainStyledAttributes.getResourceId(index, this.f57555i);
                    break;
                case 7:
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
                case 8:
                    int integer = typedArrayObtainStyledAttributes.getInteger(index, this.f57485a);
                    this.f57485a = integer;
                    this.f57561p = (integer + 0.5f) / 100.0f;
                    break;
                case 9:
                    this.f57556j = typedArrayObtainStyledAttributes.getResourceId(index, this.f57556j);
                    break;
                case 10:
                    this.f57563r = typedArrayObtainStyledAttributes.getBoolean(index, this.f57563r);
                    break;
                case 11:
                    this.f57552f = typedArrayObtainStyledAttributes.getResourceId(index, this.f57552f);
                    break;
                case 12:
                    this.f57566u = typedArrayObtainStyledAttributes.getResourceId(index, this.f57566u);
                    break;
                case 13:
                    this.f57564s = typedArrayObtainStyledAttributes.getResourceId(index, this.f57564s);
                    break;
                case 14:
                    this.f57565t = typedArrayObtainStyledAttributes.getResourceId(index, this.f57565t);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    public final void g(View view, float f10) {
        boolean z10;
        boolean z11;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z12;
        boolean z13;
        boolean z14 = true;
        boolean z15 = false;
        if (this.f57556j != -1) {
            if (this.f57557k == null) {
                this.f57557k = ((ViewGroup) view.getParent()).findViewById(this.f57556j);
            }
            i(this.f57567v, this.f57557k, this.f57563r);
            i(this.w, view, this.f57563r);
            if (this.f57567v.intersect(this.w)) {
                if (this.f57558m) {
                    this.f57558m = false;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f57560o) {
                    this.f57560o = false;
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f57559n = true;
            } else {
                if (this.f57558m) {
                    z10 = false;
                } else {
                    this.f57558m = true;
                    z10 = true;
                }
                if (this.f57559n) {
                    this.f57559n = false;
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.f57560o = true;
                boolean z16 = z12;
                z13 = false;
                z15 = z16;
            }
            z14 = z13;
        } else {
            if (this.f57558m) {
                float f15 = this.f57561p;
                if ((this.f57562q - f15) * (f10 - f15) < 0.0f) {
                    this.f57558m = false;
                    z10 = true;
                }
                if (this.f57559n) {
                    f13 = this.f57561p;
                    f14 = f10 - f13;
                    if ((this.f57562q - f13) * f14 >= 0.0f && f14 < 0.0f) {
                        this.f57559n = false;
                        z11 = true;
                    }
                    if (this.f57560o) {
                        f11 = this.f57561p;
                        f12 = f10 - f11;
                        if ((this.f57562q - f11) * f12 >= 0.0f && f12 > 0.0f) {
                            this.f57560o = false;
                        }
                        z15 = z11;
                    } else if (Math.abs(f10 - this.f57561p) > this.l) {
                        this.f57560o = true;
                    }
                    z14 = false;
                    z15 = z11;
                } else if (Math.abs(f10 - this.f57561p) > this.l) {
                    this.f57559n = true;
                }
                z11 = false;
                if (this.f57560o) {
                    f11 = this.f57561p;
                    f12 = f10 - f11;
                    if ((this.f57562q - f11) * f12 >= 0.0f) {
                    }
                    z15 = z11;
                } else if (Math.abs(f10 - this.f57561p) > this.l) {
                    this.f57560o = true;
                }
                z14 = false;
                z15 = z11;
            } else if (Math.abs(f10 - this.f57561p) > this.l) {
                this.f57558m = true;
            }
            z10 = false;
            if (this.f57559n) {
                f13 = this.f57561p;
                f14 = f10 - f13;
                if ((this.f57562q - f13) * f14 >= 0.0f) {
                }
                if (this.f57560o) {
                    f11 = this.f57561p;
                    f12 = f10 - f11;
                    if ((this.f57562q - f11) * f12 >= 0.0f) {
                    }
                    z15 = z11;
                } else if (Math.abs(f10 - this.f57561p) > this.l) {
                    this.f57560o = true;
                }
                z14 = false;
                z15 = z11;
            } else if (Math.abs(f10 - this.f57561p) > this.l) {
                this.f57559n = true;
            }
            z11 = false;
            if (this.f57560o) {
                f11 = this.f57561p;
                f12 = f10 - f11;
                if ((this.f57562q - f11) * f12 >= 0.0f) {
                }
                z15 = z11;
            } else if (Math.abs(f10 - this.f57561p) > this.l) {
                this.f57560o = true;
            }
            z14 = false;
            z15 = z11;
        }
        this.f57562q = f10;
        if (z15 || z10 || z14) {
            q qVar = (q) view.getParent();
            q.i iVar = qVar.f57676q0;
            CopyOnWriteArrayList<q.i> copyOnWriteArrayList = qVar.f57630H0;
            if (copyOnWriteArrayList != null) {
                Iterator<q.i> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }
        }
        View viewFindViewById = this.f57552f == -1 ? view : ((q) view.getParent()).findViewById(this.f57552f);
        if (z15) {
            String str = this.f57553g;
            if (str != null) {
                h(viewFindViewById, str);
            }
            if (this.f57564s != -1) {
                ((q) view.getParent()).I(this.f57564s, viewFindViewById);
            }
        }
        if (z14) {
            String str2 = this.f57554h;
            if (str2 != null) {
                h(viewFindViewById, str2);
            }
            if (this.f57565t != -1) {
                ((q) view.getParent()).I(this.f57565t, viewFindViewById);
            }
        }
        if (z10) {
            String str3 = this.f57551e;
            if (str3 != null) {
                h(viewFindViewById, str3);
            }
            if (this.f57566u != -1) {
                ((q) view.getParent()).I(this.f57566u, viewFindViewById);
            }
        }
    }

    public final void h(View view, String str) {
        Method method;
        if (str == null) {
            return;
        }
        if (!str.startsWith(".")) {
            if (this.f57568x.containsKey(str)) {
                method = this.f57568x.get(str);
                if (method == null) {
                    return;
                }
            } else {
                method = null;
            }
            if (method == null) {
                try {
                    method = view.getClass().getMethod(str, new Class[0]);
                    this.f57568x.put(str, method);
                } catch (NoSuchMethodException unused) {
                    this.f57568x.put(str, null);
                    view.getClass();
                    p113f2.a.c(view);
                    return;
                }
            }
            try {
                method.invoke(view, new Object[0]);
                return;
            } catch (Exception unused2) {
                view.getClass();
                p113f2.a.c(view);
                return;
            }
        }
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f57488d.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z10 || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = this.f57488d.get(str2);
                if (aVar != null) {
                    Class<?> cls = view.getClass();
                    boolean z11 = aVar.f30273a;
                    String strE = aVar.f30274b;
                    if (!z11) {
                        strE = b.e("set", strE);
                    }
                    try {
                        int i10 = androidx.constraintlayout.widget.a.C0350a.f30281a[aVar.f30275c.ordinal()];
                        Class cls2 = Integer.TYPE;
                        Class cls3 = Float.TYPE;
                        switch (i10) {
                            case 1:
                            case 6:
                                cls.getMethod(strE, cls2).invoke(view, Integer.valueOf(aVar.f30276d));
                                break;
                            case 2:
                                cls.getMethod(strE, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f30279g));
                                break;
                            case 3:
                                cls.getMethod(strE, CharSequence.class).invoke(view, aVar.f30278f);
                                break;
                            case 4:
                                cls.getMethod(strE, cls2).invoke(view, Integer.valueOf(aVar.f30280h));
                                break;
                            case 5:
                                Method method2 = cls.getMethod(strE, Drawable.class);
                                ColorDrawable colorDrawable = new ColorDrawable();
                                colorDrawable.setColor(aVar.f30280h);
                                method2.invoke(view, colorDrawable);
                                break;
                            case 7:
                                cls.getMethod(strE, cls3).invoke(view, Float.valueOf(aVar.f30277e));
                                break;
                            case 8:
                                cls.getMethod(strE, cls3).invoke(view, Float.valueOf(aVar.f30277e));
                                break;
                        }
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    } catch (NoSuchMethodException e11) {
                        e11.getMessage();
                    } catch (InvocationTargetException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // p113f2.d
    public final void d(HashSet<String> hashSet) {
    }
}
