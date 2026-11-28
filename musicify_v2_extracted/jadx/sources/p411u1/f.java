package p411u1;

import F3.m;
import J3.C1330c;
import V0.AbstractC2555v;
import V0.C2556w;
import V0.C2558y;
import V0.i0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import org.xmlpull.v1.XmlPullParserException;
import p025b1.k;
import p025b1.l;
import p025b1.p;
import p042bi.x;
import p047c1.a;
import p047c1.b;
import p253m2.d;
import p253m2.i;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    /* JADX WARN: Code duplicated, block: B:101:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x0332  */
    /* JADX WARN: Code duplicated, block: B:121:0x0337  */
    /* JADX WARN: Code duplicated, block: B:127:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0353  */
    /* JADX WARN: Code duplicated, block: B:130:0x035b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0372 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0374  */
    /* JADX WARN: Code duplicated, block: B:139:0x037c  */
    /* JADX WARN: Code duplicated, block: B:142:0x038e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0391  */
    /* JADX WARN: Code duplicated, block: B:146:0x0397  */
    public static final b.a a(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i10) throws XmlPullParserException, IOException {
        long jC;
        int i11;
        char c10;
        int i12;
        int i13;
        d dVarC;
        int i14;
        Shader shader;
        AbstractC2555v i0Var;
        AbstractC2555v abstractC2555v;
        Shader shader2;
        AbstractC2555v i0Var2;
        int i15;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser2);
        a aVar = new a(xmlResourceParser2);
        TypedArray typedArrayE = i.e(resources, theme, attributeSetAsAttributeSet, b.f36368a);
        aVar.b(typedArrayE.getChangingConfigurations());
        boolean z10 = !i.d(xmlResourceParser2, "autoMirrored") ? false : typedArrayE.getBoolean(5, false);
        aVar.b(typedArrayE.getChangingConfigurations());
        float fA = aVar.a(typedArrayE, "viewportWidth", 7, 0.0f);
        float fA2 = aVar.a(typedArrayE, "viewportHeight", 8, 0.0f);
        if (fA <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fA2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float dimension = typedArrayE.getDimension(3, 0.0f);
        aVar.b(typedArrayE.getChangingConfigurations());
        float dimension2 = typedArrayE.getDimension(2, 0.0f);
        aVar.b(typedArrayE.getChangingConfigurations());
        if (typedArrayE.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            typedArrayE.getValue(1, typedValue);
            if (typedValue.type == 2) {
                jC = C2558y.f23311i;
            } else {
                ColorStateList colorStateListB = i.b(typedArrayE, xmlResourceParser2, theme);
                aVar.b(typedArrayE.getChangingConfigurations());
                jC = colorStateListB != null ? m.c(colorStateListB.getDefaultColor()) : C2558y.f23311i;
            }
        } else {
            jC = C2558y.f23311i;
        }
        int i16 = typedArrayE.getInt(6, -1);
        aVar.b(typedArrayE.getChangingConfigurations());
        if (i16 == -1) {
            i11 = 5;
        } else if (i16 == 3) {
            i11 = 3;
        } else if (i16 == 5) {
            i11 = 5;
        } else if (i16 != 9) {
            switch (i16) {
                case 14:
                    i11 = 13;
                    break;
                case 15:
                    i11 = 14;
                    break;
                case 16:
                    i11 = 12;
                    break;
                default:
                    i11 = 5;
                    break;
            }
        } else {
            i11 = 9;
        }
        float f10 = dimension / resources.getDisplayMetrics().density;
        float f11 = dimension2 / resources.getDisplayMetrics().density;
        typedArrayE.recycle();
        int i17 = 2;
        b1.d.a aVar2 = new b1.d.a(null, f10, f11, fA, fA2, jC, i11, z10, 1);
        int i18 = 0;
        for (int i19 = 3; xmlResourceParser2.getEventType() != 1 && (xmlResourceParser2.getDepth() >= 1 || xmlResourceParser2.getEventType() != i19); i19 = 3) {
            XmlResourceParser xmlResourceParser3 = aVar.f36365a;
            int eventType = xmlResourceParser3.getEventType();
            ArrayList<b1.d.a.C0415a> arrayList = aVar2.f34839i;
            if (eventType != i17) {
                if (eventType == i19 && "group".equals(xmlResourceParser3.getName())) {
                    int i20 = 1;
                    int i21 = i18 + 1;
                    int i22 = 0;
                    while (i22 < i21) {
                        if (aVar2.f34841k) {
                            p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        b1.d.a.C0415a c0415aRemove = arrayList.remove(arrayList.size() - i20);
                        ((b1.d.a.C0415a) C1330c.b(i20, arrayList)).f34851j.add(new k(c0415aRemove.f34842a, c0415aRemove.f34843b, c0415aRemove.f34844c, c0415aRemove.f34845d, c0415aRemove.f34846e, c0415aRemove.f34847f, c0415aRemove.f34848g, c0415aRemove.f34849h, c0415aRemove.f34850i, c0415aRemove.f34851j));
                        i22++;
                        i20 = 1;
                    }
                    i18 = 0;
                    c10 = 7;
                }
                xmlResourceParser.next();
                xmlResourceParser2 = xmlResourceParser;
                i17 = 2;
            } else {
                String name = xmlResourceParser3.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    List listD = x.f36258a;
                    Ji.d dVar = aVar.f36367c;
                    if (iHashCode == -1649314686) {
                        c10 = 7;
                        if (name.equals("clip-path")) {
                            TypedArray typedArrayE2 = i.e(resources, theme, attributeSetAsAttributeSet, b.f36371d);
                            aVar.b(typedArrayE2.getChangingConfigurations());
                            String string = typedArrayE2.getString(0);
                            aVar.b(typedArrayE2.getChangingConfigurations());
                            String str = string == null ? "" : string;
                            String string2 = typedArrayE2.getString(1);
                            aVar.b(typedArrayE2.getChangingConfigurations());
                            if (string2 == null) {
                                int i23 = l.f34960a;
                            } else {
                                listD = Ji.d.d(dVar, string2);
                            }
                            List list = listD;
                            typedArrayE2.recycle();
                            if (aVar2.f34841k) {
                                p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            arrayList.add(new b1.d.a.C0415a(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list, 512));
                            i18++;
                        }
                    } else if (iHashCode != 3433509) {
                        if (iHashCode == 98629247 && name.equals("group")) {
                            TypedArray typedArrayE3 = i.e(resources, theme, attributeSetAsAttributeSet, b.f36369b);
                            aVar.b(typedArrayE3.getChangingConfigurations());
                            float fA3 = aVar.a(typedArrayE3, "rotation", 5, 0.0f);
                            float f12 = typedArrayE3.getFloat(1, 0.0f);
                            aVar.b(typedArrayE3.getChangingConfigurations());
                            float f13 = typedArrayE3.getFloat(2, 0.0f);
                            aVar.b(typedArrayE3.getChangingConfigurations());
                            float fA4 = aVar.a(typedArrayE3, "scaleX", 3, 1.0f);
                            float fA5 = aVar.a(typedArrayE3, "scaleY", 4, 1.0f);
                            float fA6 = aVar.a(typedArrayE3, "translateX", 6, 0.0f);
                            float fA7 = aVar.a(typedArrayE3, "translateY", 7, 0.0f);
                            String string3 = typedArrayE3.getString(0);
                            aVar.b(typedArrayE3.getChangingConfigurations());
                            String str2 = string3 == null ? "" : string3;
                            typedArrayE3.recycle();
                            int i24 = l.f34960a;
                            if (aVar2.f34841k) {
                                p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            arrayList.add(new b1.d.a.C0415a(str2, fA3, f12, f13, fA4, fA5, fA6, fA7, listD, 512));
                        }
                    } else if (name.equals("path")) {
                        TypedArray typedArrayE4 = i.e(resources, theme, attributeSetAsAttributeSet, b.f36370c);
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                            throw new IllegalArgumentException("No path data available");
                        }
                        String string4 = typedArrayE4.getString(0);
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        String str3 = string4 == null ? "" : string4;
                        String string5 = typedArrayE4.getString(2);
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        if (string5 == null) {
                            int i25 = l.f34960a;
                        } else {
                            listD = Ji.d.d(dVar, string5);
                        }
                        List list2 = listD;
                        d dVarC2 = i.c(typedArrayE4, xmlResourceParser3, theme, "fillColor", 1);
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        float fA8 = aVar.a(typedArrayE4, "fillAlpha", 12, 1.0f);
                        int i26 = !i.d(xmlResourceParser3, "strokeLineCap") ? -1 : typedArrayE4.getInt(8, -1);
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        if (i26 == 0) {
                            i12 = 0;
                        } else if (i26 == 1) {
                            i12 = 1;
                        } else if (i26 != 2) {
                            i12 = 0;
                        } else {
                            i12 = 2;
                        }
                        int i27 = !i.d(xmlResourceParser3, "strokeLineJoin") ? -1 : typedArrayE4.getInt(9, -1);
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        if (i27 != 0) {
                            if (i27 == 1) {
                                i13 = 1;
                            } else if (i27 == 2) {
                                i13 = 2;
                            }
                            float fA9 = aVar.a(typedArrayE4, "strokeMiterLimit", 10, 4.0f);
                            dVarC = i.c(typedArrayE4, xmlResourceParser3, theme, "strokeColor", 3);
                            aVar.b(typedArrayE4.getChangingConfigurations());
                            float fA10 = aVar.a(typedArrayE4, "strokeAlpha", 11, 1.0f);
                            float fA11 = aVar.a(typedArrayE4, "strokeWidth", 4, 1.0f);
                            float fA12 = aVar.a(typedArrayE4, "trimPathEnd", 6, 1.0f);
                            c10 = 7;
                            float fA13 = aVar.a(typedArrayE4, "trimPathOffset", 7, 0.0f);
                            float fA14 = aVar.a(typedArrayE4, "trimPathStart", 5, 0.0f);
                            if (i.d(xmlResourceParser3, "fillType")) {
                                i14 = typedArrayE4.getInt(13, 0);
                            } else {
                                i14 = 0;
                            }
                            aVar.b(typedArrayE4.getChangingConfigurations());
                            typedArrayE4.recycle();
                            shader = dVarC2.f65041a;
                            if (shader != null && dVarC2.f65043c == 0) {
                                abstractC2555v = null;
                            } else {
                                if (shader != null) {
                                    i0Var = new C2556w(shader);
                                } else {
                                    i0Var = new i0(m.c(dVarC2.f65043c));
                                }
                                abstractC2555v = i0Var;
                            }
                            shader2 = dVarC.f65041a;
                            if (shader2 == null && dVarC.f65043c == 0) {
                                i0Var2 = null;
                            } else if (shader2 != null) {
                                i0Var2 = new C2556w(shader2);
                            } else {
                                i0Var2 = new i0(m.c(dVarC.f65043c));
                            }
                            if (i14 == 0) {
                                i15 = 0;
                            } else {
                                i15 = 1;
                            }
                            if (aVar2.f34841k) {
                                p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            ((b1.d.a.C0415a) C1330c.b(1, arrayList)).f34851j.add(new p(str3, list2, i15, abstractC2555v, fA8, i0Var2, fA10, fA11, i12, i13, fA9, fA14, fA12, fA13));
                        }
                        i13 = 0;
                        float fA15 = aVar.a(typedArrayE4, "strokeMiterLimit", 10, 4.0f);
                        dVarC = i.c(typedArrayE4, xmlResourceParser3, theme, "strokeColor", 3);
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        float fA16 = aVar.a(typedArrayE4, "strokeAlpha", 11, 1.0f);
                        float fA17 = aVar.a(typedArrayE4, "strokeWidth", 4, 1.0f);
                        float fA18 = aVar.a(typedArrayE4, "trimPathEnd", 6, 1.0f);
                        c10 = 7;
                        float fA19 = aVar.a(typedArrayE4, "trimPathOffset", 7, 0.0f);
                        float fA110 = aVar.a(typedArrayE4, "trimPathStart", 5, 0.0f);
                        if (i.d(xmlResourceParser3, "fillType")) {
                            i14 = 0;
                        } else {
                            i14 = typedArrayE4.getInt(13, 0);
                        }
                        aVar.b(typedArrayE4.getChangingConfigurations());
                        typedArrayE4.recycle();
                        shader = dVarC2.f65041a;
                        if (shader != null) {
                            if (shader != null) {
                                i0Var = new C2556w(shader);
                            } else {
                                i0Var = new i0(m.c(dVarC2.f65043c));
                            }
                            abstractC2555v = i0Var;
                        } else {
                            abstractC2555v = null;
                        }
                        shader2 = dVarC.f65041a;
                        if (shader2 == null) {
                            i0Var2 = null;
                        } else if (shader2 != null) {
                            i0Var2 = new C2556w(shader2);
                        } else {
                            i0Var2 = new i0(m.c(dVarC.f65043c));
                        }
                        if (i14 == 0) {
                            i15 = 0;
                        } else {
                            i15 = 1;
                        }
                        if (aVar2.f34841k) {
                            p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        ((b1.d.a.C0415a) C1330c.b(1, arrayList)).f34851j.add(new p(str3, list2, i15, abstractC2555v, fA8, i0Var2, fA16, fA17, i12, i13, fA15, fA110, fA18, fA19));
                    }
                }
                xmlResourceParser.next();
                xmlResourceParser2 = xmlResourceParser;
                i17 = 2;
            }
            c10 = 7;
            xmlResourceParser.next();
            xmlResourceParser2 = xmlResourceParser;
            i17 = 2;
        }
        return new b.a(aVar2.b(), i10 | aVar.f36366b);
    }

    public static final p025b1.d b(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        Resources resources = (Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c);
        Resources.Theme theme = context.getTheme();
        boolean zO = ((((i11 & 112) ^ 48) > 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.O(resources) | interfaceC6988n.O(theme) | interfaceC6988n.O(resources.getConfiguration());
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            TypedValue typedValue = new TypedValue();
            resources.getValue(i10, typedValue, true);
            XmlResourceParser xml = resources.getXml(i10);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            Unit unit = Unit.f62964a;
            objA = a(theme, resources, xml, typedValue.changingConfigurations).f76392a;
            interfaceC6988n.t(objA);
        }
        return (p025b1.d) objA;
    }
}
