package p004a1;

import V0.C2536b;
import V0.C2541g;
import V0.C2543i;
import V0.C2544j;
import V0.C2545k;
import V0.C2559z;
import V0.U;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f28649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2543i f28650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C2541g f28651k;

    public e(j jVar, U u9) {
        super(u9);
        this.f28649i = jVar;
        this.f28650j = C2544j.a();
    }

    @Override // p004a1.l
    public final void a(X0.e eVar, long j10, long j11, C2545k c2545k) {
        C2541g c2541gB;
        j jVar = this.f28649i;
        float fA1 = eVar.A1(jVar.f28666a);
        float fA2 = eVar.A1(jVar.f28667b);
        C2543i c2543i = this.f28650j;
        if (c2545k != null) {
            float f10 = 2;
            float f11 = (f10 * fA2) + (fA1 * f10);
            c2541gB = o.b((int) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32)) + f11), (int) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L)) + f11), 1);
            C2536b c2536bB = C5335f0.b(c2541gB);
            if (fA2 > 0.0f) {
                float f12 = fA1 + fA2;
                c2536bB.a(f12, f12);
                c2536bB.o(c2545k, c2543i);
                b.a(c2543i, 0, fA1 > 0.0f ? c.a(fA1) : null, 3);
                c2543i.p(fA2 * 2.0f);
                Unit unit = Unit.f62964a;
                c2536bB.o(c2545k, c2543i);
            } else {
                b.a(c2543i, 0, fA1 > 0.0f ? c.a(fA1) : null, 11);
                c2536bB.a(fA1, fA1);
                c2536bB.o(c2545k, c2543i);
            }
        } else {
            float f13 = 2;
            float f14 = (fA2 * f13) + (fA1 * f13);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + f14;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + f14;
            c2541gB = o.b((int) Math.ceil(fIntBitsToFloat), (int) Math.ceil(fIntBitsToFloat2), 1);
            C2536b c2536bB2 = C5335f0.b(c2541gB);
            float f15 = fIntBitsToFloat - fA1;
            float f16 = fIntBitsToFloat2 - fA1;
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L));
            b.a(c2543i, 0, fA1 > 0.0f ? c.a(fA1) : null, 11);
            c2536bB2.f23214a.drawRoundRect(fA1, fA1, f15, f16, fIntBitsToFloat3, fIntBitsToFloat4, c2543i.f23273a);
        }
        this.f28651k = c2541gB;
    }

    @Override // p004a1.l
    public final void c(X0.e eVar, long j10, C2545k c2545k, float f10, C2559z c2559z, int i10) {
        C2541g c2541g = this.f28651k;
        if (c2541g != null) {
            j jVar = this.f28649i;
            float f11 = -(eVar.A1(jVar.f28667b) + eVar.A1(jVar.f28666a));
            X0.e.U0(eVar, c2541g, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), f10, c2559z, i10, 8);
        }
    }
}
