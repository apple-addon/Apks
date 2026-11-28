package p821q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p024B2.C0226f;
import p649g1.C18623c;
import p701j.C19253a;
import p742l2.C20117a;
import p758m2.C20565g;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: q.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21727y {

    /* JADX INFO: renamed from: a */
    public final TextView f70602a;

    /* JADX INFO: renamed from: b */
    public C21693V f70603b;

    /* JADX INFO: renamed from: c */
    public C21693V f70604c;

    /* JADX INFO: renamed from: d */
    public C21693V f70605d;

    /* JADX INFO: renamed from: e */
    public C21693V f70606e;

    /* JADX INFO: renamed from: f */
    public C21693V f70607f;

    /* JADX INFO: renamed from: g */
    public C21693V f70608g;

    /* JADX INFO: renamed from: h */
    public C21693V f70609h;

    /* JADX INFO: renamed from: i */
    public final C21674B f70610i;

    /* JADX INFO: renamed from: j */
    public int f70611j = 0;

    /* JADX INFO: renamed from: k */
    public int f70612k = -1;

    /* JADX INFO: renamed from: l */
    public Typeface f70613l;

    /* JADX INFO: renamed from: m */
    public boolean f70614m;

    /* JADX INFO: renamed from: q.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static LocaleList m28454a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        /* JADX INFO: renamed from: b */
        public static void m28455b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: q.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static int m28456a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* JADX INFO: renamed from: b */
        public static void m28457b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: c */
        public static void m28458c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        /* JADX INFO: renamed from: d */
        public static boolean m28459d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: renamed from: q.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static Typeface m28460a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public C21727y(TextView textView) {
        this.f70602a = textView;
        this.f70610i = new C21674B(textView);
    }

    /* JADX INFO: renamed from: c */
    public static C21693V m28444c(Context context, C21712j c21712j, int i10) {
        ColorStateList colorStateListM28366f;
        synchronized (c21712j) {
            colorStateListM28366f = c21712j.f70535a.m28366f(context, i10);
        }
        if (colorStateListM28366f == null) {
            return null;
        }
        C21693V c21693v = new C21693V();
        c21693v.f70479d = true;
        c21693v.f70476a = colorStateListM28366f;
        return c21693v;
    }

    /* JADX INFO: renamed from: a */
    public final void m28445a(Drawable drawable, C21693V c21693v) {
        if (drawable == null || c21693v == null) {
            return;
        }
        C21712j.m28409e(drawable, c21693v, this.f70602a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m28446b() {
        C21693V c21693v = this.f70603b;
        TextView textView = this.f70602a;
        if (c21693v != null || this.f70604c != null || this.f70605d != null || this.f70606e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m28445a(compoundDrawables[0], this.f70603b);
            m28445a(compoundDrawables[1], this.f70604c);
            m28445a(compoundDrawables[2], this.f70605d);
            m28445a(compoundDrawables[3], this.f70606e);
        }
        if (this.f70607f == null && this.f70608g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m28445a(compoundDrawablesRelative[0], this.f70607f);
        m28445a(compoundDrawablesRelative[2], this.f70608g);
    }

    /* JADX INFO: renamed from: d */
    public final ColorStateList m28447d() {
        C21693V c21693v = this.f70609h;
        if (c21693v != null) {
            return c21693v.f70476a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final PorterDuff.Mode m28448e() {
        C21693V c21693v = this.f70609h;
        if (c21693v != null) {
            return c21693v.f70477b;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:254:0x0460  */
    /* JADX WARN: Code duplicated, block: B:256:0x0468  */
    /* JADX WARN: Code duplicated, block: B:258:0x0479  */
    /* JADX WARN: Code duplicated, block: B:259:0x047c  */
    /* JADX WARN: Code duplicated, block: B:262:0x0484  */
    /* JADX WARN: Code duplicated, block: B:265:0x0498  */
    /* JADX WARN: Code duplicated, block: B:267:0x049b  */
    /* JADX WARN: Code duplicated, block: B:269:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:271:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:273:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public final void m28449f(AttributeSet attributeSet, int i10) {
        boolean z10;
        boolean z11;
        String string;
        String string2;
        int i11;
        int i12;
        int i13;
        float dimensionPixelSize;
        int i14;
        Paint.FontMetricsInt fontMetricsInt;
        int i15;
        ColorStateList colorStateList;
        int resourceId;
        int i16;
        int resourceId2;
        TextView textView = this.f70602a;
        Context context = textView.getContext();
        C21712j c21712jM28406a = C21712j.m28406a();
        int[] iArr = C19253a.f61519h;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        Context context2 = textView.getContext();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(textView, context2, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        TypedArray typedArray = c21695xM28380f.f70481b;
        int i17 = -1;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f70603b = m28444c(context, c21712jM28406a, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f70604c = m28444c(context, c21712jM28406a, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f70605d = m28444c(context, c21712jM28406a, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f70606e = m28444c(context, c21712jM28406a, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f70607f = m28444c(context, c21712jM28406a, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f70608g = m28444c(context, c21712jM28406a, typedArray.getResourceId(6, 0));
        }
        c21695xM28380f.m28385g();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = C19253a.f61536y;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C21695X c21695x = new C21695X(context, typedArrayObtainStyledAttributes);
            if (z12 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z10 = false;
                z11 = false;
            } else {
                z11 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z10 = true;
            }
            m28453j(context, c21695x);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            c21695x.m28385g();
        } else {
            z10 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        C21695X c21695x2 = new C21695X(context, typedArrayObtainStyledAttributes2);
        if (!z12 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z11 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z10 = true;
        }
        boolean z13 = z11;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m28453j(context, c21695x2);
        c21695x2.m28385g();
        if (!z12 && z10) {
            textView.setAllCaps(z13);
        }
        Typeface typeface = this.f70613l;
        if (typeface != null) {
            if (this.f70612k == -1) {
                textView.setTypeface(typeface, this.f70611j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            c.m28459d(textView, string);
        }
        if (string2 != null) {
            b.m28455b(textView, b.m28454a(string2));
        }
        int[] iArr3 = C19253a.f61520i;
        C21674B c21674b = this.f70610i;
        Context context3 = c21674b.f70359h;
        TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr3, i10, 0);
        TextView textView2 = c21674b.f70358g;
        C24861E.i.m30959b(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i10, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c21674b.f70352a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (!typedArrayObtainStyledAttributes3.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) <= 0) {
            i11 = 0;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            i11 = 0;
            int[] iArr4 = new int[length];
            if (length > 0) {
                int i18 = 0;
                while (i18 < length) {
                    iArr4[i18] = typedArrayObtainTypedArray.getDimensionPixelSize(i18, i17);
                    i18++;
                    i17 = -1;
                }
                int[] iArrM28334a = C21674B.m28334a(iArr4);
                c21674b.f70356e = iArrM28334a;
                int length2 = iArrM28334a.length;
                boolean z14 = length2 > 0;
                c21674b.f70357f = z14;
                if (z14) {
                    c21674b.f70352a = 1;
                    c21674b.f70354c = iArrM28334a[0];
                    c21674b.f70355d = iArrM28334a[length2 - 1];
                    c21674b.f70353b = -1.0f;
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c21674b.m28335b()) {
            c21674b.f70352a = i11;
        } else if (c21674b.f70352a == 1) {
            if (!c21674b.f70357f) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i16 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i16 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i16, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= 0.0f) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                }
                if (dimension3 <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + dimension3 + "px) is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= 0.0f) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                }
                c21674b.f70352a = 1;
                c21674b.f70354c = dimension2;
                c21674b.f70355d = dimension3;
                c21674b.f70353b = dimension;
                c21674b.f70357f = i11;
            }
            if (c21674b.m28335b() && c21674b.f70352a == 1 && (!c21674b.f70357f || c21674b.f70356e.length == 0)) {
                int iFloor = ((int) Math.floor((c21674b.f70355d - c21674b.f70354c) / c21674b.f70353b)) + 1;
                int[] iArr5 = new int[iFloor];
                for (int i19 = 0; i19 < iFloor; i19++) {
                    iArr5[i19] = Math.round((i19 * c21674b.f70353b) + c21674b.f70354c);
                }
                c21674b.f70356e = C21674B.m28334a(iArr5);
            }
        }
        if (c21674b.f70352a != 0) {
            int[] iArr6 = c21674b.f70356e;
            if (iArr6.length > 0) {
                if (c.m28456a(textView) != -1.0f) {
                    c.m28457b(textView, Math.round(c21674b.f70354c), Math.round(c21674b.f70355d), Math.round(c21674b.f70353b), 0);
                } else {
                    c.m28458c(textView, iArr6, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableM28410b = resourceId4 != -1 ? c21712jM28406a.m28410b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableM28410b2 = resourceId5 != -1 ? c21712jM28406a.m28410b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableM28410b3 = resourceId6 != -1 ? c21712jM28406a.m28410b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableM28410b4 = resourceId7 != -1 ? c21712jM28406a.m28410b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableM28410b5 = resourceId8 != -1 ? c21712jM28406a.m28410b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableM28410b6 = resourceId9 != -1 ? c21712jM28406a.m28410b(context, resourceId9) : null;
        if (drawableM28410b5 != null || drawableM28410b6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableM28410b5 == null) {
                drawableM28410b5 = compoundDrawablesRelative[0];
            }
            if (drawableM28410b2 == null) {
                drawableM28410b2 = compoundDrawablesRelative[1];
            }
            if (drawableM28410b6 == null) {
                drawableM28410b6 = compoundDrawablesRelative[2];
            }
            if (drawableM28410b4 == null) {
                drawableM28410b4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM28410b5, drawableM28410b2, drawableM28410b6, drawableM28410b4);
        } else if (drawableM28410b != null || drawableM28410b2 != null || drawableM28410b3 != null || drawableM28410b4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableM28410b == null) {
                    drawableM28410b = compoundDrawables[0];
                }
                if (drawableM28410b2 == null) {
                    drawableM28410b2 = compoundDrawables[1];
                }
                if (drawableM28410b3 == null) {
                    drawableM28410b3 = compoundDrawables[2];
                }
                if (drawableM28410b4 == null) {
                    drawableM28410b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableM28410b, drawableM28410b2, drawableM28410b3, drawableM28410b4);
            } else {
                if (drawableM28410b2 == null) {
                    drawableM28410b2 = compoundDrawablesRelative2[1];
                }
                if (drawableM28410b4 == null) {
                    drawableM28410b4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableM28410b2, compoundDrawablesRelative2[2], drawableM28410b4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = C20117a.m26662b(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            i12 = -1;
            textView.setCompoundDrawableTintMode(C21678F.m28338c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i12 = -1;
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, i12);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, i12);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i13 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i20 = typedValuePeekValue.data;
                int i21 = i20 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i20);
                i14 = i21;
                i13 = -1;
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != i13) {
                C18623c.m24750e(dimensionPixelSize2);
                textView.setFirstBaselineToTopHeight(dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i13) {
                C18623c.m24750e(dimensionPixelSize3);
                fontMetricsInt = textView.getPaint().getFontMetricsInt();
                if (textView.getIncludeFontPadding()) {
                    i15 = fontMetricsInt.bottom;
                } else {
                    i15 = fontMetricsInt.descent;
                }
                if (dimensionPixelSize3 > Math.abs(i15)) {
                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i15);
                }
            }
            if (dimensionPixelSize != -1.0f) {
                if (i14 == -1) {
                    C0226f.m470b(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    C0226f.a.m472a(textView, i14, dimensionPixelSize);
                } else {
                    C0226f.m470b(textView, Math.round(TypedValue.applyDimension(i14, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i13 = -1;
        dimensionPixelSize = -1.0f;
        i14 = i13;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i13) {
            C18623c.m24750e(dimensionPixelSize2);
            textView.setFirstBaselineToTopHeight(dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i13) {
            C18623c.m24750e(dimensionPixelSize3);
            fontMetricsInt = textView.getPaint().getFontMetricsInt();
            if (textView.getIncludeFontPadding()) {
                i15 = fontMetricsInt.bottom;
            } else {
                i15 = fontMetricsInt.descent;
            }
            if (dimensionPixelSize3 > Math.abs(i15)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i15);
            }
        }
        if (dimensionPixelSize != -1.0f) {
            if (i14 == -1) {
                C0226f.m470b(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                C0226f.a.m472a(textView, i14, dimensionPixelSize);
            } else {
                C0226f.m470b(textView, Math.round(TypedValue.applyDimension(i14, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m28450g(Context context, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, C19253a.f61536y);
        C21695X c21695x = new C21695X(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f70602a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m28453j(context, c21695x);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            c.m28459d(textView, string);
        }
        c21695x.m28385g();
        Typeface typeface = this.f70613l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f70611j);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m28451h(ColorStateList colorStateList) {
        if (this.f70609h == null) {
            this.f70609h = new C21693V();
        }
        C21693V c21693v = this.f70609h;
        c21693v.f70476a = colorStateList;
        c21693v.f70479d = colorStateList != null;
        this.f70603b = c21693v;
        this.f70604c = c21693v;
        this.f70605d = c21693v;
        this.f70606e = c21693v;
        this.f70607f = c21693v;
        this.f70608g = c21693v;
    }

    /* JADX INFO: renamed from: i */
    public final void m28452i(PorterDuff.Mode mode) {
        if (this.f70609h == null) {
            this.f70609h = new C21693V();
        }
        C21693V c21693v = this.f70609h;
        c21693v.f70477b = mode;
        c21693v.f70478c = mode != null;
        this.f70603b = c21693v;
        this.f70604c = c21693v;
        this.f70605d = c21693v;
        this.f70606e = c21693v;
        this.f70607f = c21693v;
        this.f70608g = c21693v;
    }

    /* JADX INFO: renamed from: j */
    public final void m28453j(Context context, C21695X c21695x) {
        String string;
        int i10 = this.f70611j;
        TypedArray typedArray = c21695x.f70481b;
        this.f70611j = typedArray.getInt(2, i10);
        int i11 = typedArray.getInt(11, -1);
        this.f70612k = i11;
        if (i11 != -1) {
            this.f70611j &= 2;
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f70614m = false;
                int i12 = typedArray.getInt(1, 1);
                if (i12 == 1) {
                    this.f70613l = Typeface.SANS_SERIF;
                    return;
                } else if (i12 == 2) {
                    this.f70613l = Typeface.SERIF;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f70613l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f70613l = null;
        int i13 = typedArray.hasValue(12) ? 12 : 10;
        int i14 = this.f70612k;
        int i15 = this.f70611j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM28384d = c21695x.m28384d(i13, this.f70611j, new a(i14, i15, new WeakReference(this.f70602a)));
                if (typefaceM28384d != null) {
                    if (this.f70612k != -1) {
                        this.f70613l = d.m28460a(Typeface.create(typefaceM28384d, 0), this.f70612k, (this.f70611j & 2) != 0);
                    } else {
                        this.f70613l = typefaceM28384d;
                    }
                }
                this.f70614m = this.f70613l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f70613l != null || (string = typedArray.getString(i13)) == null) {
            return;
        }
        if (this.f70612k != -1) {
            this.f70613l = d.m28460a(Typeface.create(string, 0), this.f70612k, (this.f70611j & 2) != 0);
        } else {
            this.f70613l = Typeface.create(string, this.f70611j);
        }
    }

    /* JADX INFO: renamed from: q.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C20565g.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f70615a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f70616b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ WeakReference f70617c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f70615a = i10;
            this.f70616b = i11;
            this.f70617c = weakReference;
        }

        @Override // p758m2.C20565g.c
        /* JADX INFO: renamed from: c */
        public final void mo27116c(Typeface typeface) {
            int i10 = this.f70615a;
            if (i10 != -1) {
                typeface = d.m28460a(typeface, i10, (this.f70616b & 2) != 0);
            }
            C21727y c21727y = C21727y.this;
            if (c21727y.f70614m) {
                c21727y.f70613l = typeface;
                TextView textView = (TextView) this.f70617c.get();
                if (textView != null) {
                    if (textView.isAttachedToWindow()) {
                        textView.post(new RunnableC21728z(textView, typeface, c21727y.f70611j));
                    } else {
                        textView.setTypeface(typeface, c21727y.f70611j);
                    }
                }
            }
        }

        @Override // p758m2.C20565g.c
        /* JADX INFO: renamed from: b */
        public final void mo27115b(int i10) {
        }
    }
}
