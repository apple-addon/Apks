package J1;

import Ei.N;
import U0.e;
import V0.C2545k;
import V0.C2547m;
import V0.U;
import V0.X;
import X0.f;
import X0.i;
import X0.j;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p507z1.C7024l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7024l f7849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f7853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O1.c f7854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7856h;

    public b(C7024l c7024l, float f10, float f11, float f12, float f13, f fVar, O1.c cVar, float f14) {
        this.f7849a = c7024l;
        this.f7850b = f10;
        this.f7851c = f11;
        this.f7852d = f13;
        this.f7853e = fVar;
        this.f7854f = cVar;
        int iB = p347qi.a.b(f10 + f12);
        this.f7855g = iB;
        this.f7856h = p347qi.a.b(f14) - iB;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(final Canvas canvas, final Paint paint, int i10, final int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        Paint.Cap cap;
        Paint.Join join;
        if (canvas == null) {
            return;
        }
        final float f10 = (i12 + i14) / 2.0f;
        int i17 = i10 - this.f7855g;
        if (i17 < 0) {
            i17 = 0;
        }
        final int i18 = i17;
        l.e(charSequence, "null cannot be cast to non-null type android.text.Spanned");
        if (((Spanned) charSequence).getSpanStart(this) != i15 || paint == null) {
            return;
        }
        Paint.Style style = paint.getStyle();
        i iVar = i.f25382a;
        f fVar = this.f7853e;
        Integer numValueOf = null;
        if (l.c(fVar, iVar)) {
            paint.setStyle(Paint.Style.FILL);
        } else {
            if (!(fVar instanceof j)) {
                throw new n();
            }
            paint.setStyle(Paint.Style.STROKE);
            j jVar = (j) fVar;
            paint.setStrokeWidth(jVar.f25383a);
            paint.setStrokeMiter(jVar.f25384b);
            int i19 = jVar.f25385c;
            if (i19 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i19 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i19 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            paint.setStrokeCap(cap);
            int i20 = jVar.f25386d;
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
        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f7850b)) << 32) | (((long) Float.floatToRawIntBits(this.f7851c)) & 4294967295L);
        p308oi.a aVar = new p308oi.a() { // from class: J1.a
            @Override // p308oi.a
            public final Object invoke() {
                b bVar = this.f7842a;
                int i21 = i11;
                U uA = bVar.f7849a.a(jFloatToRawIntBits, i21 > 0 ? O1.n.Ltr : O1.n.Rtl, bVar.f7854f);
                float f11 = i18;
                boolean z11 = uA instanceof U.a;
                Canvas canvas2 = canvas;
                Paint paint2 = paint;
                float f12 = f10;
                if (z11) {
                    canvas2.save();
                    C2545k c2545k = ((U.a) uA).f23205a;
                    U0.d dVarA = c2545k.a();
                    canvas2.translate(f11, f12 - ((dVarA.f21748d - dVarA.f21746b) / 2.0f));
                    if (c2545k == null) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    canvas2.drawPath(c2545k.f23283a, paint2);
                    canvas2.restore();
                } else {
                    e eVar = ((U.c) uA).f23207a;
                    if (N.f(eVar)) {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.f21753e >> 32));
                        canvas2.drawRoundRect(f11, f12 - (eVar.a() / 2.0f), (eVar.b() * i21) + f11, (eVar.a() / 2.0f) + f12, fIntBitsToFloat, fIntBitsToFloat, paint2);
                    } else {
                        C2545k c2545kA = C2547m.a();
                        c2545kA.A(eVar, X.a.CounterClockwise);
                        canvas2.save();
                        canvas2.translate(f11, f12 - (eVar.a() / 2.0f));
                        canvas2.drawPath(c2545kA.f23283a, paint2);
                        canvas2.restore();
                    }
                }
                return Unit.f62964a;
            }
        };
        float f11 = this.f7852d;
        if (!Float.isNaN(f11)) {
            numValueOf = Integer.valueOf(paint.getAlpha());
            paint.setAlpha((int) Math.rint(f11 * 255.0f));
        }
        aVar.invoke();
        if (numValueOf != null) {
            paint.setAlpha(numValueOf.intValue());
        }
        paint.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z10) {
        int i10 = this.f7856h;
        if (i10 >= 0) {
            return 0;
        }
        return Math.abs(i10);
    }
}
