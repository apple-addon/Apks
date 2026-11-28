package p330q;

import B2.f;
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
import p253m2.g;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: renamed from: q.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5745y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f68906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V f68907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f68908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f68909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V f68910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f68911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V f68912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public V f68913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B f68914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f68915j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f68916k = -1;
    public Typeface l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f68917m;

    /* JADX INFO: renamed from: q.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: q.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        public static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: renamed from: q.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
        public static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public C5745y(TextView textView) {
        this.f68906a = textView;
        this.f68914i = new B(textView);
    }

    public static V c(Context context, C5731j c5731j, int i10) {
        ColorStateList colorStateListF;
        synchronized (c5731j) {
            colorStateListF = c5731j.f68840a.f(context, i10);
        }
        if (colorStateListF == null) {
            return null;
        }
        V v9 = new V();
        v9.f68784d = true;
        v9.f68781a = colorStateListF;
        return v9;
    }

    public final void a(Drawable drawable, V v9) {
        if (drawable == null || v9 == null) {
            return;
        }
        C5731j.e(drawable, v9, this.f68906a.getDrawableState());
    }

    public final void b() {
        V v9 = this.f68907b;
        TextView textView = this.f68906a;
        if (v9 != null || this.f68908c != null || this.f68909d != null || this.f68910e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f68907b);
            a(compoundDrawables[1], this.f68908c);
            a(compoundDrawables[2], this.f68909d);
            a(compoundDrawables[3], this.f68910e);
        }
        if (this.f68911f == null && this.f68912g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f68911f);
        a(compoundDrawablesRelative[2], this.f68912g);
    }

    public final ColorStateList d() {
        V v9 = this.f68913h;
        if (v9 != null) {
            return v9.f68781a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        V v9 = this.f68913h;
        if (v9 != null) {
            return v9.f68782b;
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
    public final void f(AttributeSet attributeSet, int i10) {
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
        TextView textView = this.f68906a;
        Context context = textView.getContext();
        C5731j c5731jA = C5731j.a();
        int[] iArr = p191j.a.f59951h;
        X xF = X.f(context, attributeSet, iArr, i10);
        Context context2 = textView.getContext();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.i.b(textView, context2, iArr, attributeSet, xF.f68786b, i10, 0);
        TypedArray typedArray = xF.f68786b;
        int i17 = -1;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f68907b = c(context, c5731jA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f68908c = c(context, c5731jA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f68909d = c(context, c5731jA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f68910e = c(context, c5731jA, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f68911f = c(context, c5731jA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f68912g = c(context, c5731jA, typedArray.getResourceId(6, 0));
        }
        xF.g();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = p191j.a.f59966y;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            X x10 = new X(context, typedArrayObtainStyledAttributes);
            if (z12 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z10 = false;
                z11 = false;
            } else {
                z11 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z10 = true;
            }
            j(context, x10);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            x10.g();
        } else {
            z10 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        X x11 = new X(context, typedArrayObtainStyledAttributes2);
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
        j(context, x11);
        x11.g();
        if (!z12 && z10) {
            textView.setAllCaps(z13);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.f68916k == -1) {
                textView.setTypeface(typeface, this.f68915j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            c.d(textView, string);
        }
        if (string2 != null) {
            b.b(textView, b.a(string2));
        }
        int[] iArr3 = p191j.a.f59952i;
        B b10 = this.f68914i;
        Context context3 = b10.f68667h;
        TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr3, i10, 0);
        TextView textView2 = b10.f68666g;
        E.i.b(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i10, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            b10.f68660a = typedArrayObtainStyledAttributes3.getInt(5, 0);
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
                int[] iArrA = B.a(iArr4);
                b10.f68664e = iArrA;
                int length2 = iArrA.length;
                boolean z14 = length2 > 0;
                b10.f68665f = z14;
                if (z14) {
                    b10.f68660a = 1;
                    b10.f68662c = iArrA[0];
                    b10.f68663d = iArrA[length2 - 1];
                    b10.f68661b = -1.0f;
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!b10.b()) {
            b10.f68660a = i11;
        } else if (b10.f68660a == 1) {
            if (!b10.f68665f) {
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
                b10.f68660a = 1;
                b10.f68662c = dimension2;
                b10.f68663d = dimension3;
                b10.f68661b = dimension;
                b10.f68665f = i11;
            }
            if (b10.b() && b10.f68660a == 1 && (!b10.f68665f || b10.f68664e.length == 0)) {
                int iFloor = ((int) Math.floor((b10.f68663d - b10.f68662c) / b10.f68661b)) + 1;
                int[] iArr5 = new int[iFloor];
                for (int i19 = 0; i19 < iFloor; i19++) {
                    iArr5[i19] = Math.round((i19 * b10.f68661b) + b10.f68662c);
                }
                b10.f68664e = B.a(iArr5);
            }
        }
        if (b10.f68660a != 0) {
            int[] iArr6 = b10.f68664e;
            if (iArr6.length > 0) {
                if (c.a(textView) != -1.0f) {
                    c.b(textView, Math.round(b10.f68662c), Math.round(b10.f68663d), Math.round(b10.f68661b), 0);
                } else {
                    c.c(textView, iArr6, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? c5731jA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? c5731jA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? c5731jA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? c5731jA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? c5731jA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? c5731jA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = p235l2.a.b(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            i12 = -1;
            textView.setCompoundDrawableTintMode(F.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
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
                p133g1.c.e(dimensionPixelSize2);
                textView.setFirstBaselineToTopHeight(dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i13) {
                p133g1.c.e(dimensionPixelSize3);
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
                    f.b(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    f.a.a(textView, i14, dimensionPixelSize);
                } else {
                    f.b(textView, Math.round(TypedValue.applyDimension(i14, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i13 = -1;
        dimensionPixelSize = -1.0f;
        i14 = i13;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i13) {
            p133g1.c.e(dimensionPixelSize2);
            textView.setFirstBaselineToTopHeight(dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i13) {
            p133g1.c.e(dimensionPixelSize3);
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
                f.b(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                f.a.a(textView, i14, dimensionPixelSize);
            } else {
                f.b(textView, Math.round(TypedValue.applyDimension(i14, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(Context context, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, p191j.a.f59966y);
        X x10 = new X(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f68906a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, x10);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            c.d(textView, string);
        }
        x10.g();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f68915j);
        }
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f68913h == null) {
            this.f68913h = new V();
        }
        V v9 = this.f68913h;
        v9.f68781a = colorStateList;
        v9.f68784d = colorStateList != null;
        this.f68907b = v9;
        this.f68908c = v9;
        this.f68909d = v9;
        this.f68910e = v9;
        this.f68911f = v9;
        this.f68912g = v9;
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f68913h == null) {
            this.f68913h = new V();
        }
        V v9 = this.f68913h;
        v9.f68782b = mode;
        v9.f68783c = mode != null;
        this.f68907b = v9;
        this.f68908c = v9;
        this.f68909d = v9;
        this.f68910e = v9;
        this.f68911f = v9;
        this.f68912g = v9;
    }

    public final void j(Context context, X x10) {
        String string;
        int i10 = this.f68915j;
        TypedArray typedArray = x10.f68786b;
        this.f68915j = typedArray.getInt(2, i10);
        int i11 = typedArray.getInt(11, -1);
        this.f68916k = i11;
        if (i11 != -1) {
            this.f68915j &= 2;
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f68917m = false;
                int i12 = typedArray.getInt(1, 1);
                if (i12 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i12 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i13 = typedArray.hasValue(12) ? 12 : 10;
        int i14 = this.f68916k;
        int i15 = this.f68915j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceD = x10.d(i13, this.f68915j, new a(i14, i15, new WeakReference(this.f68906a)));
                if (typefaceD != null) {
                    if (this.f68916k != -1) {
                        this.l = d.a(Typeface.create(typefaceD, 0), this.f68916k, (this.f68915j & 2) != 0);
                    } else {
                        this.l = typefaceD;
                    }
                }
                this.f68917m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i13)) == null) {
            return;
        }
        if (this.f68916k != -1) {
            this.l = d.a(Typeface.create(string, 0), this.f68916k, (this.f68915j & 2) != 0);
        } else {
            this.l = Typeface.create(string, this.f68915j);
        }
    }

    /* JADX INFO: renamed from: q.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f68918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f68919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f68920c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f68918a = i10;
            this.f68919b = i11;
            this.f68920c = weakReference;
        }

        @Override // m2.g.c
        public final void c(Typeface typeface) {
            int i10 = this.f68918a;
            if (i10 != -1) {
                typeface = d.a(typeface, i10, (this.f68919b & 2) != 0);
            }
            C5745y c5745y = C5745y.this;
            if (c5745y.f68917m) {
                c5745y.l = typeface;
                TextView textView = (TextView) this.f68920c.get();
                if (textView != null) {
                    if (textView.isAttachedToWindow()) {
                        textView.post(new RunnableC5746z(textView, typeface, c5745y.f68915j));
                    } else {
                        textView.setTypeface(typeface, c5745y.f68915j);
                    }
                }
            }
        }

        @Override // m2.g.c
        public final void b(int i10) {
        }
    }
}
