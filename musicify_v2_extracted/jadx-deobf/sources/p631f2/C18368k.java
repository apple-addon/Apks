package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C8837a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p000A.C0001b;
import p612e2.AbstractC18230d;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18368k extends AbstractC18361d {

    /* JADX INFO: renamed from: q */
    public float f59089q;

    /* JADX INFO: renamed from: e */
    public String f59077e = null;

    /* JADX INFO: renamed from: f */
    public int f59078f = -1;

    /* JADX INFO: renamed from: g */
    public String f59079g = null;

    /* JADX INFO: renamed from: h */
    public String f59080h = null;

    /* JADX INFO: renamed from: i */
    public int f59081i = -1;

    /* JADX INFO: renamed from: j */
    public int f59082j = -1;

    /* JADX INFO: renamed from: k */
    public View f59083k = null;

    /* JADX INFO: renamed from: l */
    public float f59084l = 0.1f;

    /* JADX INFO: renamed from: m */
    public boolean f59085m = true;

    /* JADX INFO: renamed from: n */
    public boolean f59086n = true;

    /* JADX INFO: renamed from: o */
    public boolean f59087o = true;

    /* JADX INFO: renamed from: p */
    public float f59088p = Float.NaN;

    /* JADX INFO: renamed from: r */
    public boolean f59090r = false;

    /* JADX INFO: renamed from: s */
    public int f59091s = -1;

    /* JADX INFO: renamed from: t */
    public int f59092t = -1;

    /* JADX INFO: renamed from: u */
    public int f59093u = -1;

    /* JADX INFO: renamed from: v */
    public RectF f59094v = new RectF();

    /* JADX INFO: renamed from: w */
    public RectF f59095w = new RectF();

    /* JADX INFO: renamed from: x */
    public HashMap<String, Method> f59096x = new HashMap<>();

    /* JADX INFO: renamed from: f2.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final SparseIntArray f59097a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f59097a = sparseIntArray;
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

    public C18368k() {
        this.f59009d = new HashMap<>();
    }

    /* JADX INFO: renamed from: i */
    public static void m24474i(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: a */
    public final void mo24464a(HashMap<String, AbstractC18230d> map) {
        throw null;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: b */
    public final AbstractC18361d clone() {
        C18368k c18368k = new C18368k();
        super.m24466c(this);
        c18368k.f59077e = this.f59077e;
        c18368k.f59078f = this.f59078f;
        c18368k.f59079g = this.f59079g;
        c18368k.f59080h = this.f59080h;
        c18368k.f59081i = this.f59081i;
        c18368k.f59082j = this.f59082j;
        c18368k.f59083k = this.f59083k;
        c18368k.f59084l = this.f59084l;
        c18368k.f59085m = this.f59085m;
        c18368k.f59086n = this.f59086n;
        c18368k.f59087o = this.f59087o;
        c18368k.f59088p = this.f59088p;
        c18368k.f59089q = this.f59089q;
        c18368k.f59090r = this.f59090r;
        c18368k.f59094v = this.f59094v;
        c18368k.f59095w = this.f59095w;
        c18368k.f59096x = this.f59096x;
        return c18368k;
    }

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: e */
    public final void mo24468e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60069k);
        SparseIntArray sparseIntArray = a.f59097a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f59097a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f59079g = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 2:
                    this.f59080h = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 3:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f59077e = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 5:
                    this.f59084l = typedArrayObtainStyledAttributes.getFloat(index, this.f59084l);
                    break;
                case 6:
                    this.f59081i = typedArrayObtainStyledAttributes.getResourceId(index, this.f59081i);
                    break;
                case 7:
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
                case 8:
                    int integer = typedArrayObtainStyledAttributes.getInteger(index, this.f59006a);
                    this.f59006a = integer;
                    this.f59088p = (integer + 0.5f) / 100.0f;
                    break;
                case 9:
                    this.f59082j = typedArrayObtainStyledAttributes.getResourceId(index, this.f59082j);
                    break;
                case 10:
                    this.f59090r = typedArrayObtainStyledAttributes.getBoolean(index, this.f59090r);
                    break;
                case 11:
                    this.f59078f = typedArrayObtainStyledAttributes.getResourceId(index, this.f59078f);
                    break;
                case 12:
                    this.f59093u = typedArrayObtainStyledAttributes.getResourceId(index, this.f59093u);
                    break;
                case 13:
                    this.f59091s = typedArrayObtainStyledAttributes.getResourceId(index, this.f59091s);
                    break;
                case 14:
                    this.f59092t = typedArrayObtainStyledAttributes.getResourceId(index, this.f59092t);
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
    /* JADX INFO: renamed from: g */
    public final void m24475g(View view, float f10) {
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
        if (this.f59082j != -1) {
            if (this.f59083k == null) {
                this.f59083k = ((ViewGroup) view.getParent()).findViewById(this.f59082j);
            }
            m24474i(this.f59094v, this.f59083k, this.f59090r);
            m24474i(this.f59095w, view, this.f59090r);
            if (this.f59094v.intersect(this.f59095w)) {
                if (this.f59085m) {
                    this.f59085m = false;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f59087o) {
                    this.f59087o = false;
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f59086n = true;
            } else {
                if (this.f59085m) {
                    z10 = false;
                } else {
                    this.f59085m = true;
                    z10 = true;
                }
                if (this.f59086n) {
                    this.f59086n = false;
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.f59087o = true;
                boolean z16 = z12;
                z13 = false;
                z15 = z16;
            }
            z14 = z13;
        } else {
            if (this.f59085m) {
                float f15 = this.f59088p;
                if ((this.f59089q - f15) * (f10 - f15) < 0.0f) {
                    this.f59085m = false;
                    z10 = true;
                }
                if (this.f59086n) {
                    f13 = this.f59088p;
                    f14 = f10 - f13;
                    if ((this.f59089q - f13) * f14 >= 0.0f && f14 < 0.0f) {
                        this.f59086n = false;
                        z11 = true;
                    }
                    if (this.f59087o) {
                        f11 = this.f59088p;
                        f12 = f10 - f11;
                        if ((this.f59089q - f11) * f12 >= 0.0f && f12 > 0.0f) {
                            this.f59087o = false;
                        }
                        z15 = z11;
                    } else if (Math.abs(f10 - this.f59088p) > this.f59084l) {
                        this.f59087o = true;
                    }
                    z14 = false;
                    z15 = z11;
                } else if (Math.abs(f10 - this.f59088p) > this.f59084l) {
                    this.f59086n = true;
                }
                z11 = false;
                if (this.f59087o) {
                    f11 = this.f59088p;
                    f12 = f10 - f11;
                    if ((this.f59089q - f11) * f12 >= 0.0f) {
                    }
                    z15 = z11;
                } else if (Math.abs(f10 - this.f59088p) > this.f59084l) {
                    this.f59087o = true;
                }
                z14 = false;
                z15 = z11;
            } else if (Math.abs(f10 - this.f59088p) > this.f59084l) {
                this.f59085m = true;
            }
            z10 = false;
            if (this.f59086n) {
                f13 = this.f59088p;
                f14 = f10 - f13;
                if ((this.f59089q - f13) * f14 >= 0.0f) {
                }
                if (this.f59087o) {
                    f11 = this.f59088p;
                    f12 = f10 - f11;
                    if ((this.f59089q - f11) * f12 >= 0.0f) {
                    }
                    z15 = z11;
                } else if (Math.abs(f10 - this.f59088p) > this.f59084l) {
                    this.f59087o = true;
                }
                z14 = false;
                z15 = z11;
            } else if (Math.abs(f10 - this.f59088p) > this.f59084l) {
                this.f59086n = true;
            }
            z11 = false;
            if (this.f59087o) {
                f11 = this.f59088p;
                f12 = f10 - f11;
                if ((this.f59089q - f11) * f12 >= 0.0f) {
                }
                z15 = z11;
            } else if (Math.abs(f10 - this.f59088p) > this.f59084l) {
                this.f59087o = true;
            }
            z14 = false;
            z15 = z11;
        }
        this.f59089q = f10;
        if (z15 || z10 || z14) {
            C18374q c18374q = (C18374q) view.getParent();
            C18374q.i iVar = c18374q.f59208q0;
            CopyOnWriteArrayList<C18374q.i> copyOnWriteArrayList = c18374q.f59162H0;
            if (copyOnWriteArrayList != null) {
                Iterator<C18374q.i> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }
        }
        View viewFindViewById = this.f59078f == -1 ? view : ((C18374q) view.getParent()).findViewById(this.f59078f);
        if (z15) {
            String str = this.f59079g;
            if (str != null) {
                m24476h(viewFindViewById, str);
            }
            if (this.f59091s != -1) {
                ((C18374q) view.getParent()).m24497I(this.f59091s, viewFindViewById);
            }
        }
        if (z14) {
            String str2 = this.f59080h;
            if (str2 != null) {
                m24476h(viewFindViewById, str2);
            }
            if (this.f59092t != -1) {
                ((C18374q) view.getParent()).m24497I(this.f59092t, viewFindViewById);
            }
        }
        if (z10) {
            String str3 = this.f59077e;
            if (str3 != null) {
                m24476h(viewFindViewById, str3);
            }
            if (this.f59093u != -1) {
                ((C18374q) view.getParent()).m24497I(this.f59093u, viewFindViewById);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m24476h(View view, String str) {
        Method method;
        if (str == null) {
            return;
        }
        if (!str.startsWith(".")) {
            if (this.f59096x.containsKey(str)) {
                method = this.f59096x.get(str);
                if (method == null) {
                    return;
                }
            } else {
                method = null;
            }
            if (method == null) {
                try {
                    method = view.getClass().getMethod(str, new Class[0]);
                    this.f59096x.put(str, method);
                } catch (NoSuchMethodException unused) {
                    this.f59096x.put(str, null);
                    view.getClass();
                    C18358a.m24462c(view);
                    return;
                }
            }
            try {
                method.invoke(view, new Object[0]);
                return;
            } catch (Exception unused2) {
                view.getClass();
                C18358a.m24462c(view);
                return;
            }
        }
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f59009d.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z10 || lowerCase.matches(str)) {
                C8837a c8837a = this.f59009d.get(str2);
                if (c8837a != null) {
                    Class<?> cls = view.getClass();
                    boolean z11 = c8837a.f30718a;
                    String strM5e = c8837a.f30719b;
                    if (!z11) {
                        strM5e = C0001b.m5e("set", strM5e);
                    }
                    try {
                        int i10 = C8837a.a.f30726a[c8837a.f30720c.ordinal()];
                        Class cls2 = Integer.TYPE;
                        Class cls3 = Float.TYPE;
                        switch (i10) {
                            case 1:
                            case 6:
                                cls.getMethod(strM5e, cls2).invoke(view, Integer.valueOf(c8837a.f30721d));
                                break;
                            case 2:
                                cls.getMethod(strM5e, Boolean.TYPE).invoke(view, Boolean.valueOf(c8837a.f30724g));
                                break;
                            case 3:
                                cls.getMethod(strM5e, CharSequence.class).invoke(view, c8837a.f30723f);
                                break;
                            case 4:
                                cls.getMethod(strM5e, cls2).invoke(view, Integer.valueOf(c8837a.f30725h));
                                break;
                            case 5:
                                Method method2 = cls.getMethod(strM5e, Drawable.class);
                                ColorDrawable colorDrawable = new ColorDrawable();
                                colorDrawable.setColor(c8837a.f30725h);
                                method2.invoke(view, colorDrawable);
                                break;
                            case 7:
                                cls.getMethod(strM5e, cls3).invoke(view, Float.valueOf(c8837a.f30722e));
                                break;
                            case 8:
                                cls.getMethod(strM5e, cls3).invoke(view, Float.valueOf(c8837a.f30722e));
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

    @Override // p631f2.AbstractC18361d
    /* JADX INFO: renamed from: d */
    public final void mo24467d(HashSet<String> hashSet) {
    }
}
