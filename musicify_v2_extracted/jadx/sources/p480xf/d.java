package p480xf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import p253m2.g;
import p426uj.AbstractC6315g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f83828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f83829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f83831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f83832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f83833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f83834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f83835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f83836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f83837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f83838k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f83839m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f83840n;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC6315g f83841a;

        public a(AbstractC6315g abstractC6315g) {
            this.f83841a = abstractC6315g;
        }

        @Override // m2.g.c
        public final void b(int i10) {
            d.this.f83839m = true;
            this.f83841a.a(i10);
        }

        @Override // m2.g.c
        public final void c(Typeface typeface) {
            d dVar = d.this;
            dVar.f83840n = Typeface.create(typeface, dVar.f83830c);
            dVar.f83839m = true;
            this.f83841a.b(dVar.f83840n, false);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, We.a.f25028X);
        this.f83838k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f83837j = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f83830c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f83831d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i11 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.l = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
        this.f83829b = typedArrayObtainStyledAttributes.getString(i11);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f83828a = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f83832e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f83833f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f83834g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, We.a.f25011G);
        this.f83835h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f83836i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f83840n;
        int i10 = this.f83830c;
        if (typeface == null && (str = this.f83829b) != null) {
            this.f83840n = Typeface.create(str, i10);
        }
        if (this.f83840n == null) {
            int i11 = this.f83831d;
            if (i11 == 1) {
                this.f83840n = Typeface.SANS_SERIF;
            } else if (i11 == 2) {
                this.f83840n = Typeface.SERIF;
            } else if (i11 != 3) {
                this.f83840n = Typeface.DEFAULT;
            } else {
                this.f83840n = Typeface.MONOSPACE;
            }
            this.f83840n = Typeface.create(this.f83840n, i10);
        }
    }

    public final Typeface b(Context context) {
        if (this.f83839m) {
            return this.f83840n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = g.a(context, this.l);
                this.f83840n = typefaceA;
                if (typefaceA != null) {
                    this.f83840n = Typeface.create(typefaceA, this.f83830c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        a();
        this.f83839m = true;
        return this.f83840n;
    }

    public final void c(Context context, AbstractC6315g abstractC6315g) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i10 = this.l;
        if (i10 == 0) {
            this.f83839m = true;
        }
        if (this.f83839m) {
            abstractC6315g.b(this.f83840n, true);
            return;
        }
        try {
            a aVar = new a(abstractC6315g);
            ThreadLocal<TypedValue> threadLocal = g.f65057a;
            if (context.isRestricted()) {
                aVar.a(-4);
            } else {
                g.b(context, i10, new TypedValue(), 0, aVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f83839m = true;
            abstractC6315g.a(1);
        } catch (Exception unused2) {
            this.f83839m = true;
            abstractC6315g.a(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i10 = this.l;
        if (i10 != 0) {
            ThreadLocal<TypedValue> threadLocal = g.f65057a;
            if (!context.isRestricted()) {
                typefaceB = g.b(context, i10, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, AbstractC6315g abstractC6315g) {
        f(context, textPaint, abstractC6315g);
        ColorStateList colorStateList = this.f83837j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f83828a;
        textPaint.setShadowLayer(this.f83834g, this.f83832e, this.f83833f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, AbstractC6315g abstractC6315g) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f83840n);
        c(context, new e(this, context, textPaint, abstractC6315g));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = f.a(context.getResources().getConfiguration(), typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = (~typeface.getStyle()) & this.f83830c;
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f83838k);
        if (this.f83835h) {
            textPaint.setLetterSpacing(this.f83836i);
        }
    }
}
