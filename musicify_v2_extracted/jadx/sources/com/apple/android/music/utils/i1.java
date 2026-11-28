package com.apple.android.music.utils;

import F7.C1122a;
import J3.C1340h;
import J3.C1353n0;
import K.C1543k0;
import Sb.C2177d3;
import Sb.C2305w;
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
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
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
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f51301b = new i1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<a, Typeface> f51302c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, Font> f51303d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2177d3 f51304e = new C2177d3(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p020ai.t f51305f = p020ai.l.b(new Qa.a(3));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p020ai.t f51306g = p020ai.l.b(new Qa.b(4));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p020ai.t f51307h = p020ai.l.b(new N5.U(5));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p020ai.t f51308i = p020ai.l.b(new Sa.A(2));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p020ai.t f51309j = p020ai.l.b(new Sa.B(3));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p020ai.t f51310k = p020ai.l.b(new C1122a(3));
    public static final FontStyle[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f51311m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f51314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f51315d;

        public a(int i10, int i11, boolean z10, boolean z11) {
            this.f51312a = i10;
            this.f51313b = i11;
            this.f51314c = z10;
            this.f51315d = z11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f51312a == aVar.f51312a && this.f51313b == aVar.f51313b && this.f51314c == aVar.f51314c && this.f51315d == aVar.f51315d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f51315d) + F9.j.b(I.W.a(this.f51313b, Integer.hashCode(this.f51312a) * 31, 31), 31, this.f51314c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FontKey(weight=");
            sb2.append(this.f51312a);
            sb2.append(", opticalSize=");
            sb2.append(this.f51313b);
            sb2.append(", isRounded=");
            sb2.append(this.f51314c);
            sb2.append(", isNastaliqForArabic=");
            return C1340h.b(sb2, this.f51315d, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView f51316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f51317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f51318c;

        public b(TextureView textureView, float f10, float f11) {
            this.f51316a = textureView;
            this.f51317b = f10;
            this.f51318c = f11;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            Matrix matrix = new Matrix();
            float f10 = this.f51317b;
            float f11 = this.f51318c;
            TextureView textureView = this.f51316a;
            if (f10 > f11) {
                matrix.setScale(f10 / f11, 1.0f, textureView.getWidth() / 2.0f, textureView.getHeight() / 2.0f);
            } else if (f10 < f11) {
                matrix.setScale(1.0f, f11 / f10, textureView.getWidth() / 2.0f, textureView.getHeight() / 2.0f);
            } else {
                matrix.setScale(1.0f, 1.0f, textureView.getWidth() / 2.0f, textureView.getHeight() / 2.0f);
            }
            textureView.setTransform(matrix);
            textureView.invalidate();
            i1 i1Var = i1.f51301b;
            textureView.getWidth();
            textureView.getHeight();
        }
    }

    static {
        FontStyle[] fontStyleArr = {new FontStyle(BR.sidePadding, 0)};
        l = fontStyleArr;
        f51311m = p042bi.H.s(new Pair(Integer.valueOf(BR.sidePadding), fontStyleArr[0]), new Pair(510, new FontStyle(500, 0)), new Pair(590, new FontStyle(K.SMALLEST_WIDTH_TABLET, 0)), new Pair(700, new FontStyle(700, 0)), new Pair(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), new FontStyle(900, 0)));
    }

    @SuppressLint({"ResourceType"})
    public static final float A(Context context, AttributeSet attributeSet, p140g8.a aVar, Float f10, boolean z10) {
        boolean z11;
        float fC;
        NavigableMap navigableMap;
        Float fValueOf;
        kotlin.jvm.internal.l.g(context, "context");
        if (!z10) {
            return 0.0f;
        }
        int integer = context.getResources().getInteger(R.integer.font_style_normal);
        int integer2 = context.getResources().getInteger(R.integer.font_style_tight);
        int integer3 = context.getResources().getInteger(R.integer.font_style_loose);
        int integer4 = context.getResources().getInteger(R.integer.font_style_heavy);
        Integer numValueOf = null;
        if (attributeSet == null && aVar == null) {
            z11 = false;
        } else {
            numValueOf = attributeSet != null ? Integer.valueOf(attributeSet.getStyleAttribute()) : null;
            int[] iArr = {R.attr.fontStyle, android.R.attr.fontStyle, R.attr.rounded};
            TypedArray typedArrayObtainStyledAttributes = (numValueOf == null || numValueOf.intValue() == 0) ? context.obtainStyledAttributes(attributeSet, iArr) : context.obtainStyledAttributes(numValueOf.intValue(), iArr);
            kotlin.jvm.internal.l.d(typedArrayObtainStyledAttributes);
            int i10 = typedArrayObtainStyledAttributes.getInt(0, -1);
            Integer numValueOf2 = Integer.valueOf(i10);
            if (i10 == -1) {
                numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, integer));
            }
            z11 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
            numValueOf = aVar != null ? Integer.valueOf(aVar.f58668f) : numValueOf2;
            if (aVar != null) {
                z11 = aVar.f58665c;
            }
        }
        if (aVar != null) {
            fC = O1.p.c(aVar.f58664b);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p191j.a.f59966y);
            kotlin.jvm.internal.l.f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            float dimension = typedArrayObtainStyledAttributes2.getDimension(0, f10 != null ? f10.floatValue() : new TextView(context).getTextSize());
            typedArrayObtainStyledAttributes2.recycle();
            fC = f1.c(dimension, context);
        }
        int iB = p347qi.a.b(fC);
        i1 i1Var = f51301b;
        if (numValueOf == null || numValueOf.intValue() != integer2) {
            p020ai.t tVar = f51308i;
            if (numValueOf == null || numValueOf.intValue() != integer3) {
                p020ai.t tVar2 = f51305f;
                if (numValueOf != null && numValueOf.intValue() == integer4) {
                    if (z11) {
                        i1Var.getClass();
                        navigableMap = (NavigableMap) f51310k.getValue();
                    } else {
                        i1Var.getClass();
                        navigableMap = (NavigableMap) tVar2.getValue();
                    }
                } else if (z11) {
                    i1Var.getClass();
                    navigableMap = (NavigableMap) tVar.getValue();
                } else {
                    i1Var.getClass();
                    navigableMap = (NavigableMap) tVar2.getValue();
                }
            } else if (z11) {
                i1Var.getClass();
                navigableMap = (NavigableMap) tVar.getValue();
            } else {
                i1Var.getClass();
                navigableMap = (NavigableMap) f51307h.getValue();
            }
        } else if (z11) {
            i1Var.getClass();
            navigableMap = (NavigableMap) f51309j.getValue();
        } else {
            i1Var.getClass();
            navigableMap = (NavigableMap) f51306g.getValue();
        }
        if (navigableMap.containsKey(Integer.valueOf(iB))) {
            fValueOf = (Float) navigableMap.get(Integer.valueOf(iB));
        } else if (((Number) navigableMap.firstKey()).intValue() > iB) {
            Object objFirstKey = navigableMap.firstKey();
            Objects.toString(objFirstKey);
            fValueOf = (Float) navigableMap.get(navigableMap.firstKey());
        } else if (((Number) navigableMap.lastKey()).intValue() < iB) {
            Object objLastKey = navigableMap.lastKey();
            Objects.toString(objLastKey);
            fValueOf = (Float) navigableMap.get(navigableMap.lastKey());
        } else {
            Integer num = (Integer) navigableMap.floorKey(Integer.valueOf(iB));
            Integer num2 = (Integer) navigableMap.ceilingKey(Integer.valueOf(iB));
            if (num == null || num2 == null) {
                throw new IllegalStateException(("getSfLetterSpacing(): textSize (" + iB + ") is not within a defined range: [" + num + " .. " + num2 + "]. This should never happen!").toString());
            }
            Float f11 = (Float) navigableMap.get(num);
            Float f12 = (Float) navigableMap.get(num2);
            if (f11 == null || f12 == null) {
                throw new IllegalStateException(("getSfLetterSpacing(): unable to find values within sLetterSpacingMap: " + num + " -> " + f11 + "    " + num2 + " -> " + f12 + ". This should never happen!").toString());
            }
            float fFloatValue = (f12.floatValue() - f11.floatValue()) / (num2.intValue() - num.intValue());
            fValueOf = Float.valueOf((fFloatValue * iB) + (f11.floatValue() - (num.intValue() * fFloatValue)));
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        throw new IllegalStateException("getSfLetterSpacing(): calculated letter spacing is null. This should never happen!");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, java.util.Map] */
    @SuppressLint({"ResourceType"})
    public static Typeface B(Context context, AttributeSet attributeSet, p140g8.a aVar, p308oi.a aVar2) {
        Typeface font;
        boolean z10;
        int weight;
        kotlin.jvm.internal.l.g(context, "context");
        FontFamily fontFamilyBuild = null;
        if (aVar != null) {
            font = context.getResources().getFont(aVar.f58663a);
            z10 = aVar.f58665c;
        } else if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            int[] iArr = {R.attr.fontFamily, android.R.attr.fontFamily, R.attr.rounded};
            TypedArray typedArrayObtainStyledAttributes = styleAttribute != 0 ? context.obtainStyledAttributes(styleAttribute, iArr) : context.obtainStyledAttributes(attributeSet, iArr);
            kotlin.jvm.internal.l.d(typedArrayObtainStyledAttributes);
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
            kotlin.jvm.internal.l.f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                context.getResources().getResourceName(resourceId);
            }
            weight = BR.sidePadding;
        }
        int iIntValue = ((Number) aVar2.invoke()).intValue();
        boolean z12 = context.getResources().getBoolean(R.bool.is_nastaliq_script);
        a aVar3 = new a(weight, iIntValue, z10, z12);
        Map<a, Typeface> map = f51302c;
        if (map.containsKey(aVar3)) {
            return map.get(aVar3);
        }
        FontVariationAxis[] fontVariationAxisArr = {new FontVariationAxis("wght", weight), new FontVariationAxis("opsz", iIntValue)};
        try {
            FontFamily fontFamilyBuild2 = new FontFamily.Builder(t(context, z10 ? R.font.sf_pro_rounded_android_ui : R.font.sf_pro_android_ui, fontVariationAxisArr, weight)).build();
            kotlin.jvm.internal.l.f(fontFamilyBuild2, "build(...)");
            ArrayList arrayListV = p042bi.o.v(Integer.valueOf(z10 ? R.font.sf_armenian_rounded : R.font.sf_armenian), Integer.valueOf(z10 ? R.font.sf_georgian_rounded : R.font.sf_georgian), Integer.valueOf(z10 ? R.font.sf_hebrew_rounded : R.font.sf_hebrew), Integer.valueOf(R.font.sf_bangla), Integer.valueOf(R.font.sf_devanagari), Integer.valueOf(R.font.sf_gujarati), Integer.valueOf(R.font.sf_gurmukhi), Integer.valueOf(R.font.sf_kannada), Integer.valueOf(R.font.sf_malayalam), Integer.valueOf(R.font.sf_odia), Integer.valueOf(R.font.sf_tamil), Integer.valueOf(R.font.sf_telugu));
            if (!z12) {
                arrayListV.add(Integer.valueOf(z10 ? R.font.sf_arabic_rounded : R.font.sf_arabic));
            }
            ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListV, 10));
            Iterator it = arrayListV.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                f51301b.getClass();
                arrayList.add(new FontFamily.Builder(t(context, iIntValue2, fontVariationAxisArr, weight)).build());
            }
            if (z12) {
                int i10 = weight == 700 ? R.font.noto_nastaliq_urdu_ui_bold : R.font.noto_nastaliq_urdu_ui;
                Font fontComputeIfAbsent = f51303d.computeIfAbsent(Integer.valueOf(i10), new g1(new h1(context, i10)));
                kotlin.jvm.internal.l.f(fontComputeIfAbsent, "computeIfAbsent(...)");
                fontFamilyBuild = new FontFamily.Builder(fontComputeIfAbsent).build();
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild2);
            for (Object obj : arrayList) {
                kotlin.jvm.internal.l.f(obj, "next(...)");
                customFallbackBuilder = customFallbackBuilder.addCustomFallback((FontFamily) obj);
            }
            if (fontFamilyBuild != null) {
                customFallbackBuilder = customFallbackBuilder.addCustomFallback(fontFamilyBuild);
            }
            FontStyle fontStyle = (FontStyle) f51311m.get(Integer.valueOf(weight));
            if (fontStyle == null) {
                fontStyle = l[0];
            }
            Typeface typefaceBuild = customFallbackBuilder.setStyle(fontStyle).build();
            kotlin.jvm.internal.l.f(typefaceBuild, "build(...)");
            try {
                map.put(aVar3, typefaceBuild);
                Unit unit = Unit.f62964a;
                return typefaceBuild;
            } catch (IOException unused) {
                return typefaceBuild;
            }
        } catch (IOException unused2) {
            return font;
        }
    }

    public static final Drawable C(View view, int i10) {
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

    public static final void p(TextView textView, AttributeSet attributeSet) {
        q(textView, attributeSet, null, false, 12);
    }

    public static void q(TextView v9, AttributeSet attributeSet, p140g8.a aVar, boolean z10, int i10) {
        if ((i10 & 2) != 0) {
            attributeSet = null;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        if ((i10 & 8) != 0) {
            z10 = v9.getContext().getResources().getBoolean(R.bool.should_apply_letter_spacing_sf_font);
        }
        kotlin.jvm.internal.l.g(v9, "v");
        Context context = v9.getContext();
        v9.setElegantTextHeight(context.getResources().getBoolean(R.bool.increase_height_for_diacritics));
        C1543k0 c1543k0 = new C1543k0(v9, 2, context);
        f51301b.getClass();
        v9.setTypeface(B(context, attributeSet, aVar, c1543k0));
        Context context2 = v9.getContext();
        kotlin.jvm.internal.l.f(context2, "getContext(...)");
        v9.setLetterSpacing(A(context2, attributeSet, aVar, Float.valueOf(v9.getTextSize()), z10));
    }

    public static final void r(TextureView view, float f10, float f11) {
        kotlin.jvm.internal.l.g(view, "view");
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

    public static void s(CustomTextView view, String str, boolean z10) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setText(str);
        if (str != null) {
            view.setExplicitBadgeColor(null);
            view.f42247j = z10;
            view.f42245g = str;
            if (view.getLayout() != null) {
                view.i();
            } else {
                ViewTreeObserverOnPreDrawListenerC6775t.a(view, new Ve.p(new C2305w(view, 1), view));
            }
            view.f42242L = false;
            view.f42245g = str;
            if (view.getLayout() != null) {
                view.i();
            } else {
                ViewTreeObserverOnPreDrawListenerC6775t.a(view, new Ve.p(new I.E0(view, 4), view));
            }
            if (z10) {
                view.setContentDescription(str + " " + view.getContext().getString(R.string.explicit));
            }
        }
    }

    public static Font t(Context context, int i10, FontVariationAxis[] fontVariationAxisArr, int i11) throws IOException {
        Font fontComputeIfAbsent = f51303d.computeIfAbsent(Integer.valueOf(i10), new g1(new h1(context, i10)));
        kotlin.jvm.internal.l.f(fontComputeIfAbsent, "computeIfAbsent(...)");
        Font font = fontComputeIfAbsent;
        Font fontBuild = (Build.VERSION.SDK_INT >= 31 ? C1353n0.b(font) : new Font.Builder(font.getBuffer())).setFontVariationSettings(fontVariationAxisArr).setWeight(i11).build();
        kotlin.jvm.internal.l.f(fontBuild, "build(...)");
        return fontBuild;
    }

    public static final Bitmap u(int i10, int i11, String data) {
        kotlin.jvm.internal.l.g(data, "data");
        Bitmap bitmapCreateBitmap = null;
        if (data.length() > 0) {
            EnumMap enumMap = new EnumMap(p107eh.b.class);
            enumMap.put(p107eh.b.MARGIN, Integer.valueOf(i11));
            try {
                p128fh.b bVarA = p168hh.a.a(data, p107eh.a.QR_CODE, i10, i10, enumMap);
                bitmapCreateBitmap = Bitmap.createBitmap(i10, i10, Bitmap.Config.RGB_565);
                for (int i12 = 0; i12 < i10; i12++) {
                    for (int i13 = 0; i13 < i10; i13++) {
                        boolean z10 = true;
                        if (((bVarA.f58163d[(i12 / 32) + (bVarA.f58162c * i13)] >>> (i12 & 31)) & 1) == 0) {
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

    public static Bitmap v(View view, int i10, int i11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.l.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static final android.util.Pair<android.util.Pair<Float, Float>, android.util.Pair<Float, Float>> w(float f10, float f11, int i10) {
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

    public static K x() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (AppleMusicApplication.a.a().getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle")) {
            return K.FOLDABLE;
        }
        Integer numY = y();
        if (numY != null) {
            return numY.intValue() >= 600 ? K.TABLET : K.PHONE;
        }
        return K.TABLET;
    }

    public static Integer y() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        Object systemService = contextA.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            return null;
        }
        Point point = new Point();
        display.getCurrentSizeRange(point, new Point());
        return Integer.valueOf(p347qi.a.b(point.x / contextA.getResources().getDisplayMetrics().density));
    }

    public static final Pair z(CustomTextView customTextView, FlexboxLayout ancestor) {
        kotlin.jvm.internal.l.g(ancestor, "ancestor");
        int[] iArr = new int[2];
        customTextView.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        ancestor.getLocationOnScreen(iArr);
        return new Pair(Integer.valueOf(i10 - iArr[0]), Integer.valueOf(i11 - iArr[1]));
    }
}
