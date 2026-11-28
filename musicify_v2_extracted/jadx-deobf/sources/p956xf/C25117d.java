package p956xf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import p472We.C7477a;
import p758m2.C20565g;
import p903uj.AbstractC23577g;

/* JADX INFO: renamed from: xf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25117d {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f85684a;

    /* JADX INFO: renamed from: b */
    public final String f85685b;

    /* JADX INFO: renamed from: c */
    public final int f85686c;

    /* JADX INFO: renamed from: d */
    public final int f85687d;

    /* JADX INFO: renamed from: e */
    public final float f85688e;

    /* JADX INFO: renamed from: f */
    public final float f85689f;

    /* JADX INFO: renamed from: g */
    public final float f85690g;

    /* JADX INFO: renamed from: h */
    public final boolean f85691h;

    /* JADX INFO: renamed from: i */
    public final float f85692i;

    /* JADX INFO: renamed from: j */
    public final ColorStateList f85693j;

    /* JADX INFO: renamed from: k */
    public float f85694k;

    /* JADX INFO: renamed from: l */
    public final int f85695l;

    /* JADX INFO: renamed from: m */
    public boolean f85696m = false;

    /* JADX INFO: renamed from: n */
    public Typeface f85697n;

    /* JADX INFO: renamed from: xf.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C20565g.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC23577g f85698a;

        public a(AbstractC23577g abstractC23577g) {
            this.f85698a = abstractC23577g;
        }

        @Override // p758m2.C20565g.c
        /* JADX INFO: renamed from: b */
        public final void mo27115b(int i10) {
            C25117d.this.f85696m = true;
            this.f85698a.mo22322a(i10);
        }

        @Override // p758m2.C20565g.c
        /* JADX INFO: renamed from: c */
        public final void mo27116c(Typeface typeface) {
            C25117d c25117d = C25117d.this;
            c25117d.f85697n = Typeface.create(typeface, c25117d.f85686c);
            c25117d.f85696m = true;
            this.f85698a.mo22323b(c25117d.f85697n, false);
        }
    }

    public C25117d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, C7477a.f25363X);
        this.f85694k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f85693j = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 3);
        C25116c.m31232a(context, typedArrayObtainStyledAttributes, 4);
        C25116c.m31232a(context, typedArrayObtainStyledAttributes, 5);
        this.f85686c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f85687d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i11 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f85695l = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
        this.f85685b = typedArrayObtainStyledAttributes.getString(i11);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f85684a = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 6);
        this.f85688e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f85689f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f85690g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, C7477a.f25346G);
        this.f85691h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f85692i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final void m31237a() {
        String str;
        Typeface typeface = this.f85697n;
        int i10 = this.f85686c;
        if (typeface == null && (str = this.f85685b) != null) {
            this.f85697n = Typeface.create(str, i10);
        }
        if (this.f85697n == null) {
            int i11 = this.f85687d;
            if (i11 == 1) {
                this.f85697n = Typeface.SANS_SERIF;
            } else if (i11 == 2) {
                this.f85697n = Typeface.SERIF;
            } else if (i11 != 3) {
                this.f85697n = Typeface.DEFAULT;
            } else {
                this.f85697n = Typeface.MONOSPACE;
            }
            this.f85697n = Typeface.create(this.f85697n, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Typeface m31238b(Context context) {
        if (this.f85696m) {
            return this.f85697n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM27112a = C20565g.m27112a(context, this.f85695l);
                this.f85697n = typefaceM27112a;
                if (typefaceM27112a != null) {
                    this.f85697n = Typeface.create(typefaceM27112a, this.f85686c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        m31237a();
        this.f85696m = true;
        return this.f85697n;
    }

    /* JADX INFO: renamed from: c */
    public final void m31239c(Context context, AbstractC23577g abstractC23577g) {
        if (m31240d(context)) {
            m31238b(context);
        } else {
            m31237a();
        }
        int i10 = this.f85695l;
        if (i10 == 0) {
            this.f85696m = true;
        }
        if (this.f85696m) {
            abstractC23577g.mo22323b(this.f85697n, true);
            return;
        }
        try {
            a aVar = new a(abstractC23577g);
            ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
            if (context.isRestricted()) {
                aVar.m27114a(-4);
            } else {
                C20565g.m27113b(context, i10, new TypedValue(), 0, aVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f85696m = true;
            abstractC23577g.mo22322a(1);
        } catch (Exception unused2) {
            this.f85696m = true;
            abstractC23577g.mo22322a(-3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31240d(Context context) {
        Typeface typefaceM27113b = null;
        int i10 = this.f85695l;
        if (i10 != 0) {
            ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
            if (!context.isRestricted()) {
                typefaceM27113b = C20565g.m27113b(context, i10, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceM27113b != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m31241e(Context context, TextPaint textPaint, AbstractC23577g abstractC23577g) {
        m31242f(context, textPaint, abstractC23577g);
        ColorStateList colorStateList = this.f85693j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f85684a;
        textPaint.setShadowLayer(this.f85690g, this.f85688e, this.f85689f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: f */
    public final void m31242f(Context context, TextPaint textPaint, AbstractC23577g abstractC23577g) {
        if (m31240d(context)) {
            m31243g(context, textPaint, m31238b(context));
            return;
        }
        m31237a();
        m31243g(context, textPaint, this.f85697n);
        m31239c(context, new C25118e(this, context, textPaint, abstractC23577g));
    }

    /* JADX INFO: renamed from: g */
    public final void m31243g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM31244a = C25119f.m31244a(context.getResources().getConfiguration(), typeface);
        if (typefaceM31244a != null) {
            typeface = typefaceM31244a;
        }
        textPaint.setTypeface(typeface);
        int i10 = (~typeface.getStyle()) & this.f85686c;
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f85694k);
        if (this.f85691h) {
            textPaint.setLetterSpacing(this.f85692i);
        }
    }
}
