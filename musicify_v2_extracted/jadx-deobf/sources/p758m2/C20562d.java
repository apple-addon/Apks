package p758m2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.playback.queue.LookupType;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;
import p704j2.C19262a;

/* JADX INFO: renamed from: m2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20562d {

    /* JADX INFO: renamed from: a */
    public final Shader f66692a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f66693b;

    /* JADX INFO: renamed from: c */
    public int f66694c;

    public C20562d(Shader shader, ColorStateList colorStateList, int i10) {
        this.f66692a = shader;
        this.f66693b = colorStateList;
        this.f66694c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C20562d m27107a(int i10, Resources.Theme theme, Resources resources) throws XmlPullParserException, IOException {
        int next;
        float f10;
        float f11;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals(Display.DECORATION_GRADIENT)) {
            if (name.equals("selector")) {
                ColorStateList colorStateListM27106b = C20561c.m27106b(resources, xml, attributeSetAsAttributeSet, theme);
                return new C20562d(null, colorStateListM27106b, colorStateListM27106b.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals(Display.DECORATION_GRADIENT)) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayM27121e = C20567i.m27121e(resources, theme, attributeSetAsAttributeSet, C19262a.f61569d);
        float f12 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null) ? 0.0f : typedArrayM27121e.getFloat(8, 0.0f);
        float f13 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayM27121e.getFloat(9, 0.0f) : 0.0f;
        float f14 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayM27121e.getFloat(10, 0.0f) : 0.0f;
        float f15 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayM27121e.getFloat(11, 0.0f) : 0.0f;
        float f16 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null) ? 0.0f : typedArrayM27121e.getFloat(3, 0.0f);
        float f17 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayM27121e.getFloat(4, 0.0f) : 0.0f;
        int i11 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null) ? 0 : typedArrayM27121e.getInt(2, 0);
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayM27121e.getColor(0, 0) : 0;
        boolean z10 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayM27121e.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayM27121e.getColor(1, 0) : 0;
        int i12 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayM27121e.getInt(6, 0) : 0;
        float f18 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayM27121e.getFloat(5, 0.0f) : 0.0f;
        typedArrayM27121e.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f19 = f18;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f10 = f13;
            if (next2 == 1) {
                f11 = f14;
                break;
            }
            int depth2 = xml.getDepth();
            f11 = f14;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals(LookupType.ITEM)) {
                TypedArray typedArrayM27121e2 = C20567i.m27121e(resources, theme, attributeSetAsAttributeSet, C19262a.f61570e);
                boolean zHasValue = typedArrayM27121e2.hasValue(0);
                boolean zHasValue2 = typedArrayM27121e2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayM27121e2.getColor(0, 0);
                float f20 = typedArrayM27121e2.getFloat(1, 0.0f);
                typedArrayM27121e2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f20));
            }
            f13 = f10;
            f14 = f11;
        }
        C20564f c20564f = arrayList2.size() > 0 ? new C20564f(arrayList2, arrayList) : null;
        if (c20564f == null) {
            c20564f = z10 ? new C20564f(color, color2, color3) : new C20564f(color, color3);
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i12 != 1) {
                    tileMode2 = i12 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f12, f10, f11, f15, (int[]) c20564f.f66706a, (float[]) c20564f.f66707b, tileMode2);
            } else {
                radialGradient = new SweepGradient(f16, f17, (int[]) c20564f.f66706a, (float[]) c20564f.f66707b);
            }
        } else {
            if (f19 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i12 != 1) {
                tileMode = i12 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f16, f17, f19, (int[]) c20564f.f66706a, (float[]) c20564f.f66707b, tileMode);
        }
        return new C20562d(radialGradient, null, 0);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27108b() {
        ColorStateList colorStateList;
        return this.f66692a == null && (colorStateList = this.f66693b) != null && colorStateList.isStateful();
    }
}
