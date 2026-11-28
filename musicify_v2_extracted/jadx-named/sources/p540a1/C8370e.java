package p540a1;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import la.C20236f0;
import p438V0.AbstractC6974U;
import p438V0.C6982b;
import p438V0.C6992g;
import p438V0.C6996i;
import p438V0.C6998j;
import p438V0.C7000k;
import p438V0.C7018z;
import p478X0.InterfaceC7568e;

/* JADX INFO: renamed from: a1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8370e extends AbstractC8377l {

    /* JADX INFO: renamed from: i */
    public final C8375j f29057i;

    /* JADX INFO: renamed from: j */
    public final C6996i f29058j;

    /* JADX INFO: renamed from: k */
    public C6992g f29059k;

    public C8370e(C8375j c8375j, AbstractC6974U abstractC6974U) {
        super(abstractC6974U);
        this.f29057i = c8375j;
        this.f29058j = C6998j.m9441a();
    }

    @Override // p540a1.AbstractC8377l
    /* JADX INFO: renamed from: a */
    public final void mo10893a(InterfaceC7568e interfaceC7568e, long j10, long j11, C7000k c7000k) {
        C6992g c6992gM16727b;
        C8375j c8375j = this.f29057i;
        float fMo6312A1 = interfaceC7568e.mo6312A1(c8375j.f29074a);
        float fMo6312A2 = interfaceC7568e.mo6312A1(c8375j.f29075b);
        C6996i c6996i = this.f29058j;
        if (c7000k != null) {
            float f10 = 2;
            float f11 = (f10 * fMo6312A2) + (fMo6312A1 * f10);
            c6992gM16727b = C13017o.m16727b((int) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32)) + f11), (int) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L)) + f11), 1);
            C6982b c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
            if (fMo6312A2 > 0.0f) {
                float f12 = fMo6312A1 + fMo6312A2;
                c6982bM26720b.mo9406a(f12, f12);
                c6982bM26720b.mo9420o(c7000k, c6996i);
                C8367b.m10891a(c6996i, 0, fMo6312A1 > 0.0f ? C8368c.m10892a(fMo6312A1) : null, 3);
                c6996i.m9440p(fMo6312A2 * 2.0f);
                Unit unit = Unit.f64582a;
                c6982bM26720b.mo9420o(c7000k, c6996i);
            } else {
                C8367b.m10891a(c6996i, 0, fMo6312A1 > 0.0f ? C8368c.m10892a(fMo6312A1) : null, 11);
                c6982bM26720b.mo9406a(fMo6312A1, fMo6312A1);
                c6982bM26720b.mo9420o(c7000k, c6996i);
            }
        } else {
            float f13 = 2;
            float f14 = (fMo6312A2 * f13) + (fMo6312A1 * f13);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + f14;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + f14;
            c6992gM16727b = C13017o.m16727b((int) Math.ceil(fIntBitsToFloat), (int) Math.ceil(fIntBitsToFloat2), 1);
            C6982b c6982bM26720b2 = C20236f0.m26720b(c6992gM16727b);
            float f15 = fIntBitsToFloat - fMo6312A1;
            float f16 = fIntBitsToFloat2 - fMo6312A1;
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L));
            C8367b.m10891a(c6996i, 0, fMo6312A1 > 0.0f ? C8368c.m10892a(fMo6312A1) : null, 11);
            c6982bM26720b2.f23514a.drawRoundRect(fMo6312A1, fMo6312A1, f15, f16, fIntBitsToFloat3, fIntBitsToFloat4, c6996i.f23574a);
        }
        this.f29059k = c6992gM16727b;
    }

    @Override // p540a1.AbstractC8377l
    /* JADX INFO: renamed from: c */
    public final void mo10894c(InterfaceC7568e interfaceC7568e, long j10, C7000k c7000k, float f10, C7018z c7018z, int i10) {
        C6992g c6992g = this.f29059k;
        if (c6992g != null) {
            C8375j c8375j = this.f29057i;
            float f11 = -(interfaceC7568e.mo6312A1(c8375j.f29075b) + interfaceC7568e.mo6312A1(c8375j.f29074a));
            InterfaceC7568e.m10041U0(interfaceC7568e, c6992g, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), f10, c7018z, i10, 8);
        }
    }
}
