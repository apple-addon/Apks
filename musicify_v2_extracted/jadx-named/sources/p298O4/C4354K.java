package p298O4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.xmlpull.v1.XmlPullParserException;
import p006A6.C0087m;
import p040Bi.C0414e;
import p149Gj.C1732w;
import p150H.C1787a;
import p319P4.C4579a;
import p361R4.C5017n;
import p361R4.C5018o;
import p843r2.C22902c;

/* JADX INFO: renamed from: O4.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4354K {

    /* JADX INFO: renamed from: c */
    public static final ThreadLocal<TypedValue> f14833c = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public final Context f14834a;

    /* JADX INFO: renamed from: b */
    public final C4362T f14835b;

    /* JADX INFO: renamed from: O4.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static AbstractC4357N m6678a(TypedValue typedValue, AbstractC4357N abstractC4357N, AbstractC4357N abstractC4357N2, String str, String str2) throws XmlPullParserException {
            if (abstractC4357N == null || abstractC4357N == abstractC4357N2) {
                return abstractC4357N == null ? abstractC4357N2 : abstractC4357N;
            }
            StringBuilder sbM226b = C0087m.m226b("Type is ", str, " but found ", str2, ": ");
            sbM226b.append(typedValue.data);
            throw new XmlPullParserException(sbM226b.toString());
        }
    }

    public C4354K(Context context, C4362T navigatorProvider) {
        C19981l.m26525g(navigatorProvider, "navigatorProvider");
        this.f14834a = context;
        this.f14835b = navigatorProvider;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x021f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0229  */
    /* JADX WARN: Code duplicated, block: B:130:0x023c  */
    /* JADX WARN: Code duplicated, block: B:131:0x024f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0253  */
    /* JADX WARN: Code duplicated, block: B:134:0x025d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0261  */
    /* JADX WARN: Code duplicated, block: B:137:0x026b  */
    /* JADX WARN: Code duplicated, block: B:139:0x026f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0279  */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x0279, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public static C4385r m6675c(TypedArray typedArray, Resources resources, int i10) throws XmlPullParserException {
        AbstractC4357N gVar;
        boolean z10;
        Object objMo6688g;
        boolean z11;
        AbstractC4357N abstractC4357N;
        Class<?> componentType;
        boolean z12 = typedArray.getBoolean(3, false);
        ThreadLocal<TypedValue> threadLocal = f14833c;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        if (string != null) {
            String resourcePackageName = resources.getResourcePackageName(i10);
            if (string.startsWith("java")) {
                try {
                    gVar = AbstractC4357N.b.m6686a("j$" + string.substring(4), resourcePackageName);
                } catch (RuntimeException e10) {
                    if (!(e10.getCause() instanceof ClassNotFoundException)) {
                        throw e10;
                    }
                    gVar = AbstractC4357N.b.m6686a(string, resourcePackageName);
                }
            } else {
                gVar = AbstractC4357N.b.m6686a(string, resourcePackageName);
            }
        } else {
            gVar = null;
        }
        boolean value = typedArray.getValue(1, typedValue);
        C4383p c4383p = AbstractC4357N.f14863f;
        C4372e c4372e = AbstractC4357N.f14869l;
        C4367Y c4367y = AbstractC4357N.f14872o;
        C4380m c4380m = AbstractC4357N.f14859b;
        C4376i c4376i = AbstractC4357N.f14866i;
        if (value) {
            AbstractC4357N.a aVar = AbstractC4357N.f14860c;
            z10 = false;
            if (gVar == aVar) {
                int i11 = typedValue.resourceId;
                if (i11 != 0) {
                    objMo6688g = Integer.valueOf(i11);
                } else {
                    if (typedValue.type != 16 || typedValue.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + gVar.mo6681b() + ". Must be a reference to a resource.");
                    }
                    objMo6688g = 0;
                }
            } else {
                int i12 = typedValue.resourceId;
                if (i12 != 0) {
                    if (gVar != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + gVar.mo6681b() + ". You must use a \"reference\" type to reference other resources.");
                    }
                    objMo6688g = Integer.valueOf(i12);
                    gVar = aVar;
                } else if (gVar == c4367y) {
                    objMo6688g = typedArray.getString(1);
                } else {
                    int i13 = typedValue.type;
                    if (i13 == 3) {
                        String value2 = typedValue.string.toString();
                        if (gVar == null) {
                            C19981l.m26525g(value2, "value");
                            try {
                                try {
                                    try {
                                        try {
                                            c4380m.mo6688g(value2);
                                            gVar = c4380m;
                                        } catch (IllegalArgumentException unused) {
                                            c4372e.mo6688g(value2);
                                            gVar = c4372e;
                                        }
                                    } catch (IllegalArgumentException unused2) {
                                        c4376i.mo6688g(value2);
                                        gVar = c4376i;
                                    }
                                } catch (IllegalArgumentException unused3) {
                                    gVar = c4367y;
                                }
                            } catch (IllegalArgumentException unused4) {
                                c4383p.mo6688g(value2);
                                gVar = c4383p;
                            }
                        }
                        objMo6688g = gVar.mo6688g(value2);
                    } else if (i13 == 4) {
                        gVar = a.m6678a(typedValue, gVar, c4376i, string, "float");
                        objMo6688g = Float.valueOf(typedValue.getFloat());
                    } else if (i13 == 5) {
                        gVar = a.m6678a(typedValue, gVar, c4380m, string, "dimension");
                        objMo6688g = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                    } else if (i13 == 18) {
                        gVar = a.m6678a(typedValue, gVar, c4372e, string, "boolean");
                        objMo6688g = Boolean.valueOf(typedValue.data != 0);
                    } else {
                        if (i13 < 16 || i13 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                        }
                        if (gVar == c4376i) {
                            gVar = a.m6678a(typedValue, gVar, c4376i, string, "float");
                            objMo6688g = Float.valueOf(typedValue.data);
                        } else {
                            gVar = a.m6678a(typedValue, gVar, c4380m, string, "integer");
                            objMo6688g = Integer.valueOf(typedValue.data);
                        }
                    }
                }
            }
        } else {
            z10 = false;
            objMo6688g = null;
        }
        if (objMo6688g != null) {
            z11 = true;
        } else {
            z11 = z10;
            objMo6688g = null;
        }
        if (gVar == null) {
            gVar = null;
        }
        if (gVar == null) {
            if (objMo6688g instanceof Integer) {
                abstractC4357N = c4380m;
            } else if (objMo6688g instanceof int[]) {
                abstractC4357N = AbstractC4357N.f14861d;
            } else if (objMo6688g instanceof Long) {
                abstractC4357N = c4383p;
            } else if (objMo6688g instanceof long[]) {
                abstractC4357N = AbstractC4357N.f14864g;
            } else if (objMo6688g instanceof Float) {
                abstractC4357N = c4376i;
            } else if (objMo6688g instanceof float[]) {
                abstractC4357N = AbstractC4357N.f14867j;
            } else if (objMo6688g instanceof Boolean) {
                abstractC4357N = c4372e;
            } else if (objMo6688g instanceof boolean[]) {
                abstractC4357N = AbstractC4357N.f14870m;
            } else {
                abstractC4357N = ((objMo6688g instanceof String) || objMo6688g == null) ? c4367y : null;
            }
            if (abstractC4357N != null) {
                gVar = abstractC4357N;
            } else if ((objMo6688g instanceof Object[]) && (((Object[]) objMo6688g) instanceof String[])) {
                gVar = AbstractC4357N.f14873p;
            } else {
                C19981l.m26522d(objMo6688g);
                if (objMo6688g.getClass().isArray()) {
                    Class<?> componentType2 = objMo6688g.getClass().getComponentType();
                    C19981l.m26522d(componentType2);
                    if (Parcelable.class.isAssignableFrom(componentType2)) {
                        Class<?> componentType3 = objMo6688g.getClass().getComponentType();
                        C19981l.m26523e(componentType3, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                        gVar = new AbstractC4357N.d(componentType3);
                    } else if (objMo6688g.getClass().isArray()) {
                        componentType = objMo6688g.getClass().getComponentType();
                        C19981l.m26522d(componentType);
                        if (Serializable.class.isAssignableFrom(componentType)) {
                            Class<?> componentType4 = objMo6688g.getClass().getComponentType();
                            C19981l.m26523e(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                            gVar = new AbstractC4357N.f(componentType4);
                        } else if (objMo6688g instanceof Parcelable) {
                            gVar = new AbstractC4357N.e(objMo6688g.getClass());
                        } else if (objMo6688g instanceof Enum) {
                            gVar = new AbstractC4357N.c(objMo6688g.getClass());
                        } else {
                            if (objMo6688g instanceof Serializable) {
                                throw new IllegalArgumentException("Object of type " + objMo6688g.getClass().getName() + " is not supported for navigation arguments.");
                            }
                            gVar = new AbstractC4357N.g(objMo6688g.getClass());
                        }
                    } else if (objMo6688g instanceof Parcelable) {
                        gVar = new AbstractC4357N.e(objMo6688g.getClass());
                    } else if (objMo6688g instanceof Enum) {
                        gVar = new AbstractC4357N.c(objMo6688g.getClass());
                    } else {
                        if (objMo6688g instanceof Serializable) {
                            throw new IllegalArgumentException("Object of type " + objMo6688g.getClass().getName() + " is not supported for navigation arguments.");
                        }
                        gVar = new AbstractC4357N.g(objMo6688g.getClass());
                    }
                } else if (objMo6688g.getClass().isArray()) {
                    componentType = objMo6688g.getClass().getComponentType();
                    C19981l.m26522d(componentType);
                    if (Serializable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType5 = objMo6688g.getClass().getComponentType();
                        C19981l.m26523e(componentType5, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        gVar = new AbstractC4357N.f(componentType5);
                    } else if (objMo6688g instanceof Parcelable) {
                        gVar = new AbstractC4357N.e(objMo6688g.getClass());
                    } else if (objMo6688g instanceof Enum) {
                        gVar = new AbstractC4357N.c(objMo6688g.getClass());
                    } else {
                        if (objMo6688g instanceof Serializable) {
                            throw new IllegalArgumentException("Object of type " + objMo6688g.getClass().getName() + " is not supported for navigation arguments.");
                        }
                        gVar = new AbstractC4357N.g(objMo6688g.getClass());
                    }
                } else if (objMo6688g instanceof Parcelable) {
                    gVar = new AbstractC4357N.e(objMo6688g.getClass());
                } else if (objMo6688g instanceof Enum) {
                    gVar = new AbstractC4357N.c(objMo6688g.getClass());
                } else {
                    if (objMo6688g instanceof Serializable) {
                        throw new IllegalArgumentException("Object of type " + objMo6688g.getClass().getName() + " is not supported for navigation arguments.");
                    }
                    gVar = new AbstractC4357N.g(objMo6688g.getClass());
                }
            }
        }
        return new C4385r(gVar, z12, objMo6688g, z11);
    }

    /* JADX INFO: renamed from: a */
    public final C4350G m6676a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i10) throws XmlPullParserException, IOException {
        int depth;
        TypedArray typedArray;
        Object obj;
        String strM2970B;
        String strM2970B2;
        String strM2970B3;
        int i11 = i10;
        boolean z10 = false;
        String name = xmlResourceParser.getName();
        C19981l.m26524f(name, "getName(...)");
        C4350G c4350gMo5671a = this.f14835b.m6697b(name).mo5671a();
        Context context = this.f14834a;
        c4350gMo5671a.mo6667s(context, attributeSet);
        int i12 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i12 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                boolean zEquals = "argument".equals(name2);
                int[] iArr = C4579a.f15485b;
                C5018o c5018o = c4350gMo5671a.f14820b;
                if (zEquals) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
                    C19981l.m26524f(typedArrayObtainAttributes, "obtainAttributes(...)");
                    String string = typedArrayObtainAttributes.getString(z10 ? 1 : 0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    C4385r c4385rM6675c = m6675c(typedArrayObtainAttributes, resources, i11);
                    c5018o.getClass();
                    c5018o.f17134d.put(string, c4385rM6675c);
                    Unit unit = Unit.f64582a;
                    typedArrayObtainAttributes.recycle();
                } else if ("deepLink".equals(name2)) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, C4579a.f15486c);
                    C19981l.m26524f(typedArrayObtainAttributes2, "obtainAttributes(...)");
                    String string2 = typedArrayObtainAttributes2.getString(3);
                    String string3 = typedArrayObtainAttributes2.getString(1);
                    String string4 = typedArrayObtainAttributes2.getString(2);
                    if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                        throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                    }
                    if (string2 != null) {
                        String packageName = context.getPackageName();
                        C19981l.m26524f(packageName, "getPackageName(...)");
                        strM2970B = C1732w.m2970B(string2, "${applicationId}", packageName);
                    } else {
                        strM2970B = null;
                    }
                    if (string3 == null || string3.length() == 0) {
                        strM2970B2 = null;
                    } else {
                        String packageName2 = context.getPackageName();
                        C19981l.m26524f(packageName2, "getPackageName(...)");
                        strM2970B2 = C1732w.m2970B(string3, "${applicationId}", packageName2);
                        if (strM2970B2.length() <= 0) {
                            throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
                        }
                    }
                    if (string4 != null) {
                        String packageName3 = context.getPackageName();
                        C19981l.m26524f(packageName3, "getPackageName(...)");
                        strM2970B3 = C1732w.m2970B(string4, "${applicationId}", packageName3);
                    } else {
                        strM2970B3 = null;
                    }
                    C4348E c4348e = new C4348E(strM2970B, strM2970B2, strM2970B3);
                    c5018o.getClass();
                    ArrayList arrayListM741j = C0414e.m741j(c5018o.f17134d, new C5017n(c4348e, z10 ? 1 : 0));
                    if (!arrayListM741j.isEmpty()) {
                        StringBuilder sbM3022h = C1787a.m3022h("Deep link ", strM2970B, " can't be used to open destination ");
                        sbM3022h.append(c5018o.f17131a);
                        sbM3022h.append(".\nFollowing required arguments are missing: ");
                        sbM3022h.append(arrayListM741j);
                        throw new IllegalArgumentException(sbM3022h.toString().toString());
                    }
                    c5018o.f17133c.add(c4348e);
                    Unit unit2 = Unit.f64582a;
                    typedArrayObtainAttributes2.recycle();
                } else if ("action".equals(name2)) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4579a.f15484a, z10 ? 1 : 0, z10 ? 1 : 0);
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(z10 ? 1 : 0, z10 ? 1 : 0);
                    C4384q c4384q = new C4384q(typedArrayObtainStyledAttributes.getResourceId(1, z10 ? 1 : 0));
                    c4384q.f14902b = new C4355L(typedArrayObtainStyledAttributes.getBoolean(4, z10), typedArrayObtainStyledAttributes.getBoolean(10, z10), typedArrayObtainStyledAttributes.getResourceId(7, -1), typedArrayObtainStyledAttributes.getBoolean(8, false), typedArrayObtainStyledAttributes.getBoolean(9, false), typedArrayObtainStyledAttributes.getResourceId(2, -1), typedArrayObtainStyledAttributes.getResourceId(3, -1), typedArrayObtainStyledAttributes.getResourceId(5, -1), typedArrayObtainStyledAttributes.getResourceId(6, -1));
                    Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    Context context2 = context;
                    int i13 = 1;
                    int depth3 = xmlResourceParser.getDepth() + 1;
                    int i14 = depth2;
                    while (true) {
                        int next2 = xmlResourceParser.next();
                        if (next2 == i13) {
                            typedArray = typedArrayObtainStyledAttributes;
                            break;
                        }
                        int depth4 = xmlResourceParser.getDepth();
                        typedArray = typedArrayObtainStyledAttributes;
                        if (depth4 < depth3 && next2 == 3) {
                            break;
                        }
                        if (next2 == 2 && depth4 <= depth3) {
                            if ("argument".equals(xmlResourceParser.getName())) {
                                TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, iArr);
                                C19981l.m26524f(typedArrayObtainAttributes3, "obtainAttributes(...)");
                                String string5 = typedArrayObtainAttributes3.getString(0);
                                if (string5 == null) {
                                    throw new XmlPullParserException("Arguments must have a name");
                                }
                                C4385r c4385rM6675c2 = m6675c(typedArrayObtainAttributes3, resources, i11);
                                boolean z11 = c4385rM6675c2.f14906c;
                                if (z11 && z11 && (obj = c4385rM6675c2.f14907d) != null) {
                                    c4385rM6675c2.f14904a.mo6684e(bundleM29230a, string5, obj);
                                }
                                Unit unit3 = Unit.f64582a;
                                typedArrayObtainAttributes3.recycle();
                            }
                            i11 = i10;
                        }
                        typedArrayObtainStyledAttributes = typedArray;
                        i13 = 1;
                    }
                    if (!bundleM29230a.isEmpty()) {
                        c4384q.f14903c = bundleM29230a;
                    }
                    if (c4350gMo5671a instanceof C4369b.a) {
                        throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + c4350gMo5671a + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                    }
                    if (resourceId == 0) {
                        throw new IllegalArgumentException("Cannot have an action with actionId 0");
                    }
                    c4350gMo5671a.f14823e.m2106g(resourceId, c4384q);
                    typedArray.recycle();
                    i11 = i10;
                    depth2 = i14;
                    context = context2;
                    z10 = false;
                } else {
                    Context context3 = context;
                    int i15 = depth2;
                    if ("include".equals(name2) && (c4350gMo5671a instanceof C4351H)) {
                        TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, C4364V.f14894c);
                        C19981l.m26524f(typedArrayObtainAttributes4, "obtainAttributes(...)");
                        z10 = false;
                        ((C4351H) c4350gMo5671a).f14831g.m7321a(m6677b(typedArrayObtainAttributes4.getResourceId(0, 0)));
                        Unit unit4 = Unit.f64582a;
                        typedArrayObtainAttributes4.recycle();
                    } else {
                        z10 = false;
                        z10 = false;
                        if (c4350gMo5671a instanceof C4351H) {
                            ((C4351H) c4350gMo5671a).f14831g.m7321a(m6676a(resources, xmlResourceParser, attributeSet, i10));
                        }
                    }
                    i11 = i10;
                    depth2 = i15;
                    context = context3;
                }
                i12 = 1;
            }
        }
        return c4350gMo5671a;
    }

    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: b */
    public final C4351H m6677b(int i10) {
        int next;
        Resources resources = this.f14834a.getResources();
        XmlResourceParser xml = resources.getXml(i10);
        C19981l.m26524f(xml, "getXml(...)");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e10) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i10) + " line " + xml.getLineNumber(), e10);
                }
            } catch (Throwable th2) {
                xml.close();
                throw th2;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        C19981l.m26522d(attributeSetAsAttributeSet);
        C4350G c4350gM6676a = m6676a(resources, xml, attributeSetAsAttributeSet, i10);
        if (c4350gM6676a instanceof C4351H) {
            C4351H c4351h = (C4351H) c4350gM6676a;
            xml.close();
            return c4351h;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
