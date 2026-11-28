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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30273a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f30274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f30275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f30277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f30278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30280h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0350a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30281a;

        static {
            int[] iArr = new int[b.values().length];
            f30281a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30281a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30281a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30281a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30281a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30281a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30281a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30281a[b.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public a(a aVar, Object obj) {
        this.f30274b = aVar.f30274b;
        this.f30275c = aVar.f30275c;
        f(obj);
    }

    public static void d(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        b bVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), p134g2.d.f58511f);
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
            a aVar = new a();
            aVar.f30274b = string;
            aVar.f30275c = bVar2;
            aVar.f30273a = z10;
            aVar.f(objValueOf2);
            map.put(string, aVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void e(View view, HashMap<String, a> map) {
        Class<?> cls = view.getClass();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            a aVar = map.get(next);
            if (!aVar.f30273a) {
                next = A.b.e("set", next);
            }
            try {
                int i10 = C0350a.f30281a[aVar.f30275c.ordinal()];
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (i10) {
                    case 1:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f30276d));
                        break;
                    case 2:
                        cls.getMethod(next, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f30279g));
                        break;
                    case 3:
                        cls.getMethod(next, CharSequence.class).invoke(view, aVar.f30278f);
                        break;
                    case 4:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f30280h));
                        break;
                    case 5:
                        Method method = cls.getMethod(next, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f30280h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f30276d));
                        break;
                    case 7:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(aVar.f30277e));
                        break;
                    case 8:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(aVar.f30277e));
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

    public final float a() {
        switch (C0350a.f30281a[this.f30275c.ordinal()]) {
            case 2:
                return this.f30279g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f30276d;
            case 7:
                return this.f30277e;
            case 8:
                return this.f30277e;
            default:
                return Float.NaN;
        }
    }

    public final void b(float[] fArr) {
        switch (C0350a.f30281a[this.f30275c.ordinal()]) {
            case 2:
                fArr[0] = this.f30279g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i10 = this.f30280h;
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
                fArr[0] = this.f30276d;
                return;
            case 7:
                fArr[0] = this.f30277e;
                return;
            case 8:
                fArr[0] = this.f30277e;
                return;
            default:
                return;
        }
    }

    public final int c() {
        int i10 = C0350a.f30281a[this.f30275c.ordinal()];
        return (i10 == 4 || i10 == 5) ? 4 : 1;
    }

    public final void f(Object obj) {
        switch (C0350a.f30281a[this.f30275c.ordinal()]) {
            case 1:
            case 6:
                this.f30276d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f30279g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f30278f = (String) obj;
                break;
            case 4:
            case 5:
                this.f30280h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f30277e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f30277e = ((Float) obj).floatValue();
                break;
        }
    }
}
