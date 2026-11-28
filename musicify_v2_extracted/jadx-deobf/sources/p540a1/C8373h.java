package p540a1;

import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import la.C20236f0;
import p349Qd.C4787b;
import p419U0.C6541a;
import p419U0.C6544d;
import p438V0.AbstractC6974U;
import p438V0.C6982b;
import p438V0.C6992g;
import p438V0.C6996i;
import p438V0.C6998j;
import p438V0.C7000k;
import p438V0.C7015w;
import p438V0.C7018z;
import p478X0.InterfaceC7568e;

/* JADX INFO: renamed from: a1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8373h extends AbstractC8377l {

    /* JADX INFO: renamed from: i */
    public final C8375j f29068i;

    /* JADX INFO: renamed from: j */
    public final C6996i f29069j;

    /* JADX INFO: renamed from: k */
    public C7015w f29070k;

    public C8373h(C8375j c8375j, AbstractC6974U abstractC6974U) {
        super(abstractC6974U);
        this.f29068i = c8375j;
        this.f29069j = C6998j.m9441a();
    }

    @Override // p540a1.AbstractC8377l
    /* JADX INFO: renamed from: a */
    public final void mo10893a(InterfaceC7568e interfaceC7568e, long j10, long j11, C7000k c7000k) {
        C7015w c7015w;
        C6992g c6992gM16727b;
        C8375j c8375j = this.f29068i;
        float fMo6312A1 = interfaceC7568e.mo6312A1(c8375j.f29074a);
        float fMo6312A2 = interfaceC7568e.mo6312A1(c8375j.f29075b);
        long j12 = c8375j.f29076c;
        float fMo6312A3 = interfaceC7568e.mo6312A1(Float.intBitsToFloat((int) (j12 >> 32)));
        float fMo6312A4 = interfaceC7568e.mo6312A1(Float.intBitsToFloat((int) (j12 & 4294967295L)));
        C6996i c6996i = this.f29069j;
        if (c7000k != null) {
            int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32)));
            int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L)));
            if (fMo6312A2 > 0.0f) {
                C6544d c6544dM9442a = c7000k.m9442a();
                float f10 = c6544dM9442a.f22023c - c6544dM9442a.f22021a;
                float f11 = c6544dM9442a.f22024d - c6544dM9442a.f22022b;
                c6992gM16727b = C13017o.m16727b((int) Math.ceil(f10), (int) Math.ceil(f11), 1);
                C6982b c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
                c6982bM26720b.mo9420o(c7000k, c6996i);
                c6982bM26720b.mo9411f(0.0f, 0.0f, f10, f11, 1);
                C8367b.m10891a(c6996i, 0, null, 5);
                c6996i.m9440p(2.0f * fMo6312A2);
                Unit unit = Unit.f64582a;
                c6982bM26720b.mo9420o(c7000k, c6996i);
            } else {
                c6992gM16727b = null;
            }
            int iCeil3 = ((int) Math.ceil(fMo6312A1)) * 2;
            C6992g c6992gM16727b2 = C13017o.m16727b(iCeil + iCeil3, iCeil2 + iCeil3, 1);
            C6982b c6982bM26720b2 = C20236f0.m26720b(c6992gM16727b2);
            Bitmap bitmap = c6992gM16727b2.f23555a;
            if (c6992gM16727b != null) {
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                C8367b.m10891a(c6996i, 0, null, 15);
                c6982bM26720b2.f23514a.drawRect(0.0f, 0.0f, width, height, c6996i.f23574a);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMo6312A4)) & 4294967295L) | (((long) Float.floatToRawIntBits(fMo6312A3)) << 32);
                C8367b.m10891a(c6996i, 11, fMo6312A1 > 0 ? C8368c.m10892a(fMo6312A1) : null, 9);
                c6982bM26720b2.mo9413h(c6992gM16727b, jFloatToRawIntBits, c6996i);
                c7015w = new C7015w(C4787b.m7059c(c6992gM16727b2));
            } else {
                c6982bM26720b2.save();
                c6982bM26720b2.mo9406a(fMo6312A3, fMo6312A4);
                C8367b.m10891a(c6996i, 0, fMo6312A1 > r15 ? C8368c.m10892a(fMo6312A1) : null, 11);
                c6982bM26720b2.mo9420o(c7000k, c6996i);
                c6982bM26720b2.mo9412g();
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                C8367b.m10891a(c6996i, 11, null, 13);
                c6982bM26720b2.f23514a.drawRect(0.0f, 0.0f, width2, height2, c6996i.f23574a);
                c7015w = new C7015w(C4787b.m7059c(c6992gM16727b2));
            }
        } else {
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            C6992g c6992gM16727b3 = C13017o.m16727b((int) Math.ceil(Float.intBitsToFloat(i10)), (int) Math.ceil(Float.intBitsToFloat(i11)), 1);
            C6982b c6982bM26720b3 = C20236f0.m26720b(c6992gM16727b3);
            float f12 = fMo6312A3 + fMo6312A2;
            float f13 = fMo6312A4 + fMo6312A2;
            float fMax = Math.max(f12, (Float.intBitsToFloat(i10) + fMo6312A3) - fMo6312A2);
            float fMax2 = Math.max(f13, (Float.intBitsToFloat(i11) + fMo6312A4) - fMo6312A2);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
            C8367b.m10891a(c6996i, 0, fMo6312A1 > 0.0f ? C8368c.m10892a(fMo6312A1) : null, 11);
            c6982bM26720b3.f23514a.drawRoundRect(f12, f13, fMax, fMax2, fIntBitsToFloat, fIntBitsToFloat2, c6996i.f23574a);
            Bitmap bitmap2 = c6992gM16727b3.f23555a;
            float width3 = bitmap2.getWidth();
            float height3 = bitmap2.getHeight();
            C8367b.m10891a(c6996i, 11, null, 13);
            c6982bM26720b3.f23514a.drawRect(0.0f, 0.0f, width3, height3, c6996i.f23574a);
            c7015w = new C7015w(C4787b.m7059c(c6992gM16727b3));
        }
        this.f29070k = c7015w;
    }

    @Override // p540a1.AbstractC8377l
    /* JADX INFO: renamed from: c */
    public final void mo10894c(InterfaceC7568e interfaceC7568e, long j10, C7000k c7000k, float f10, C7018z c7018z, int i10) {
        C7015w c7015w = this.f29070k;
        if (c7015w != null) {
            C8375j c8375j = this.f29068i;
            c8375j.getClass();
            if (c7000k != null) {
                InterfaceC7568e.m10036A(interfaceC7568e, c7000k, c7015w, f10, null, c7018z, i10, 8);
            } else if (C6541a.m8806a(j10, 0L)) {
                InterfaceC7568e.m10037J1(interfaceC7568e, c7015w, 0L, 0L, f10, null, c7018z, i10, 22);
            } else {
                InterfaceC7568e.m10039O1(interfaceC7568e, c7015w, 0L, 0L, j10, f10, null, c7018z, c8375j.f29077d, 38);
            }
        }
    }
}
