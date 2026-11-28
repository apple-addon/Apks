package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import p000A.C0001b;
import p650g2.C18632d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8837a {

    /* JADX INFO: renamed from: a */
    public boolean f30718a = false;

    /* JADX INFO: renamed from: b */
    public String f30719b;

    /* JADX INFO: renamed from: c */
    public b f30720c;

    /* JADX INFO: renamed from: d */
    public int f30721d;

    /* JADX INFO: renamed from: e */
    public float f30722e;

    /* JADX INFO: renamed from: f */
    public String f30723f;

    /* JADX INFO: renamed from: g */
    public boolean f30724g;

    /* JADX INFO: renamed from: h */
    public int f30725h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30726a;

        static {
            int[] iArr = new int[b.values().length];
            f30726a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30726a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30726a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30726a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30726a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30726a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30726a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30726a[b.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b BOOLEAN_TYPE;
        public static final b COLOR_DRAWABLE_TYPE;
        public static final b COLOR_TYPE;
        public static final b DIMENSION_TYPE;
        public static final b FLOAT_TYPE;
        public static final b INT_TYPE;
        public static final b REFERENCE_TYPE;
        public static final b STRING_TYPE;

        static {
            b bVar = new b("INT_TYPE", 0);
            INT_TYPE = bVar;
            b bVar2 = new b("FLOAT_TYPE", 1);
            FLOAT_TYPE = bVar2;
            b bVar3 = new b("COLOR_TYPE", 2);
            COLOR_TYPE = bVar3;
            b bVar4 = new b("COLOR_DRAWABLE_TYPE", 3);
            COLOR_DRAWABLE_TYPE = bVar4;
            b bVar5 = new b("STRING_TYPE", 4);
            STRING_TYPE = bVar5;
            b bVar6 = new b("BOOLEAN_TYPE", 5);
            BOOLEAN_TYPE = bVar6;
            b bVar7 = new b("DIMENSION_TYPE", 6);
            DIMENSION_TYPE = bVar7;
            b bVar8 = new b("REFERENCE_TYPE", 7);
            REFERENCE_TYPE = bVar8;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public C8837a(C8837a c8837a, Object obj) {
        this.f30719b = c8837a.f30719b;
        this.f30720c = c8837a.f30720c;
        m11551f(obj);
    }

    /* JADX INFO: renamed from: d */
    public static void m11546d(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        b bVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60064f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        b bVar2 = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z10 = true;
            } else if (index == 1) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                bVar2 = b.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    bVar = b.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    bVar = b.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 7) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    bVar = b.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == 6) {
                    bVar = b.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == 9) {
                    bVar = b.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 8) {
                    bVar = b.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                bVar2 = bVar;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            C8837a c8837a = new C8837a();
            c8837a.f30719b = string;
            c8837a.f30720c = bVar2;
            c8837a.f30718a = z10;
            c8837a.m11551f(objValueOf2);
            map.put(string, c8837a);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: e */
    public static void m11547e(View view, HashMap<String, C8837a> map) {
        Class<?> cls = view.getClass();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            C8837a c8837a = map.get(next);
            if (!c8837a.f30718a) {
                next = C0001b.m5e("set", next);
            }
            try {
                int i10 = a.f30726a[c8837a.f30720c.ordinal()];
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (i10) {
                    case 1:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(c8837a.f30721d));
                        break;
                    case 2:
                        cls.getMethod(next, Boolean.TYPE).invoke(view, Boolean.valueOf(c8837a.f30724g));
                        break;
                    case 3:
                        cls.getMethod(next, CharSequence.class).invoke(view, c8837a.f30723f);
                        break;
                    case 4:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(c8837a.f30725h));
                        break;
                    case 5:
                        Method method = cls.getMethod(next, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c8837a.f30725h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(c8837a.f30721d));
                        break;
                    case 7:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(c8837a.f30722e));
                        break;
                    case 8:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(c8837a.f30722e));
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

    /* JADX INFO: renamed from: a */
    public final float m11548a() {
        switch (a.f30726a[this.f30720c.ordinal()]) {
            case 2:
                return this.f30724g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f30721d;
            case 7:
                return this.f30722e;
            case 8:
                return this.f30722e;
            default:
                return Float.NaN;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11549b(float[] fArr) {
        switch (a.f30726a[this.f30720c.ordinal()]) {
            case 2:
                fArr[0] = this.f30724g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i10 = this.f30725h;
                int i11 = (i10 >> 24) & 255;
                float fPow = (float) Math.pow(((i10 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i10 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i10 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i11 / 255.0f;
                return;
            case 6:
                fArr[0] = this.f30721d;
                return;
            case 7:
                fArr[0] = this.f30722e;
                return;
            case 8:
                fArr[0] = this.f30722e;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m11550c() {
        int i10 = a.f30726a[this.f30720c.ordinal()];
        return (i10 == 4 || i10 == 5) ? 4 : 1;
    }

    /* JADX INFO: renamed from: f */
    public final void m11551f(Object obj) {
        switch (a.f30726a[this.f30720c.ordinal()]) {
            case 1:
            case 6:
                this.f30721d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f30724g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f30723f = (String) obj;
                break;
            case 4:
            case 5:
                this.f30725h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f30722e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f30722e = ((Float) obj).floatValue();
                break;
        }
    }
}
