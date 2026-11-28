package p888u1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10085x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import org.xmlpull.v1.XmlPullParserException;
import p112F3.C1255m;
import p195J3.C2491c;
import p210Ji.C2932d;
import p438V0.AbstractC7014v;
import p438V0.C6997i0;
import p438V0.C7015w;
import p438V0.C7017y;
import p559b1.C9743d;
import p559b1.C9750k;
import p559b1.C9751l;
import p559b1.C9755p;
import p572c1.C10105a;
import p572c1.C10106b;
import p741l1.C20115a;
import p758m2.C20562d;
import p758m2.C20567i;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: u1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23401f {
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
    /* JADX INFO: renamed from: a */
    public static final C23397b.a m29693a(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i10) throws XmlPullParserException, IOException {
        long jM2189c;
        int i11;
        char c10;
        int i12;
        int i13;
        C20562d c20562dM27119c;
        int i14;
        Shader shader;
        AbstractC7014v c6997i0;
        AbstractC7014v abstractC7014v;
        Shader shader2;
        AbstractC7014v c6997i1;
        int i15;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser2);
        C10105a c10105a = new C10105a(xmlResourceParser2);
        TypedArray typedArrayM27121e = C20567i.m27121e(resources, theme, attributeSetAsAttributeSet, C10106b.f36932a);
        c10105a.m14493b(typedArrayM27121e.getChangingConfigurations());
        boolean z10 = !C20567i.m27120d(xmlResourceParser2, "autoMirrored") ? false : typedArrayM27121e.getBoolean(5, false);
        c10105a.m14493b(typedArrayM27121e.getChangingConfigurations());
        float fM14492a = c10105a.m14492a(typedArrayM27121e, "viewportWidth", 7, 0.0f);
        float fM14492a2 = c10105a.m14492a(typedArrayM27121e, "viewportHeight", 8, 0.0f);
        if (fM14492a <= 0.0f) {
            throw new XmlPullParserException(typedArrayM27121e.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fM14492a2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM27121e.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float dimension = typedArrayM27121e.getDimension(3, 0.0f);
        c10105a.m14493b(typedArrayM27121e.getChangingConfigurations());
        float dimension2 = typedArrayM27121e.getDimension(2, 0.0f);
        c10105a.m14493b(typedArrayM27121e.getChangingConfigurations());
        if (typedArrayM27121e.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            typedArrayM27121e.getValue(1, typedValue);
            if (typedValue.type == 2) {
                jM2189c = C7017y.f23612i;
            } else {
                ColorStateList colorStateListM27118b = C20567i.m27118b(typedArrayM27121e, xmlResourceParser2, theme);
                c10105a.m14493b(typedArrayM27121e.getChangingConfigurations());
                jM2189c = colorStateListM27118b != null ? C1255m.m2189c(colorStateListM27118b.getDefaultColor()) : C7017y.f23612i;
            }
        } else {
            jM2189c = C7017y.f23612i;
        }
        int i16 = typedArrayM27121e.getInt(6, -1);
        c10105a.m14493b(typedArrayM27121e.getChangingConfigurations());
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
        typedArrayM27121e.recycle();
        int i17 = 2;
        C9743d.a aVar = new C9743d.a(null, f10, f11, fM14492a, fM14492a2, jM2189c, i11, z10, 1);
        int i18 = 0;
        for (int i19 = 3; xmlResourceParser2.getEventType() != 1 && (xmlResourceParser2.getDepth() >= 1 || xmlResourceParser2.getEventType() != i19); i19 = 3) {
            XmlResourceParser xmlResourceParser3 = c10105a.f36929a;
            int eventType = xmlResourceParser3.getEventType();
            ArrayList<C9743d.a.C26119a> arrayList = aVar.f35379i;
            if (eventType != i17) {
                if (eventType == i19 && "group".equals(xmlResourceParser3.getName())) {
                    int i20 = 1;
                    int i21 = i18 + 1;
                    int i22 = 0;
                    while (i22 < i21) {
                        if (aVar.f35381k) {
                            C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        C9743d.a.C26119a c26119aRemove = arrayList.remove(arrayList.size() - i20);
                        ((C9743d.a.C26119a) C2491c.m3973b(i20, arrayList)).f35391j.add(new C9750k(c26119aRemove.f35382a, c26119aRemove.f35383b, c26119aRemove.f35384c, c26119aRemove.f35385d, c26119aRemove.f35386e, c26119aRemove.f35387f, c26119aRemove.f35388g, c26119aRemove.f35389h, c26119aRemove.f35390i, c26119aRemove.f35391j));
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
                    List listM4752d = C10085x.f36819a;
                    C2932d c2932d = c10105a.f36931c;
                    if (iHashCode == -1649314686) {
                        c10 = 7;
                        if (name.equals("clip-path")) {
                            TypedArray typedArrayM27121e2 = C20567i.m27121e(resources, theme, attributeSetAsAttributeSet, C10106b.f36935d);
                            c10105a.m14493b(typedArrayM27121e2.getChangingConfigurations());
                            String string = typedArrayM27121e2.getString(0);
                            c10105a.m14493b(typedArrayM27121e2.getChangingConfigurations());
                            String str = string == null ? "" : string;
                            String string2 = typedArrayM27121e2.getString(1);
                            c10105a.m14493b(typedArrayM27121e2.getChangingConfigurations());
                            if (string2 == null) {
                                int i23 = C9751l.f35502a;
                            } else {
                                listM4752d = C2932d.m4752d(c2932d, string2);
                            }
                            List list = listM4752d;
                            typedArrayM27121e2.recycle();
                            if (aVar.f35381k) {
                                C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            arrayList.add(new C9743d.a.C26119a(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list, 512));
                            i18++;
                        }
                    } else if (iHashCode != 3433509) {
                        if (iHashCode == 98629247 && name.equals("group")) {
                            TypedArray typedArrayM27121e3 = C20567i.m27121e(resources, theme, attributeSetAsAttributeSet, C10106b.f36933b);
                            c10105a.m14493b(typedArrayM27121e3.getChangingConfigurations());
                            float fM14492a3 = c10105a.m14492a(typedArrayM27121e3, "rotation", 5, 0.0f);
                            float f12 = typedArrayM27121e3.getFloat(1, 0.0f);
                            c10105a.m14493b(typedArrayM27121e3.getChangingConfigurations());
                            float f13 = typedArrayM27121e3.getFloat(2, 0.0f);
                            c10105a.m14493b(typedArrayM27121e3.getChangingConfigurations());
                            float fM14492a4 = c10105a.m14492a(typedArrayM27121e3, "scaleX", 3, 1.0f);
                            float fM14492a5 = c10105a.m14492a(typedArrayM27121e3, "scaleY", 4, 1.0f);
                            float fM14492a6 = c10105a.m14492a(typedArrayM27121e3, "translateX", 6, 0.0f);
                            float fM14492a7 = c10105a.m14492a(typedArrayM27121e3, "translateY", 7, 0.0f);
                            String string3 = typedArrayM27121e3.getString(0);
                            c10105a.m14493b(typedArrayM27121e3.getChangingConfigurations());
                            String str2 = string3 == null ? "" : string3;
                            typedArrayM27121e3.recycle();
                            int i24 = C9751l.f35502a;
                            if (aVar.f35381k) {
                                C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            arrayList.add(new C9743d.a.C26119a(str2, fM14492a3, f12, f13, fM14492a4, fM14492a5, fM14492a6, fM14492a7, listM4752d, 512));
                        }
                    } else if (name.equals("path")) {
                        TypedArray typedArrayM27121e4 = C20567i.m27121e(resources, theme, attributeSetAsAttributeSet, C10106b.f36934c);
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                            throw new IllegalArgumentException("No path data available");
                        }
                        String string4 = typedArrayM27121e4.getString(0);
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        String str3 = string4 == null ? "" : string4;
                        String string5 = typedArrayM27121e4.getString(2);
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        if (string5 == null) {
                            int i25 = C9751l.f35502a;
                        } else {
                            listM4752d = C2932d.m4752d(c2932d, string5);
                        }
                        List list2 = listM4752d;
                        C20562d c20562dM27119c2 = C20567i.m27119c(typedArrayM27121e4, xmlResourceParser3, theme, "fillColor", 1);
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        float fM14492a8 = c10105a.m14492a(typedArrayM27121e4, "fillAlpha", 12, 1.0f);
                        int i26 = !C20567i.m27120d(xmlResourceParser3, "strokeLineCap") ? -1 : typedArrayM27121e4.getInt(8, -1);
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        if (i26 == 0) {
                            i12 = 0;
                        } else if (i26 == 1) {
                            i12 = 1;
                        } else if (i26 != 2) {
                            i12 = 0;
                        } else {
                            i12 = 2;
                        }
                        int i27 = !C20567i.m27120d(xmlResourceParser3, "strokeLineJoin") ? -1 : typedArrayM27121e4.getInt(9, -1);
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        if (i27 != 0) {
                            if (i27 == 1) {
                                i13 = 1;
                            } else if (i27 == 2) {
                                i13 = 2;
                            }
                            float fM14492a9 = c10105a.m14492a(typedArrayM27121e4, "strokeMiterLimit", 10, 4.0f);
                            c20562dM27119c = C20567i.m27119c(typedArrayM27121e4, xmlResourceParser3, theme, "strokeColor", 3);
                            c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                            float fM14492a10 = c10105a.m14492a(typedArrayM27121e4, "strokeAlpha", 11, 1.0f);
                            float fM14492a11 = c10105a.m14492a(typedArrayM27121e4, "strokeWidth", 4, 1.0f);
                            float fM14492a12 = c10105a.m14492a(typedArrayM27121e4, "trimPathEnd", 6, 1.0f);
                            c10 = 7;
                            float fM14492a13 = c10105a.m14492a(typedArrayM27121e4, "trimPathOffset", 7, 0.0f);
                            float fM14492a14 = c10105a.m14492a(typedArrayM27121e4, "trimPathStart", 5, 0.0f);
                            if (C20567i.m27120d(xmlResourceParser3, "fillType")) {
                                i14 = typedArrayM27121e4.getInt(13, 0);
                            } else {
                                i14 = 0;
                            }
                            c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                            typedArrayM27121e4.recycle();
                            shader = c20562dM27119c2.f66692a;
                            if (shader != null && c20562dM27119c2.f66694c == 0) {
                                abstractC7014v = null;
                            } else {
                                if (shader != null) {
                                    c6997i0 = new C7015w(shader);
                                } else {
                                    c6997i0 = new C6997i0(C1255m.m2189c(c20562dM27119c2.f66694c));
                                }
                                abstractC7014v = c6997i0;
                            }
                            shader2 = c20562dM27119c.f66692a;
                            if (shader2 == null && c20562dM27119c.f66694c == 0) {
                                c6997i1 = null;
                            } else if (shader2 != null) {
                                c6997i1 = new C7015w(shader2);
                            } else {
                                c6997i1 = new C6997i0(C1255m.m2189c(c20562dM27119c.f66694c));
                            }
                            if (i14 == 0) {
                                i15 = 0;
                            } else {
                                i15 = 1;
                            }
                            if (aVar.f35381k) {
                                C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            ((C9743d.a.C26119a) C2491c.m3973b(1, arrayList)).f35391j.add(new C9755p(str3, list2, i15, abstractC7014v, fM14492a8, c6997i1, fM14492a10, fM14492a11, i12, i13, fM14492a9, fM14492a14, fM14492a12, fM14492a13));
                        }
                        i13 = 0;
                        float fM14492a15 = c10105a.m14492a(typedArrayM27121e4, "strokeMiterLimit", 10, 4.0f);
                        c20562dM27119c = C20567i.m27119c(typedArrayM27121e4, xmlResourceParser3, theme, "strokeColor", 3);
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        float fM14492a16 = c10105a.m14492a(typedArrayM27121e4, "strokeAlpha", 11, 1.0f);
                        float fM14492a17 = c10105a.m14492a(typedArrayM27121e4, "strokeWidth", 4, 1.0f);
                        float fM14492a18 = c10105a.m14492a(typedArrayM27121e4, "trimPathEnd", 6, 1.0f);
                        c10 = 7;
                        float fM14492a19 = c10105a.m14492a(typedArrayM27121e4, "trimPathOffset", 7, 0.0f);
                        float fM14492a110 = c10105a.m14492a(typedArrayM27121e4, "trimPathStart", 5, 0.0f);
                        if (C20567i.m27120d(xmlResourceParser3, "fillType")) {
                            i14 = 0;
                        } else {
                            i14 = typedArrayM27121e4.getInt(13, 0);
                        }
                        c10105a.m14493b(typedArrayM27121e4.getChangingConfigurations());
                        typedArrayM27121e4.recycle();
                        shader = c20562dM27119c2.f66692a;
                        if (shader != null) {
                            if (shader != null) {
                                c6997i0 = new C7015w(shader);
                            } else {
                                c6997i0 = new C6997i0(C1255m.m2189c(c20562dM27119c2.f66694c));
                            }
                            abstractC7014v = c6997i0;
                        } else {
                            abstractC7014v = null;
                        }
                        shader2 = c20562dM27119c.f66692a;
                        if (shader2 == null) {
                            c6997i1 = null;
                        } else if (shader2 != null) {
                            c6997i1 = new C7015w(shader2);
                        } else {
                            c6997i1 = new C6997i0(C1255m.m2189c(c20562dM27119c.f66694c));
                        }
                        if (i14 == 0) {
                            i15 = 0;
                        } else {
                            i15 = 1;
                        }
                        if (aVar.f35381k) {
                            C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        ((C9743d.a.C26119a) C2491c.m3973b(1, arrayList)).f35391j.add(new C9755p(str3, list2, i15, abstractC7014v, fM14492a8, c6997i1, fM14492a16, fM14492a17, i12, i13, fM14492a15, fM14492a110, fM14492a18, fM14492a19));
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
        return new C23397b.a(aVar.m14050b(), i10 | c10105a.f36930b);
    }

    /* JADX INFO: renamed from: b */
    public static final C9743d m29694b(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        Resources resources = (Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
        Resources.Theme theme = context.getTheme();
        boolean zMo31809O = ((((i11 & 112) ^ 48) > 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31809O(resources) | interfaceC25604n.mo31809O(theme) | interfaceC25604n.mo31809O(resources.getConfiguration());
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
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
            Unit unit = Unit.f64582a;
            objMo31795A = m29693a(theme, resources, xml, typedValue.changingConfigurations).f78138a;
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (C9743d) objMo31795A;
    }
}
