package O4;

import H.C1151a;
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
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f14646c = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f14648b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static N a(TypedValue typedValue, N n10, N n11, String str, String str2) throws XmlPullParserException {
            if (n10 == null || n10 == n11) {
                return n10 == null ? n11 : n10;
            }
            StringBuilder sbB = A6.m.b("Type is ", str, " but found ", str2, ": ");
            sbB.append(typedValue.data);
            throw new XmlPullParserException(sbB.toString());
        }
    }

    public K(Context context, T navigatorProvider) {
        kotlin.jvm.internal.l.g(navigatorProvider, "navigatorProvider");
        this.f14647a = context;
        this.f14648b = navigatorProvider;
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
    public static r c(TypedArray typedArray, Resources resources, int i10) throws XmlPullParserException {
        N gVar;
        boolean z10;
        Object objG;
        boolean z11;
        N n10;
        Class<?> componentType;
        boolean z12 = typedArray.getBoolean(3, false);
        ThreadLocal<TypedValue> threadLocal = f14646c;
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
                    gVar = N.b.a("j$" + string.substring(4), resourcePackageName);
                } catch (RuntimeException e10) {
                    if (!(e10.getCause() instanceof ClassNotFoundException)) {
                        throw e10;
                    }
                    gVar = N.b.a(string, resourcePackageName);
                }
            } else {
                gVar = N.b.a(string, resourcePackageName);
            }
        } else {
            gVar = null;
        }
        boolean value = typedArray.getValue(1, typedValue);
        C1806p c1806p = N.f14676f;
        C1795e c1795e = N.l;
        Y y10 = N.f14684o;
        C1803m c1803m = N.f14672b;
        C1799i c1799i = N.f14679i;
        if (value) {
            N.a aVar = N.f14673c;
            z10 = false;
            if (gVar == aVar) {
                int i11 = typedValue.resourceId;
                if (i11 != 0) {
                    objG = Integer.valueOf(i11);
                } else {
                    if (typedValue.type != 16 || typedValue.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + gVar.b() + ". Must be a reference to a resource.");
                    }
                    objG = 0;
                }
            } else {
                int i12 = typedValue.resourceId;
                if (i12 != 0) {
                    if (gVar != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + gVar.b() + ". You must use a \"reference\" type to reference other resources.");
                    }
                    objG = Integer.valueOf(i12);
                    gVar = aVar;
                } else if (gVar == y10) {
                    objG = typedArray.getString(1);
                } else {
                    int i13 = typedValue.type;
                    if (i13 == 3) {
                        String value2 = typedValue.string.toString();
                        if (gVar == null) {
                            kotlin.jvm.internal.l.g(value2, "value");
                            try {
                                try {
                                    try {
                                        try {
                                            c1803m.g(value2);
                                            gVar = c1803m;
                                        } catch (IllegalArgumentException unused) {
                                            c1795e.g(value2);
                                            gVar = c1795e;
                                        }
                                    } catch (IllegalArgumentException unused2) {
                                        c1799i.g(value2);
                                        gVar = c1799i;
                                    }
                                } catch (IllegalArgumentException unused3) {
                                    gVar = y10;
                                }
                            } catch (IllegalArgumentException unused4) {
                                c1806p.g(value2);
                                gVar = c1806p;
                            }
                        }
                        objG = gVar.g(value2);
                    } else if (i13 == 4) {
                        gVar = a.a(typedValue, gVar, c1799i, string, "float");
                        objG = Float.valueOf(typedValue.getFloat());
                    } else if (i13 == 5) {
                        gVar = a.a(typedValue, gVar, c1803m, string, "dimension");
                        objG = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                    } else if (i13 == 18) {
                        gVar = a.a(typedValue, gVar, c1795e, string, "boolean");
                        objG = Boolean.valueOf(typedValue.data != 0);
                    } else {
                        if (i13 < 16 || i13 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                        }
                        if (gVar == c1799i) {
                            gVar = a.a(typedValue, gVar, c1799i, string, "float");
                            objG = Float.valueOf(typedValue.data);
                        } else {
                            gVar = a.a(typedValue, gVar, c1803m, string, "integer");
                            objG = Integer.valueOf(typedValue.data);
                        }
                    }
                }
            }
        } else {
            z10 = false;
            objG = null;
        }
        if (objG != null) {
            z11 = true;
        } else {
            z11 = z10;
            objG = null;
        }
        if (gVar == null) {
            gVar = null;
        }
        if (gVar == null) {
            if (objG instanceof Integer) {
                n10 = c1803m;
            } else if (objG instanceof int[]) {
                n10 = N.f14674d;
            } else if (objG instanceof Long) {
                n10 = c1806p;
            } else if (objG instanceof long[]) {
                n10 = N.f14677g;
            } else if (objG instanceof Float) {
                n10 = c1799i;
            } else if (objG instanceof float[]) {
                n10 = N.f14680j;
            } else if (objG instanceof Boolean) {
                n10 = c1795e;
            } else if (objG instanceof boolean[]) {
                n10 = N.f14682m;
            } else {
                n10 = ((objG instanceof String) || objG == null) ? y10 : null;
            }
            if (n10 != null) {
                gVar = n10;
            } else if ((objG instanceof Object[]) && (((Object[]) objG) instanceof String[])) {
                gVar = N.f14685p;
            } else {
                kotlin.jvm.internal.l.d(objG);
                if (objG.getClass().isArray()) {
                    Class<?> componentType2 = objG.getClass().getComponentType();
                    kotlin.jvm.internal.l.d(componentType2);
                    if (Parcelable.class.isAssignableFrom(componentType2)) {
                        Class<?> componentType3 = objG.getClass().getComponentType();
                        kotlin.jvm.internal.l.e(componentType3, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                        gVar = new N.d(componentType3);
                    } else if (objG.getClass().isArray()) {
                        componentType = objG.getClass().getComponentType();
                        kotlin.jvm.internal.l.d(componentType);
                        if (Serializable.class.isAssignableFrom(componentType)) {
                            Class<?> componentType4 = objG.getClass().getComponentType();
                            kotlin.jvm.internal.l.e(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                            gVar = new N.f(componentType4);
                        } else if (objG instanceof Parcelable) {
                            gVar = new N.e(objG.getClass());
                        } else if (objG instanceof Enum) {
                            gVar = new N.c(objG.getClass());
                        } else {
                            if (objG instanceof Serializable) {
                                throw new IllegalArgumentException("Object of type " + objG.getClass().getName() + " is not supported for navigation arguments.");
                            }
                            gVar = new N.g(objG.getClass());
                        }
                    } else if (objG instanceof Parcelable) {
                        gVar = new N.e(objG.getClass());
                    } else if (objG instanceof Enum) {
                        gVar = new N.c(objG.getClass());
                    } else {
                        if (objG instanceof Serializable) {
                            throw new IllegalArgumentException("Object of type " + objG.getClass().getName() + " is not supported for navigation arguments.");
                        }
                        gVar = new N.g(objG.getClass());
                    }
                } else if (objG.getClass().isArray()) {
                    componentType = objG.getClass().getComponentType();
                    kotlin.jvm.internal.l.d(componentType);
                    if (Serializable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType5 = objG.getClass().getComponentType();
                        kotlin.jvm.internal.l.e(componentType5, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        gVar = new N.f(componentType5);
                    } else if (objG instanceof Parcelable) {
                        gVar = new N.e(objG.getClass());
                    } else if (objG instanceof Enum) {
                        gVar = new N.c(objG.getClass());
                    } else {
                        if (objG instanceof Serializable) {
                            throw new IllegalArgumentException("Object of type " + objG.getClass().getName() + " is not supported for navigation arguments.");
                        }
                        gVar = new N.g(objG.getClass());
                    }
                } else if (objG instanceof Parcelable) {
                    gVar = new N.e(objG.getClass());
                } else if (objG instanceof Enum) {
                    gVar = new N.c(objG.getClass());
                } else {
                    if (objG instanceof Serializable) {
                        throw new IllegalArgumentException("Object of type " + objG.getClass().getName() + " is not supported for navigation arguments.");
                    }
                    gVar = new N.g(objG.getClass());
                }
            }
        }
        return new r(gVar, z12, objG, z11);
    }

    public final G a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i10) throws XmlPullParserException, IOException {
        int depth;
        TypedArray typedArray;
        Object obj;
        String strB;
        String strB2;
        String strB3;
        int i11 = i10;
        boolean z10 = false;
        String name = xmlResourceParser.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        G gA = this.f14648b.b(name).a();
        Context context = this.f14647a;
        gA.s(context, attributeSet);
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
                int[] iArr = P4.a.f15296b;
                R4.o oVar = gA.f14633b;
                if (zEquals) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
                    kotlin.jvm.internal.l.f(typedArrayObtainAttributes, "obtainAttributes(...)");
                    String string = typedArrayObtainAttributes.getString(z10 ? 1 : 0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    r rVarC = c(typedArrayObtainAttributes, resources, i11);
                    oVar.getClass();
                    oVar.f16918d.put(string, rVarC);
                    Unit unit = Unit.f62964a;
                    typedArrayObtainAttributes.recycle();
                } else if ("deepLink".equals(name2)) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, P4.a.f15297c);
                    kotlin.jvm.internal.l.f(typedArrayObtainAttributes2, "obtainAttributes(...)");
                    String string2 = typedArrayObtainAttributes2.getString(3);
                    String string3 = typedArrayObtainAttributes2.getString(1);
                    String string4 = typedArrayObtainAttributes2.getString(2);
                    if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                        throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                    }
                    if (string2 != null) {
                        String packageName = context.getPackageName();
                        kotlin.jvm.internal.l.f(packageName, "getPackageName(...)");
                        strB = Gj.w.B(string2, "${applicationId}", packageName);
                    } else {
                        strB = null;
                    }
                    if (string3 == null || string3.length() == 0) {
                        strB2 = null;
                    } else {
                        String packageName2 = context.getPackageName();
                        kotlin.jvm.internal.l.f(packageName2, "getPackageName(...)");
                        strB2 = Gj.w.B(string3, "${applicationId}", packageName2);
                        if (strB2.length() <= 0) {
                            throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
                        }
                    }
                    if (string4 != null) {
                        String packageName3 = context.getPackageName();
                        kotlin.jvm.internal.l.f(packageName3, "getPackageName(...)");
                        strB3 = Gj.w.B(string4, "${applicationId}", packageName3);
                    } else {
                        strB3 = null;
                    }
                    E e10 = new E(strB, strB2, strB3);
                    oVar.getClass();
                    ArrayList arrayListJ = Bi.e.j(oVar.f16918d, new R4.n(e10, z10 ? 1 : 0));
                    if (!arrayListJ.isEmpty()) {
                        StringBuilder sbH = C1151a.h("Deep link ", strB, " can't be used to open destination ");
                        sbH.append(oVar.f16915a);
                        sbH.append(".\nFollowing required arguments are missing: ");
                        sbH.append(arrayListJ);
                        throw new IllegalArgumentException(sbH.toString().toString());
                    }
                    oVar.f16917c.add(e10);
                    Unit unit2 = Unit.f62964a;
                    typedArrayObtainAttributes2.recycle();
                } else if ("action".equals(name2)) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P4.a.f15295a, z10 ? 1 : 0, z10 ? 1 : 0);
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(z10 ? 1 : 0, z10 ? 1 : 0);
                    C1807q c1807q = new C1807q(typedArrayObtainStyledAttributes.getResourceId(1, z10 ? 1 : 0));
                    c1807q.f14714b = new L(typedArrayObtainStyledAttributes.getBoolean(4, z10), typedArrayObtainStyledAttributes.getBoolean(10, z10), typedArrayObtainStyledAttributes.getResourceId(7, -1), typedArrayObtainStyledAttributes.getBoolean(8, false), typedArrayObtainStyledAttributes.getBoolean(9, false), typedArrayObtainStyledAttributes.getResourceId(2, -1), typedArrayObtainStyledAttributes.getResourceId(3, -1), typedArrayObtainStyledAttributes.getResourceId(5, -1), typedArrayObtainStyledAttributes.getResourceId(6, -1));
                    Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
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
                                kotlin.jvm.internal.l.f(typedArrayObtainAttributes3, "obtainAttributes(...)");
                                String string5 = typedArrayObtainAttributes3.getString(0);
                                if (string5 == null) {
                                    throw new XmlPullParserException("Arguments must have a name");
                                }
                                r rVarC2 = c(typedArrayObtainAttributes3, resources, i11);
                                boolean z11 = rVarC2.f14718c;
                                if (z11 && z11 && (obj = rVarC2.f14719d) != null) {
                                    rVarC2.f14716a.e(bundleA, string5, obj);
                                }
                                Unit unit3 = Unit.f62964a;
                                typedArrayObtainAttributes3.recycle();
                            }
                            i11 = i10;
                        }
                        typedArrayObtainStyledAttributes = typedArray;
                        i13 = 1;
                    }
                    if (!bundleA.isEmpty()) {
                        c1807q.f14715c = bundleA;
                    }
                    if (gA instanceof C1792b.a) {
                        throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + gA + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                    }
                    if (resourceId == 0) {
                        throw new IllegalArgumentException("Cannot have an action with actionId 0");
                    }
                    gA.f14636e.g(resourceId, c1807q);
                    typedArray.recycle();
                    i11 = i10;
                    depth2 = i14;
                    context = context2;
                    z10 = false;
                } else {
                    Context context3 = context;
                    int i15 = depth2;
                    if ("include".equals(name2) && (gA instanceof H)) {
                        TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, V.f14706c);
                        kotlin.jvm.internal.l.f(typedArrayObtainAttributes4, "obtainAttributes(...)");
                        z10 = false;
                        ((H) gA).f14644g.a(b(typedArrayObtainAttributes4.getResourceId(0, 0)));
                        Unit unit4 = Unit.f62964a;
                        typedArrayObtainAttributes4.recycle();
                    } else {
                        z10 = false;
                        z10 = false;
                        if (gA instanceof H) {
                            ((H) gA).f14644g.a(a(resources, xmlResourceParser, attributeSet, i10));
                        }
                    }
                    i11 = i10;
                    depth2 = i15;
                    context = context3;
                }
                i12 = 1;
            }
        }
        return gA;
    }

    @SuppressLint({"ResourceType"})
    public final H b(int i10) {
        int next;
        Resources resources = this.f14647a.getResources();
        XmlResourceParser xml = resources.getXml(i10);
        kotlin.jvm.internal.l.f(xml, "getXml(...)");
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
        kotlin.jvm.internal.l.d(attributeSetAsAttributeSet);
        G gA = a(resources, xml, attributeSetAsAttributeSet, i10);
        if (gA instanceof H) {
            H h3 = (H) gA;
            xml.close();
            return h3;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
