package p193J1;

import ai.C8537n;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6544d;
import p419U0.C6545e;
import p438V0.AbstractC6974U;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.InterfaceC6977X;
import p478X0.AbstractC7569f;
import p478X0.C7572i;
import p478X0.C7573j;
import p803oi.InterfaceC21222a;
import p837qi.C22829a;
import p985z1.C25681l;

/* JADX INFO: renamed from: J1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2440b implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a */
    public final C25681l f7938a;

    /* JADX INFO: renamed from: b */
    public final float f7939b;

    /* JADX INFO: renamed from: c */
    public final float f7940c;

    /* JADX INFO: renamed from: d */
    public final float f7941d;

    /* JADX INFO: renamed from: e */
    public final AbstractC7569f f7942e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC4289c f7943f;

    /* JADX INFO: renamed from: g */
    public final int f7944g;

    /* JADX INFO: renamed from: h */
    public final int f7945h;

    public C2440b(C25681l c25681l, float f10, float f11, float f12, float f13, AbstractC7569f abstractC7569f, InterfaceC4289c interfaceC4289c, float f14) {
        this.f7938a = c25681l;
        this.f7939b = f10;
        this.f7940c = f11;
        this.f7941d = f13;
        this.f7942e = abstractC7569f;
        this.f7943f = interfaceC4289c;
        int iM29134b = C22829a.m29134b(f10 + f12);
        this.f7944g = iM29134b;
        this.f7945h = C22829a.m29134b(f14) - iM29134b;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(final Canvas canvas, final Paint paint, int i10, final int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        Paint.Cap cap;
        Paint.Join join;
        if (canvas == null) {
            return;
        }
        final float f10 = (i12 + i14) / 2.0f;
        int i17 = i10 - this.f7944g;
        if (i17 < 0) {
            i17 = 0;
        }
        final int i18 = i17;
        C19981l.m26523e(charSequence, "null cannot be cast to non-null type android.text.Spanned");
        if (((Spanned) charSequence).getSpanStart(this) != i15 || paint == null) {
            return;
        }
        Paint.Style style = paint.getStyle();
        C7572i c7572i = C7572i.f25725a;
        AbstractC7569f abstractC7569f = this.f7942e;
        Integer numValueOf = null;
        if (C19981l.m26521c(abstractC7569f, c7572i)) {
            paint.setStyle(Paint.Style.FILL);
        } else {
            if (!(abstractC7569f instanceof C7573j)) {
                throw new C8537n();
            }
            paint.setStyle(Paint.Style.STROKE);
            C7573j c7573j = (C7573j) abstractC7569f;
            paint.setStrokeWidth(c7573j.f25726a);
            paint.setStrokeMiter(c7573j.f25727b);
            int i19 = c7573j.f25728c;
            if (i19 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i19 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i19 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            paint.setStrokeCap(cap);
            int i20 = c7573j.f25729d;
            if (i20 == 0) {
                join = Paint.Join.MITER;
            } else if (i20 == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i20 == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            paint.setStrokeJoin(join);
            paint.setPathEffect(null);
        }
        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f7939b)) << 32) | (((long) Float.floatToRawIntBits(this.f7940c)) & 4294967295L);
        InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: J1.a
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                C2440b c2440b = this.f7931a;
                int i21 = i11;
                AbstractC6974U abstractC6974UMo4869a = c2440b.f7938a.mo4869a(jFloatToRawIntBits, i21 > 0 ? EnumC4300n.Ltr : EnumC4300n.Rtl, c2440b.f7943f);
                float f11 = i18;
                boolean z11 = abstractC6974UMo4869a instanceof AbstractC6974U.a;
                Canvas canvas2 = canvas;
                Paint paint2 = paint;
                float f12 = f10;
                if (z11) {
                    canvas2.save();
                    C7000k c7000k = ((AbstractC6974U.a) abstractC6974UMo4869a).f23505a;
                    C6544d c6544dM9442a = c7000k.m9442a();
                    canvas2.translate(f11, f12 - ((c6544dM9442a.f22024d - c6544dM9442a.f22022b) / 2.0f));
                    if (c7000k == null) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    canvas2.drawPath(c7000k.f23584a, paint2);
                    canvas2.restore();
                } else {
                    C6545e c6545e = ((AbstractC6974U.c) abstractC6974UMo4869a).f23507a;
                    if (C1118N.m1833f(c6545e)) {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (c6545e.f22029e >> 32));
                        canvas2.drawRoundRect(f11, f12 - (c6545e.m8830a() / 2.0f), (c6545e.m8831b() * i21) + f11, (c6545e.m8830a() / 2.0f) + f12, fIntBitsToFloat, fIntBitsToFloat, paint2);
                    } else {
                        C7000k c7000kM9449a = C7004m.m9449a();
                        c7000kM9449a.mo9386A(c6545e, InterfaceC6977X.a.CounterClockwise);
                        canvas2.save();
                        canvas2.translate(f11, f12 - (c6545e.m8830a() / 2.0f));
                        canvas2.drawPath(c7000kM9449a.f23584a, paint2);
                        canvas2.restore();
                    }
                }
                return Unit.f64582a;
            }
        };
        float f11 = this.f7941d;
        if (!Float.isNaN(f11)) {
            numValueOf = Integer.valueOf(paint.getAlpha());
            paint.setAlpha((int) Math.rint(f11 * 255.0f));
        }
        interfaceC21222a.invoke();
        if (numValueOf != null) {
            paint.setAlpha(numValueOf.intValue());
        }
        paint.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z10) {
        int i10 = this.f7945h;
        if (i10 >= 0) {
            return 0;
        }
        return Math.abs(i10);
    }
}
