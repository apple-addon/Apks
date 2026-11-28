package com.apple.android.music.utils;

import ai.C8535l;
import ai.C8543t;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.graphics.fonts.FontVariationAxis;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import bi.C10056H;
import bi.C10076o;
import bi.C10077p;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.flexbox.FlexboxLayout;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1318a;
import p118F9.C1364j;
import p170I.C2050E0;
import p170I.C2084W;
import p195J3.C2501h;
import p195J3.C2514n0;
import p212K.C3023k0;
import p279N5.C3865U;
import p295O1.C4302p;
import p346Qa.C4775a;
import p346Qa.C4776b;
import p388Sa.C5764A;
import p388Sa.C5765B;
import p389Sb.C6031d3;
import p389Sb.C6164w;
import p452Ve.RunnableC7206p;
import p624eh.EnumC18304a;
import p624eh.EnumC18305b;
import p646fh.C18471b;
import p656g8.C18688a;
import p678hh.C18960a;
import p701j.C19253a;
import p803oi.InterfaceC21222a;
import p837qi.C22829a;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: renamed from: com.apple.android.music.utils.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15566i1 extends C15557f1 {

    /* JADX INFO: renamed from: b */
    public static final C15566i1 f52682b = new C15566i1();

    /* JADX INFO: renamed from: c */
    public static final Map<a, Typeface> f52683c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap<Integer, Font> f52684d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    public static final C6031d3 f52685e = new C6031d3(2);

    /* JADX INFO: renamed from: f */
    public static final C8543t f52686f = C8535l.m11031b(new C4775a(3));

    /* JADX INFO: renamed from: g */
    public static final C8543t f52687g = C8535l.m11031b(new C4776b(4));

    /* JADX INFO: renamed from: h */
    public static final C8543t f52688h = C8535l.m11031b(new C3865U(5));

    /* JADX INFO: renamed from: i */
    public static final C8543t f52689i = C8535l.m11031b(new C5764A(2));

    /* JADX INFO: renamed from: j */
    public static final C8543t f52690j = C8535l.m11031b(new C5765B(3));

    /* JADX INFO: renamed from: k */
    public static final C8543t f52691k = C8535l.m11031b(new C1318a(3));

    /* JADX INFO: renamed from: l */
    public static final FontStyle[] f52692l;

    /* JADX INFO: renamed from: m */
    public static final Object f52693m;

    /* JADX INFO: renamed from: com.apple.android.music.utils.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f52694a;

        /* JADX INFO: renamed from: b */
        public final int f52695b;

        /* JADX INFO: renamed from: c */
        public final boolean f52696c;

        /* JADX INFO: renamed from: d */
        public final boolean f52697d;

        public a(int i10, int i11, boolean z10, boolean z11) {
            this.f52694a = i10;
            this.f52695b = i11;
            this.f52696c = z10;
            this.f52697d = z11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f52694a == aVar.f52694a && this.f52695b == aVar.f52695b && this.f52696c == aVar.f52696c && this.f52697d == aVar.f52697d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f52697d) + C1364j.m2296b(C2084W.m3470a(this.f52695b, Integer.hashCode(this.f52694a) * 31, 31), 31, this.f52696c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FontKey(weight=");
            sb2.append(this.f52694a);
            sb2.append(", opticalSize=");
            sb2.append(this.f52695b);
            sb2.append(", isRounded=");
            sb2.append(this.f52696c);
            sb2.append(", isNastaliqForArabic=");
            return C2501h.m3991b(sb2, this.f52697d, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView f52698a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f52699b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f52700c;

        public b(TextureView textureView, float f10, float f11) {
            this.f52698a = textureView;
            this.f52699b = f10;
            this.f52700c = f11;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            Matrix matrix = new Matrix();
            float f10 = this.f52699b;
            float f11 = this.f52700c;
            TextureView textureView = this.f52698a;
            if (f10 > f11) {
                matrix.setScale(f10 / f11, 1.0f, textureView.getWidth() / 2.0f, textureView.getHeight() / 2.0f);
            } else if (f10 < f11) {
                matrix.setScale(1.0f, f11 / f10, textureView.getWidth() / 2.0f, textureView.getHeight() / 2.0f);
            } else {
                matrix.setScale(1.0f, 1.0f, textureView.getWidth() / 2.0f, textureView.getHeight() / 2.0f);
            }
            textureView.setTransform(matrix);
            textureView.invalidate();
            C15566i1 c15566i1 = C15566i1.f52682b;
            textureView.getWidth();
            textureView.getHeight();
        }
    }

    static {
        FontStyle[] fontStyleArr = {new FontStyle(C13449BR.sidePadding, 0)};
        f52692l = fontStyleArr;
        f52693m = C10056H.m14324s(new Pair(Integer.valueOf(C13449BR.sidePadding), fontStyleArr[0]), new Pair(510, new FontStyle(500, 0)), new Pair(590, new FontStyle(EnumC15503K.SMALLEST_WIDTH_TABLET, 0)), new Pair(700, new FontStyle(700, 0)), new Pair(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), new FontStyle(900, 0)));
    }

    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: A */
    public static final float m19445A(Context context, AttributeSet attributeSet, C18688a c18688a, Float f10, boolean z10) {
        boolean z11;
        float fM19399c;
        NavigableMap navigableMap;
        Float fValueOf;
        C19981l.m26525g(context, "context");
        if (!z10) {
            return 0.0f;
        }
        int integer = context.getResources().getInteger(R.integer.font_style_normal);
        int integer2 = context.getResources().getInteger(R.integer.font_style_tight);
        int integer3 = context.getResources().getInteger(R.integer.font_style_loose);
        int integer4 = context.getResources().getInteger(R.integer.font_style_heavy);
        Integer numValueOf = null;
        if (attributeSet == null && c18688a == null) {
            z11 = false;
        } else {
            numValueOf = attributeSet != null ? Integer.valueOf(attributeSet.getStyleAttribute()) : null;
            int[] iArr = {R.attr.fontStyle, android.R.attr.fontStyle, R.attr.rounded};
            TypedArray typedArrayObtainStyledAttributes = (numValueOf == null || numValueOf.intValue() == 0) ? context.obtainStyledAttributes(attributeSet, iArr) : context.obtainStyledAttributes(numValueOf.intValue(), iArr);
            C19981l.m26522d(typedArrayObtainStyledAttributes);
            int i10 = typedArrayObtainStyledAttributes.getInt(0, -1);
            Integer numValueOf2 = Integer.valueOf(i10);
            if (i10 == -1) {
                numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, integer));
            }
            z11 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
            numValueOf = c18688a != null ? Integer.valueOf(c18688a.f60223f) : numValueOf2;
            if (c18688a != null) {
                z11 = c18688a.f60220c;
            }
        }
        if (c18688a != null) {
            fM19399c = C4302p.m6500c(c18688a.f60219b);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C19253a.f61536y);
            C19981l.m26524f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            float dimension = typedArrayObtainStyledAttributes2.getDimension(0, f10 != null ? f10.floatValue() : new TextView(context).getTextSize());
            typedArrayObtainStyledAttributes2.recycle();
            fM19399c = C15557f1.m19399c(dimension, context);
        }
        int iM29134b = C22829a.m29134b(fM19399c);
        C15566i1 c15566i1 = f52682b;
        if (numValueOf == null || numValueOf.intValue() != integer2) {
            C8543t c8543t = f52689i;
            if (numValueOf == null || numValueOf.intValue() != integer3) {
                C8543t c8543t2 = f52686f;
                if (numValueOf != null && numValueOf.intValue() == integer4) {
                    if (z11) {
                        c15566i1.getClass();
                        navigableMap = (NavigableMap) f52691k.getValue();
                    } else {
                        c15566i1.getClass();
                        navigableMap = (NavigableMap) c8543t2.getValue();
                    }
                } else if (z11) {
                    c15566i1.getClass();
                    navigableMap = (NavigableMap) c8543t.getValue();
                } else {
                    c15566i1.getClass();
                    navigableMap = (NavigableMap) c8543t2.getValue();
                }
            } else if (z11) {
                c15566i1.getClass();
                navigableMap = (NavigableMap) c8543t.getValue();
            } else {
                c15566i1.getClass();
                navigableMap = (NavigableMap) f52688h.getValue();
            }
        } else if (z11) {
            c15566i1.getClass();
            navigableMap = (NavigableMap) f52690j.getValue();
        } else {
            c15566i1.getClass();
            navigableMap = (NavigableMap) f52687g.getValue();
        }
        if (navigableMap.containsKey(Integer.valueOf(iM29134b))) {
            fValueOf = (Float) navigableMap.get(Integer.valueOf(iM29134b));
        } else if (((Number) navigableMap.firstKey()).intValue() > iM29134b) {
            Object objFirstKey = navigableMap.firstKey();
            Objects.toString(objFirstKey);
            fValueOf = (Float) navigableMap.get(navigableMap.firstKey());
        } else if (((Number) navigableMap.lastKey()).intValue() < iM29134b) {
            Object objLastKey = navigableMap.lastKey();
            Objects.toString(objLastKey);
            fValueOf = (Float) navigableMap.get(navigableMap.lastKey());
        } else {
            Integer num = (Integer) navigableMap.floorKey(Integer.valueOf(iM29134b));
            Integer num2 = (Integer) navigableMap.ceilingKey(Integer.valueOf(iM29134b));
            if (num == null || num2 == null) {
                throw new IllegalStateException(("getSfLetterSpacing(): textSize (" + iM29134b + ") is not within a defined range: [" + num + " .. " + num2 + "]. This should never happen!").toString());
            }
            Float f11 = (Float) navigableMap.get(num);
            Float f12 = (Float) navigableMap.get(num2);
            if (f11 == null || f12 == null) {
                throw new IllegalStateException(("getSfLetterSpacing(): unable to find values within sLetterSpacingMap: " + num + " -> " + f11 + "    " + num2 + " -> " + f12 + ". This should never happen!").toString());
            }
            float fFloatValue = (f12.floatValue() - f11.floatValue()) / (num2.intValue() - num.intValue());
            fValueOf = Float.valueOf((fFloatValue * iM29134b) + (f11.floatValue() - (num.intValue() * fFloatValue)));
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        throw new IllegalStateException("getSfLetterSpacing(): calculated letter spacing is null. This should never happen!");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, java.util.Map] */
    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: B */
    public static Typeface m19446B(Context context, AttributeSet attributeSet, C18688a c18688a, InterfaceC21222a interfaceC21222a) {
        Typeface font;
        boolean z10;
        int weight;
        C19981l.m26525g(context, "context");
        FontFamily fontFamilyBuild = null;
        if (c18688a != null) {
            font = context.getResources().getFont(c18688a.f60218a);
            z10 = c18688a.f60220c;
        } else if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            int[] iArr = {R.attr.fontFamily, android.R.attr.fontFamily, R.attr.rounded};
            TypedArray typedArrayObtainStyledAttributes = styleAttribute != 0 ? context.obtainStyledAttributes(styleAttribute, iArr) : context.obtainStyledAttributes(attributeSet, iArr);
            C19981l.m26522d(typedArrayObtainStyledAttributes);
            font = typedArrayObtainStyledAttributes.getFont(0);
            if (font == null) {
                font = typedArrayObtainStyledAttributes.getFont(1);
            }
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
            z10 = z11;
        } else {
            font = null;
            z10 = false;
        }
        if (font != null) {
            weight = font.getWeight();
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.id});
            C19981l.m26524f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                context.getResources().getResourceName(resourceId);
            }
            weight = C13449BR.sidePadding;
        }
        int iIntValue = ((Number) interfaceC21222a.invoke()).intValue();
        boolean z12 = context.getResources().getBoolean(R.bool.is_nastaliq_script);
        a aVar = new a(weight, iIntValue, z10, z12);
        Map<a, Typeface> map = f52683c;
        if (map.containsKey(aVar)) {
            return map.get(aVar);
        }
        FontVariationAxis[] fontVariationAxisArr = {new FontVariationAxis("wght", weight), new FontVariationAxis("opsz", iIntValue)};
        try {
            FontFamily fontFamilyBuild2 = new FontFamily.Builder(m19452t(context, z10 ? R.font.sf_pro_rounded_android_ui : R.font.sf_pro_android_ui, fontVariationAxisArr, weight)).build();
            C19981l.m26524f(fontFamilyBuild2, "build(...)");
            ArrayList arrayListM14392v = C10076o.m14392v(Integer.valueOf(z10 ? R.font.sf_armenian_rounded : R.font.sf_armenian), Integer.valueOf(z10 ? R.font.sf_georgian_rounded : R.font.sf_georgian), Integer.valueOf(z10 ? R.font.sf_hebrew_rounded : R.font.sf_hebrew), Integer.valueOf(R.font.sf_bangla), Integer.valueOf(R.font.sf_devanagari), Integer.valueOf(R.font.sf_gujarati), Integer.valueOf(R.font.sf_gurmukhi), Integer.valueOf(R.font.sf_kannada), Integer.valueOf(R.font.sf_malayalam), Integer.valueOf(R.font.sf_odia), Integer.valueOf(R.font.sf_tamil), Integer.valueOf(R.font.sf_telugu));
            if (!z12) {
                arrayListM14392v.add(Integer.valueOf(z10 ? R.font.sf_arabic_rounded : R.font.sf_arabic));
            }
            ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM14392v, 10));
            Iterator it = arrayListM14392v.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                f52682b.getClass();
                arrayList.add(new FontFamily.Builder(m19452t(context, iIntValue2, fontVariationAxisArr, weight)).build());
            }
            if (z12) {
                int i10 = weight == 700 ? R.font.noto_nastaliq_urdu_ui_bold : R.font.noto_nastaliq_urdu_ui;
                Font fontComputeIfAbsent = f52684d.computeIfAbsent(Integer.valueOf(i10), new C15560g1(new C15563h1(context, i10)));
                C19981l.m26524f(fontComputeIfAbsent, "computeIfAbsent(...)");
                fontFamilyBuild = new FontFamily.Builder(fontComputeIfAbsent).build();
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild2);
            for (Object obj : arrayList) {
                C19981l.m26524f(obj, "next(...)");
                customFallbackBuilder = customFallbackBuilder.addCustomFallback((FontFamily) obj);
            }
            if (fontFamilyBuild != null) {
                customFallbackBuilder = customFallbackBuilder.addCustomFallback(fontFamilyBuild);
            }
            FontStyle fontStyle = (FontStyle) f52693m.get(Integer.valueOf(weight));
            if (fontStyle == null) {
                fontStyle = f52692l[0];
            }
            Typeface typefaceBuild = customFallbackBuilder.setStyle(fontStyle).build();
            C19981l.m26524f(typefaceBuild, "build(...)");
            try {
                map.put(aVar, typefaceBuild);
                Unit unit = Unit.f64582a;
                return typefaceBuild;
            } catch (IOException unused) {
                return typefaceBuild;
            }
        } catch (IOException unused2) {
            return font;
        }
    }

    /* JADX INFO: renamed from: C */
    public static final Drawable m19447C(View view, int i10) {
        Drawable drawableMutate;
        TypedValue typedValue = new TypedValue();
        view.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        Drawable drawable = view.getContext().getDrawable(typedValue.resourceId);
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(ColorStateList.valueOf(i10));
            return drawable;
        }
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            drawableMutate.setTint(i10);
        }
        return drawable;
    }

    /* JADX INFO: renamed from: p */
    public static final void m19448p(TextView textView, AttributeSet attributeSet) {
        m19449q(textView, attributeSet, null, false, 12);
    }

    /* JADX INFO: renamed from: q */
    public static void m19449q(TextView v9, AttributeSet attributeSet, C18688a c18688a, boolean z10, int i10) {
        if ((i10 & 2) != 0) {
            attributeSet = null;
        }
        if ((i10 & 4) != 0) {
            c18688a = null;
        }
        if ((i10 & 8) != 0) {
            z10 = v9.getContext().getResources().getBoolean(R.bool.should_apply_letter_spacing_sf_font);
        }
        C19981l.m26525g(v9, "v");
        Context context = v9.getContext();
        v9.setElegantTextHeight(context.getResources().getBoolean(R.bool.increase_height_for_diacritics));
        C3023k0 c3023k0 = new C3023k0(v9, 2, context);
        f52682b.getClass();
        v9.setTypeface(m19446B(context, attributeSet, c18688a, c3023k0));
        Context context2 = v9.getContext();
        C19981l.m26524f(context2, "getContext(...)");
        v9.setLetterSpacing(m19445A(context2, attributeSet, c18688a, Float.valueOf(v9.getTextSize()), z10));
    }

    /* JADX INFO: renamed from: r */
    public static final void m19450r(TextureView view, float f10, float f11) {
        C19981l.m26525g(view, "view");
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new b(view, f10, f11));
            return;
        }
        Matrix matrix = new Matrix();
        if (f10 > f11) {
            matrix.setScale(f10 / f11, 1.0f, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        } else if (f10 < f11) {
            matrix.setScale(1.0f, f11 / f10, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        } else {
            matrix.setScale(1.0f, 1.0f, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        }
        view.setTransform(matrix);
        view.invalidate();
        view.getWidth();
        view.getHeight();
    }

    /* JADX INFO: renamed from: s */
    public static void m19451s(CustomTextView view, String str, boolean z10) {
        C19981l.m26525g(view, "view");
        view.setText(str);
        if (str != null) {
            view.setExplicitBadgeColor(null);
            view.f43444j = z10;
            view.f43442g = str;
            if (view.getLayout() != null) {
                view.m16117i();
            } else {
                ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC7206p(new C6164w(view, 1), view));
            }
            view.f43439L = false;
            view.f43442g = str;
            if (view.getLayout() != null) {
                view.m16117i();
            } else {
                ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC7206p(new C2050E0(view, 4), view));
            }
            if (z10) {
                view.setContentDescription(str + " " + view.getContext().getString(R.string.explicit));
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static Font m19452t(Context context, int i10, FontVariationAxis[] fontVariationAxisArr, int i11) throws IOException {
        Font fontComputeIfAbsent = f52684d.computeIfAbsent(Integer.valueOf(i10), new C15560g1(new C15563h1(context, i10)));
        C19981l.m26524f(fontComputeIfAbsent, "computeIfAbsent(...)");
        Font font = fontComputeIfAbsent;
        Font fontBuild = (Build.VERSION.SDK_INT >= 31 ? C2514n0.m4014b(font) : new Font.Builder(font.getBuffer())).setFontVariationSettings(fontVariationAxisArr).setWeight(i11).build();
        C19981l.m26524f(fontBuild, "build(...)");
        return fontBuild;
    }

    /* JADX INFO: renamed from: u */
    public static final Bitmap m19453u(int i10, int i11, String data) {
        C19981l.m26525g(data, "data");
        Bitmap bitmapCreateBitmap = null;
        if (data.length() > 0) {
            EnumMap enumMap = new EnumMap(EnumC18305b.class);
            enumMap.put(EnumC18305b.MARGIN, Integer.valueOf(i11));
            try {
                C18471b c18471bM25155a = C18960a.m25155a(data, EnumC18304a.QR_CODE, i10, i10, enumMap);
                bitmapCreateBitmap = Bitmap.createBitmap(i10, i10, Bitmap.Config.RGB_565);
                for (int i12 = 0; i12 < i10; i12++) {
                    for (int i13 = 0; i13 < i10; i13++) {
                        boolean z10 = true;
                        if (((c18471bM25155a.f59711d[(i12 / 32) + (c18471bM25155a.f59710c * i13)] >>> (i12 & 31)) & 1) == 0) {
                            z10 = false;
                        }
                        bitmapCreateBitmap.setPixel(i12, i13, z10 ? -16777216 : -1);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: v */
    public static Bitmap m19454v(View view, int i10, int i11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        C19981l.m26524f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: w */
    public static final android.util.Pair<android.util.Pair<Float, Float>, android.util.Pair<Float, Float>> m19455w(float f10, float f11, int i10) {
        double d10 = 2;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(f10, d10)) + ((float) Math.pow(f11, d10)));
        float radians = (float) Math.toRadians(i10);
        float fAcos = (float) Math.acos(f10 / fSqrt);
        float fAbs = Math.abs(((float) Math.cos(((i10 <= 90 || i10 >= 180) && (i10 <= 270 || i10 >= 360)) ? radians - fAcos : (3.1415927f - radians) - fAcos)) * fSqrt);
        float f12 = 2;
        float f13 = fAbs / f12;
        double d11 = radians;
        float fCos = ((float) Math.cos(d11)) * f13;
        float fSin = f13 * ((float) Math.sin(d11));
        float f14 = f10 / f12;
        float f15 = f11 / f12;
        return new android.util.Pair<>(new android.util.Pair(Float.valueOf(f14 + fCos), Float.valueOf((-fSin) + f15)), new android.util.Pair(Float.valueOf(f14 + (-fCos)), Float.valueOf(f15 + fSin)));
    }

    /* JADX INFO: renamed from: x */
    public static EnumC15503K m19456x() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (AppleMusicApplication.C10541a.m15193a().getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle")) {
            return EnumC15503K.FOLDABLE;
        }
        Integer numM19457y = m19457y();
        if (numM19457y != null) {
            return numM19457y.intValue() >= 600 ? EnumC15503K.TABLET : EnumC15503K.PHONE;
        }
        return EnumC15503K.TABLET;
    }

    /* JADX INFO: renamed from: y */
    public static Integer m19457y() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        Object systemService = contextM15193a.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            return null;
        }
        Point point = new Point();
        display.getCurrentSizeRange(point, new Point());
        return Integer.valueOf(C22829a.m29134b(point.x / contextM15193a.getResources().getDisplayMetrics().density));
    }

    /* JADX INFO: renamed from: z */
    public static final Pair m19458z(CustomTextView customTextView, FlexboxLayout ancestor) {
        C19981l.m26525g(ancestor, "ancestor");
        int[] iArr = new int[2];
        customTextView.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        ancestor.getLocationOnScreen(iArr);
        return new Pair(Integer.valueOf(i10 - iArr[0]), Integer.valueOf(i11 - iArr[1]));
    }
}
