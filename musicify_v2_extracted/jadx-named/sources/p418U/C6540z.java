package p418U;

import bi.C10083v;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p295O1.InterfaceC4289c;
import p457W.C7350s;
import p757m1.AbstractC20507a;
import p757m1.InterfaceC20473H0;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6540z implements InterfaceC6537w, InterfaceC20510b0 {

    /* JADX INFO: renamed from: a */
    public final C6498A f21998a;

    /* JADX INFO: renamed from: b */
    public final int f21999b;

    /* JADX INFO: renamed from: c */
    public final boolean f22000c;

    /* JADX INFO: renamed from: d */
    public final float f22001d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20510b0 f22002e;

    /* JADX INFO: renamed from: f */
    public final float f22003f;

    /* JADX INFO: renamed from: g */
    public final boolean f22004g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC4052G f22005h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC4289c f22006i;

    /* JADX INFO: renamed from: j */
    public final long f22007j;

    /* JADX INFO: renamed from: k */
    public final Object f22008k;

    /* JADX INFO: renamed from: l */
    public final int f22009l;

    /* JADX INFO: renamed from: m */
    public final int f22010m;

    /* JADX INFO: renamed from: n */
    public final int f22011n;

    /* JADX INFO: renamed from: o */
    public final EnumC4150D0 f22012o;

    /* JADX INFO: renamed from: p */
    public final int f22013p;

    /* JADX INFO: renamed from: q */
    public final int f22014q;

    public C6540z() {
        throw null;
    }

    public C6540z(C6498A c6498a, int i10, boolean z10, float f10, InterfaceC20510b0 interfaceC20510b0, float f11, boolean z11, InterfaceC4052G interfaceC4052G, InterfaceC4289c interfaceC4289c, long j10, List list, int i11, int i12, int i13, EnumC4150D0 enumC4150D0, int i14, int i15) {
        this.f21998a = c6498a;
        this.f21999b = i10;
        this.f22000c = z10;
        this.f22001d = f10;
        this.f22002e = interfaceC20510b0;
        this.f22003f = f11;
        this.f22004g = z11;
        this.f22005h = interfaceC4052G;
        this.f22006i = interfaceC4289c;
        this.f22007j = j10;
        this.f22008k = list;
        this.f22009l = i11;
        this.f22010m = i12;
        this.f22011n = i13;
        this.f22012o = enumC4150D0;
        this.f22013p = i14;
        this.f22014q = i15;
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: a */
    public final EnumC4150D0 mo8794a() {
        return this.f22012o;
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: b */
    public final boolean mo8795b() {
        return false;
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: c */
    public final long mo8796c() {
        InterfaceC20510b0 interfaceC20510b0 = this.f22002e;
        return (((long) interfaceC20510b0.mo8764g()) << 32) | (((long) interfaceC20510b0.mo8763e()) & 4294967295L);
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: d */
    public final int mo8797d() {
        return -this.f22009l;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: e */
    public final int mo8763e() {
        return this.f22002e.mo8763e();
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: f */
    public final int mo8798f() {
        return this.f22013p;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: g */
    public final int mo8764g() {
        return this.f22002e.mo8764g();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<U.A>] */
    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: h */
    public final List<C6498A> mo8799h() {
        return this.f22008k;
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: i */
    public final int mo8800i() {
        return this.f22010m;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20507a, Integer> mo8765j() {
        return this.f22002e.mo8765j();
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: k */
    public final int mo8801k() {
        return this.f22011n;
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: l */
    public final int mo8802l() {
        return this.f22014q;
    }

    @Override // p418U.InterfaceC6537w
    /* JADX INFO: renamed from: m */
    public final int mo8803m() {
        return this.f22009l;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: n */
    public final void mo8766n() {
        this.f22002e.mo8766n();
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: o */
    public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
        return this.f22002e.mo8804o();
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: p */
    public final C6540z m8805p(int i10, boolean z10) {
        C6498A c6498a;
        int i11;
        boolean z11;
        int i12;
        int i13;
        if (this.f22004g) {
            return null;
        }
        ?? r15 = this.f22008k;
        if (r15.isEmpty() || (c6498a = this.f21998a) == null || (i11 = this.f21999b - i10) < 0 || i11 >= c6498a.f21844r) {
            return null;
        }
        C6498A c6498a2 = (C6498A) C10083v.m14446b0(r15);
        C6498A c6498a3 = (C6498A) C10083v.m14456l0(r15);
        if (c6498a2.f21846t || c6498a3.f21846t) {
            return null;
        }
        int i14 = this.f22010m;
        int i15 = this.f22009l;
        if (i10 < 0) {
            if (Math.min((c6498a2.f21841o + c6498a2.f21844r) - i15, (c6498a3.f21841o + c6498a3.f21844r) - i14) <= (-i10)) {
                return null;
            }
        } else if (Math.min(i15 - c6498a2.f21841o, i14 - c6498a3.f21841o) <= i10) {
            return null;
        }
        int size = ((Collection) r15).size();
        int i16 = 0;
        while (i16 < size) {
            C6498A c6498a4 = (C6498A) r15.get(i16);
            if (!c6498a4.f21846t) {
                c6498a4.f21841o += i10;
                int[] iArr = c6498a4.f21850x;
                int length = iArr.length;
                int i17 = 0;
                while (true) {
                    z11 = c6498a4.f21829c;
                    if (i17 >= length) {
                        break;
                    }
                    int i18 = i17 & 1;
                    if ((z11 && i18 != 0) || (!z11 && i18 == 0)) {
                        iArr[i17] = iArr[i17] + i10;
                    }
                    i17++;
                }
                if (z10) {
                    int size2 = c6498a4.f21828b.size();
                    int i19 = 0;
                    while (i19 < size2) {
                        C7350s c7350sM9729a = c6498a4.f21839m.m9729a(i19, c6498a4.f21837k);
                        if (c7350sM9729a != null) {
                            long j10 = c7350sM9729a.f24912l;
                            if (z11) {
                                i12 = (int) (j10 >> 32);
                                i13 = ((int) (j10 & 4294967295L)) + i10;
                            } else {
                                i12 = ((int) (j10 >> 32)) + i10;
                                i13 = (int) (j10 & 4294967295L);
                            }
                            c7350sM9729a.f24912l = (((long) i13) & 4294967295L) | (((long) i12) << 32);
                        } else {
                            i16 = i16;
                        }
                        i19++;
                        i16 = i16;
                    }
                }
            }
            i16++;
        }
        return new C6540z(this.f21998a, i11, this.f22000c || i10 > 0, i10, this.f22002e, this.f22003f, this.f22004g, this.f22005h, this.f22006i, this.f22007j, r15, this.f22009l, this.f22010m, this.f22011n, this.f22012o, this.f22013p, this.f22014q);
    }
}
