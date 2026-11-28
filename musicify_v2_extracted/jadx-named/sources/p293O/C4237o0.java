package p293O;

import ai.C8541r;
import android.view.ViewConfiguration;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19964F;
import p118F9.C1362h;
import p128Fj.C1461j;
import p149Gj.C1725p;
import p152H1.C1865a;
import p170I.C2162x0;
import p179I8.C2316a;
import p195J3.C2535y;
import p210Ji.C2933e;
import p292Nj.C4059J0;
import p292Nj.C4061K0;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p295O1.InterfaceC4289c;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.C4686l;
import p419U0.C6543c;
import p683i1.C19072o;
import p683i1.C19081x;
import p703j1.C19261d;

/* JADX INFO: renamed from: O.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4237o0 {

    /* JADX INFO: renamed from: a */
    public final C4232m1 f14324a;

    /* JADX INFO: renamed from: b */
    public final C4242q f14325b;

    /* JADX INFO: renamed from: c */
    public final C4193Z0 f14326c;

    /* JADX INFO: renamed from: d */
    public InterfaceC4289c f14327d;

    /* JADX INFO: renamed from: e */
    public final C4677c f14328e = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);

    /* JADX INFO: renamed from: f */
    public boolean f14329f;

    /* JADX INFO: renamed from: g */
    public C4059J0 f14330g;

    /* JADX INFO: renamed from: h */
    public final C4142A0 f14331h;

    /* JADX INFO: renamed from: O.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f14332a;

        /* JADX INFO: renamed from: b */
        public final long f14333b;

        /* JADX INFO: renamed from: c */
        public final boolean f14334c;

        public a(long j10, long j11, boolean z10) {
            this.f14332a = j10;
            this.f14333b = j11;
            this.f14334c = z10;
        }

        /* JADX INFO: renamed from: a */
        public final a m6411a(a aVar) {
            return new a(C6543c.m8816f(this.f14332a, aVar.f14332a), Math.max(this.f14333b, aVar.f14333b), this.f14334c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C6543c.m8812b(this.f14332a, aVar.f14332a) && this.f14333b == aVar.f14333b && this.f14334c == aVar.f14334c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f14334c) + C1362h.m2292b(Long.hashCode(this.f14332a) * 31, 31, this.f14333b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MouseWheelScrollDelta(value=");
            sb2.append((Object) C6543c.m8818h(this.f14332a));
            sb2.append(", timeMillis=");
            sb2.append(this.f14333b);
            sb2.append(", shouldApplyImmediately=");
            return C2316a.m3648a(sb2, this.f14334c, ')');
        }
    }

    public C4237o0(C4232m1 c4232m1, C4242q c4242q, C4193Z0 c4193z0, InterfaceC4289c interfaceC4289c) {
        this.f14324a = c4232m1;
        this.f14325b = c4242q;
        this.f14326c = c4193z0;
        this.f14327d = interfaceC4289c;
        C4142A0 c4142a0 = new C4142A0();
        c4142a0.f13866a = new C19261d();
        c4142a0.f13867b = new C19261d();
        this.f14331h = c4142a0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0122, code lost:
    
        if (kotlin.Unit.f64582a == r10) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [O.o0$a, T] */
    /* JADX WARN: Type inference failed for: r0v8, types: [I.n, T] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6404a(C4237o0 c4237o0, C4232m1 c4232m1, a aVar, float f10, float f11, AbstractC18775c abstractC18775c) {
        C4246r0 c4246r0;
        C19961C c19961c;
        float f12;
        C4232m1 c4232m2;
        c4237o0.getClass();
        if (abstractC18775c instanceof C4246r0) {
            c4246r0 = (C4246r0) abstractC18775c;
            int i10 = c4246r0.f14406f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4246r0.f14406f = i10 - Integer.MIN_VALUE;
            } else {
                c4246r0 = new C4246r0(c4237o0, abstractC18775c);
            }
        } else {
            c4246r0 = new C4246r0(c4237o0, abstractC18775c);
        }
        C4246r0 c4246r1 = c4246r0;
        Object obj = c4246r1.f14404d;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4246r1.f14406f;
        if (i11 != 0) {
            if (i11 == 1) {
                f12 = c4246r1.f14403c;
                c19961c = c4246r1.f14402b;
                c4232m2 = c4246r1.f14401a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C19964F c19964fM4050a = C2535y.m4050a(obj);
        c19964fM4050a.f64587a = aVar;
        c4237o0.m6409f(aVar);
        a aVarM6406e = m6406e(c4237o0.f14328e);
        if (aVarM6406e != null) {
            c4237o0.m6409f(aVarM6406e);
            c19964fM4050a.f64587a = ((a) c19964fM4050a.f64587a).m6411a(aVarM6406e);
        }
        C19961C c19961c2 = new C19961C();
        float fM6392g = c4232m1.m6392g(c4232m1.m6390e(((a) c19964fM4050a.f64587a).f14332a));
        c19961c2.f64584a = fM6392g;
        if (C4231m0.m6385a(fM6392g)) {
            return Unit.f64582a;
        }
        C19964F c19964f = new C19964F();
        c19964f.f64587a = C1725p.m2942b(0.0f, 0.0f, 30);
        C4252t0 c4252t0 = new C4252t0(c19961c2, c19964f, c19964fM4050a, f10, c4237o0, f11, c4232m1, null);
        c4246r1.f14401a = c4232m1;
        c4246r1.f14402b = c19961c2;
        c4246r1.f14403c = f11;
        c4246r1.f14406f = 1;
        if (c4237o0.m6410g(c4232m1, c4252t0, c4246r1) != obj2) {
            c19961c = c19961c2;
            f12 = f11;
            c4232m2 = c4232m1;
        }
        return obj2;
        C4142A0 c4142a0 = c4237o0.f14331h;
        long jM4756b = C2933e.m4756b(((C19261d) c4142a0.f13866a).m25617b(Float.MAX_VALUE), ((C19261d) c4142a0.f13867b).m25617b(Float.MAX_VALUE));
        if (jM4756b == 0) {
            float fM6389d = c4232m2.m6389d(Math.signum(c19961c.f64584a)) * Math.min(Math.abs(c19961c.f64584a) / 100, f12) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            if (fM6389d == 0.0f) {
                jM4756b = 0;
            } else {
                jM4756b = c4232m2.f14271d == EnumC4150D0.Horizontal ? C2933e.m4756b(fM6389d, 0.0f) : C2933e.m4756b(0.0f, fM6389d);
            }
        }
        c4246r1.f14401a = null;
        c4246r1.f14402b = null;
        c4246r1.f14406f = 2;
        C4196a1 c4196a1 = (C4196a1) c4237o0.f14326c.f64591a;
        C4101g.m6221c(c4196a1.f14109m0.m25101c(), null, null, new C4199b1(c4196a1, jM4756b, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [I.n, T] */
    /* JADX WARN: Type inference failed for: r3v3, types: [O.o0$a, T] */
    /* JADX INFO: renamed from: b */
    public static final Object m6405b(C4237o0 c4237o0, C19964F c19964f, C19961C c19961c, C4232m1 c4232m1, C19964F c19964f2, long j10, AbstractC18775c abstractC18775c) {
        C4255u0 c4255u0;
        C4232m1 c4232m2;
        C19964F c19964f3;
        C19964F c19964f4;
        C19961C c19961c2;
        boolean z10;
        if (abstractC18775c instanceof C4255u0) {
            c4255u0 = (C4255u0) abstractC18775c;
            int i10 = c4255u0.f14448g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4255u0.f14448g = i10 - Integer.MIN_VALUE;
            } else {
                c4255u0 = new C4255u0(abstractC18775c);
            }
        } else {
            c4255u0 = new C4255u0(abstractC18775c);
        }
        Object objM6185d = c4255u0.f14447f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4255u0.f14448g;
        if (i11 == 0) {
            C8541r.m11034b(objM6185d);
            if (j10 < 0) {
                return Boolean.FALSE;
            }
            C4258v0 c4258v0 = new C4258v0(c4237o0, null);
            c4255u0.f14442a = c4237o0;
            c4255u0.f14443b = c19964f;
            c4255u0.f14444c = c19961c;
            c4232m2 = c4232m1;
            c4255u0.f14445d = c4232m2;
            c19964f3 = c19964f2;
            c4255u0.f14446e = c19964f3;
            c4255u0.f14448g = 1;
            objM6185d = C4076S0.m6185d(j10, c4258v0, c4255u0);
            if (objM6185d == enumC18475a) {
                return enumC18475a;
            }
            c19964f4 = c19964f;
            c19961c2 = c19961c;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C19964F c19964f5 = c4255u0.f14446e;
            C4232m1 c4232m3 = c4255u0.f14445d;
            c19961c2 = c4255u0.f14444c;
            c19964f4 = c4255u0.f14443b;
            C4237o0 c4237o1 = c4255u0.f14442a;
            C8541r.m11034b(objM6185d);
            c19964f3 = c19964f5;
            c4232m2 = c4232m3;
            c4237o0 = c4237o1;
        }
        a aVar = (a) objM6185d;
        if (aVar != null) {
            boolean z11 = ((a) c19964f4.f64587a).f14334c;
            long j11 = aVar.f14332a;
            c19964f4.f64587a = new a(j11, aVar.f14333b, z11);
            c19961c2.f64584a = c4232m2.m6394i(c4232m2.m6390e(j11));
            c19964f3.f64587a = C1725p.m2942b(0.0f, 0.0f, 30);
            c4237o0.m6409f(aVar);
            z10 = !C4231m0.m6385a(c19961c2.f64584a);
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: e */
    public static a m6406e(C4677c c4677c) {
        a aVar = null;
        C1461j c1461jM16764l = C13019q.m16764l(new C4264x0(new C2162x0(c4677c, 1), null));
        while (c1461jM16764l.hasNext()) {
            a aVarM6411a = (a) c1461jM16764l.next();
            if (aVar != null) {
                aVarM6411a = aVar.m6411a(aVarM6411a);
            }
            aVar = aVarM6411a;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public final float m6407c(InterfaceC4145B0 interfaceC4145B0, float f10) {
        C4232m1 c4232m1 = this.f14324a;
        return c4232m1.m6392g(c4232m1.m6390e(interfaceC4145B0.mo6306a(c4232m1.m6393h(c4232m1.m6389d(f10)))));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: d */
    public final boolean m6408d(C19072o c19072o, long j10) {
        long j11;
        ViewConfiguration viewConfiguration = this.f14325b.f14357a;
        float f10 = -viewConfiguration.getScaledVerticalScrollFactor();
        float f11 = -viewConfiguration.getScaledHorizontalScrollFactor();
        ?? r10 = c19072o.f61080a;
        C6543c c6543c = new C6543c(0L);
        int size = ((Collection) r10).size();
        boolean zMo4866d = false;
        int i10 = 0;
        while (true) {
            j11 = c6543c.f22019a;
            if (i10 >= size) {
                break;
            }
            c6543c = new C6543c(C6543c.m8816f(j11, ((C19081x) r10.get(i10)).f61102j));
            i10++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 >> 32)) * f11)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) * f10)) & 4294967295L);
        C4232m1 c4232m1 = this.f14324a;
        float fM6394i = c4232m1.m6394i(c4232m1.m6390e(jFloatToRawIntBits));
        if (fM6394i != 0.0f) {
            zMo4866d = fM6394i > 0.0f ? c4232m1.f14268a.mo4866d() : c4232m1.f14268a.mo4865c();
        }
        return zMo4866d ? !(this.f14328e.mo6950e(new a(jFloatToRawIntBits, ((C19081x) C10083v.m14446b0(c19072o.f61080a)).f61094b, false)) instanceof C4686l.b) : this.f14329f;
    }

    /* JADX INFO: renamed from: f */
    public final void m6409f(a aVar) {
        long j10 = aVar.f14333b;
        C4142A0 c4142a0 = this.f14331h;
        c4142a0.getClass();
        long j11 = aVar.f14332a;
        ((C19261d) c4142a0.f13866a).m25616a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        ((C19261d) c4142a0.f13867b).m25616a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m6410g(C4232m1 c4232m1, C4252t0 c4252t0, AbstractC18775c abstractC18775c) {
        C4267y0 c4267y0;
        if (abstractC18775c instanceof C4267y0) {
            c4267y0 = (C4267y0) abstractC18775c;
            int i10 = c4267y0.f14502c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4267y0.f14502c = i10 - Integer.MIN_VALUE;
            } else {
                c4267y0 = new C4267y0(this, abstractC18775c);
            }
        } else {
            c4267y0 = new C4267y0(this, abstractC18775c);
        }
        Object obj = c4267y0.f14500a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4267y0.f14502c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            this.f14329f = true;
            C4270z0 c4270z0 = new C4270z0(c4232m1, c4252t0, null);
            c4267y0.f14502c = 1;
            C4061K0 c4061k0 = new C4061K0(c4267y0, c4267y0.getContext());
            if (C1865a.m3096l(c4061k0, true, c4061k0, c4270z0) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f14329f = false;
        return Unit.f64582a;
    }
}
