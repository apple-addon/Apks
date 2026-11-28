package p004a1;

import Qd.b;
import U0.a;
import U0.d;
import V0.C2536b;
import V0.C2541g;
import V0.C2543i;
import V0.C2544j;
import V0.C2545k;
import V0.C2556w;
import V0.C2559z;
import V0.U;
import X0.e;
import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f28660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2543i f28661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C2556w f28662k;

    public h(j jVar, U u9) {
        super(u9);
        this.f28660i = jVar;
        this.f28661j = C2544j.a();
    }

    @Override // p004a1.l
    public final void a(e eVar, long j10, long j11, C2545k c2545k) {
        C2556w c2556w;
        C2541g c2541gB;
        j jVar = this.f28660i;
        float fA1 = eVar.A1(jVar.f28666a);
        float fA2 = eVar.A1(jVar.f28667b);
        long j12 = jVar.f28668c;
        float fA3 = eVar.A1(Float.intBitsToFloat((int) (j12 >> 32)));
        float fA4 = eVar.A1(Float.intBitsToFloat((int) (j12 & 4294967295L)));
        C2543i c2543i = this.f28661j;
        if (c2545k != null) {
            int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32)));
            int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L)));
            if (fA2 > 0.0f) {
                d dVarA = c2545k.a();
                float f10 = dVarA.f21747c - dVarA.f21745a;
                float f11 = dVarA.f21748d - dVarA.f21746b;
                c2541gB = o.b((int) Math.ceil(f10), (int) Math.ceil(f11), 1);
                C2536b c2536bB = C5335f0.b(c2541gB);
                c2536bB.o(c2545k, c2543i);
                c2536bB.f(0.0f, 0.0f, f10, f11, 1);
                b.a(c2543i, 0, null, 5);
                c2543i.p(2.0f * fA2);
                Unit unit = Unit.f62964a;
                c2536bB.o(c2545k, c2543i);
            } else {
                c2541gB = null;
            }
            int iCeil3 = ((int) Math.ceil(fA1)) * 2;
            C2541g c2541gB2 = o.b(iCeil + iCeil3, iCeil2 + iCeil3, 1);
            C2536b c2536bB2 = C5335f0.b(c2541gB2);
            Bitmap bitmap = c2541gB2.f23254a;
            if (c2541gB != null) {
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                b.a(c2543i, 0, null, 15);
                c2536bB2.f23214a.drawRect(0.0f, 0.0f, width, height, c2543i.f23273a);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fA4)) & 4294967295L) | (((long) Float.floatToRawIntBits(fA3)) << 32);
                b.a(c2543i, 11, fA1 > 0 ? c.a(fA1) : null, 9);
                c2536bB2.h(c2541gB, jFloatToRawIntBits, c2543i);
                c2556w = new C2556w(b.c(c2541gB2));
            } else {
                c2536bB2.save();
                c2536bB2.a(fA3, fA4);
                b.a(c2543i, 0, fA1 > r15 ? c.a(fA1) : null, 11);
                c2536bB2.o(c2545k, c2543i);
                c2536bB2.g();
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                b.a(c2543i, 11, null, 13);
                c2536bB2.f23214a.drawRect(0.0f, 0.0f, width2, height2, c2543i.f23273a);
                c2556w = new C2556w(b.c(c2541gB2));
            }
        } else {
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            C2541g c2541gB3 = o.b((int) Math.ceil(Float.intBitsToFloat(i10)), (int) Math.ceil(Float.intBitsToFloat(i11)), 1);
            C2536b c2536bB3 = C5335f0.b(c2541gB3);
            float f12 = fA3 + fA2;
            float f13 = fA4 + fA2;
            float fMax = Math.max(f12, (Float.intBitsToFloat(i10) + fA3) - fA2);
            float fMax2 = Math.max(f13, (Float.intBitsToFloat(i11) + fA4) - fA2);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
            b.a(c2543i, 0, fA1 > 0.0f ? c.a(fA1) : null, 11);
            c2536bB3.f23214a.drawRoundRect(f12, f13, fMax, fMax2, fIntBitsToFloat, fIntBitsToFloat2, c2543i.f23273a);
            Bitmap bitmap2 = c2541gB3.f23254a;
            float width3 = bitmap2.getWidth();
            float height3 = bitmap2.getHeight();
            b.a(c2543i, 11, null, 13);
            c2536bB3.f23214a.drawRect(0.0f, 0.0f, width3, height3, c2543i.f23273a);
            c2556w = new C2556w(b.c(c2541gB3));
        }
        this.f28662k = c2556w;
    }

    @Override // p004a1.l
    public final void c(e eVar, long j10, C2545k c2545k, float f10, C2559z c2559z, int i10) {
        C2556w c2556w = this.f28662k;
        if (c2556w != null) {
            j jVar = this.f28660i;
            jVar.getClass();
            if (c2545k != null) {
                e.A(eVar, c2545k, c2556w, f10, null, c2559z, i10, 8);
            } else if (a.a(j10, 0L)) {
                e.J1(eVar, c2556w, 0L, 0L, f10, null, c2559z, i10, 22);
            } else {
                e.O1(eVar, c2556w, 0L, 0L, j10, f10, null, c2559z, jVar.f28669d, 38);
            }
        }
    }
}
