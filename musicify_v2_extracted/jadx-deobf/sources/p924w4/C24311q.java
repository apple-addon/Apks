package p924w4;

import com.google.android.exoplayer2.C16311C;
import java.io.EOFException;
import java.io.IOException;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p195J3.C2531w;
import p521Z3.InterfaceC8183M;
import p987z3.C25700A;
import p987z3.C25739r;
import p987z3.InterfaceC25734m;

/* JADX INFO: renamed from: w4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24311q implements InterfaceC8183M {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8183M f82071a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24308n.a f82072b;

    /* JADX INFO: renamed from: g */
    public InterfaceC24308n f82077g;

    /* JADX INFO: renamed from: h */
    public C25739r f82078h;

    /* JADX INFO: renamed from: i */
    public boolean f82079i;

    /* JADX INFO: renamed from: d */
    public int f82074d = 0;

    /* JADX INFO: renamed from: e */
    public int f82075e = 0;

    /* JADX INFO: renamed from: f */
    public byte[] f82076f = C0519d0.f1718f;

    /* JADX INFO: renamed from: c */
    public final C0497K f82073c = new C0497K();

    public C24311q(InterfaceC8183M interfaceC8183M, InterfaceC24308n.a aVar) {
        this.f82071a = interfaceC8183M;
        this.f82072b = aVar;
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: c */
    public final int mo5382c(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException {
        if (this.f82077g == null) {
            return this.f82071a.mo5382c(interfaceC25734m, i10, z10);
        }
        m30522h(i10);
        int i11 = interfaceC25734m.read(this.f82076f, this.f82075e, i10);
        if (i11 != -1) {
            this.f82075e += i11;
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: d */
    public final void mo5383d(C0497K c0497k, int i10, int i11) {
        if (this.f82077g == null) {
            this.f82071a.mo5383d(c0497k, i10, i11);
            return;
        }
        m30522h(i10);
        c0497k.m892k(this.f82076f, this.f82075e, i10);
        this.f82075e += i10;
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: e */
    public final void mo5384e(final long j10, final int i10, int i11, int i12, InterfaceC8183M.a aVar) {
        int i13;
        if (this.f82077g == null) {
            this.f82071a.mo5384e(j10, i10, i11, i12, aVar);
            return;
        }
        C1255m.m2199m("DRM on subtitles is not supported", aVar == null);
        int i14 = (this.f82075e - i12) - i11;
        try {
            i13 = i14;
            try {
                this.f82077g.mo182b(this.f82076f, i13, i11, InterfaceC24308n.b.f82061c, new InterfaceC0540o() { // from class: w4.p
                    @Override // p047C3.InterfaceC0540o
                    public final void accept(Object obj) {
                        C24297c c24297c = (C24297c) obj;
                        C24311q c24311q = this.f82068a;
                        c24311q.f82078h.getClass();
                        byte[] bArrM30515a = C24296b.m30515a(c24297c.f82037a, c24297c.f82039c);
                        C0497K c0497k = c24311q.f82073c;
                        c0497k.getClass();
                        c0497k.m881L(bArrM30515a, bArrM30515a.length);
                        c24311q.f82071a.mo7219b(bArrM30515a.length, c0497k);
                        long j11 = c24297c.f82038b;
                        long j12 = j10;
                        if (j11 == C16311C.TIME_UNSET) {
                            C1255m.m2211y(c24311q.f82078h.f88852t == Long.MAX_VALUE);
                        } else {
                            long j13 = c24311q.f82078h.f88852t;
                            j12 = j13 == Long.MAX_VALUE ? j12 + j11 : j11 + j13;
                        }
                        c24311q.f82071a.mo5384e(j12, i10 | 1, bArrM30515a.length, 0, null);
                    }
                });
            } catch (RuntimeException e10) {
                e = e10;
                RuntimeException runtimeException = e;
                if (!this.f82079i) {
                    throw runtimeException;
                }
                C0550x.m1063h("Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e11) {
            e = e11;
            i13 = i14;
        }
        int i15 = i13 + i11;
        this.f82074d = i15;
        if (i15 == this.f82075e) {
            this.f82074d = 0;
            this.f82075e = 0;
        }
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: f */
    public final void mo5385f(C25739r c25739r) {
        c25739r.f88847o.getClass();
        String str = c25739r.f88847o;
        C1255m.m2200n(C25700A.m32063h(str) == 3);
        boolean zEquals = c25739r.equals(this.f82078h);
        InterfaceC24308n.a aVar = this.f82072b;
        if (!zEquals) {
            this.f82078h = c25739r;
            this.f82077g = aVar.mo30516a(c25739r) ? aVar.mo30518c(c25739r) : null;
        }
        InterfaceC24308n interfaceC24308n = this.f82077g;
        InterfaceC8183M interfaceC8183M = this.f82071a;
        if (interfaceC24308n == null) {
            interfaceC8183M.mo5385f(c25739r);
            return;
        }
        C25739r.a aVarM32155a = c25739r.m32155a();
        aVarM32155a.f88893n = C25700A.m32069n("application/x-media3-cues");
        aVarM32155a.f88889j = str;
        aVarM32155a.f88898s = Long.MAX_VALUE;
        aVarM32155a.f88870L = aVar.mo30517b(c25739r);
        C2531w.m4039a(aVarM32155a, interfaceC8183M);
    }

    /* JADX INFO: renamed from: h */
    public final void m30522h(int i10) {
        int length = this.f82076f.length;
        int i11 = this.f82075e;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f82074d;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f82076f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f82074d, bArr2, 0, i12);
        this.f82074d = 0;
        this.f82075e = i12;
        this.f82076f = bArr2;
    }
}
