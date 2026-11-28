package p006a4;

import C3.C1006y;
import C3.d0;
import J3.C1365w;
import Z3.C;
import Z3.C2801i;
import Z3.C2802j;
import Z3.C2804l;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p509z3.A;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC2806n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f28751q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f28752r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f28753s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f28754t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2804l f28756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28760f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f28763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC2808p f28764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public M f28765k;
    public M l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public F f28766m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28767n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f28768o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f28769p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28755a = new byte[1];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28761g = -1;

    static {
        int i10 = d0.f1720a;
        Charset charset = StandardCharsets.UTF_8;
        f28753s = "#!AMR\n".getBytes(charset);
        f28754t = "#!AMR-WB\n".getBytes(charset);
    }

    public a() {
        C2804l c2804l = new C2804l();
        this.f28756b = c2804l;
        this.l = c2804l;
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f28764j = interfaceC2808p;
        M mTrack = interfaceC2808p.track(0, 1);
        this.f28765k = mTrack;
        this.l = mTrack;
        interfaceC2808p.endTracks();
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return g((C2802j) interfaceC2807o);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        long j10;
        this.f28765k.getClass();
        int i10 = d0.f1720a;
        if (((C2802j) interfaceC2807o).f28092d == 0 && !g((C2802j) interfaceC2807o)) {
            throw B.a(null, "Could not find AMR header.");
        }
        if (!this.f28769p) {
            this.f28769p = true;
            boolean z10 = this.f28757c;
            String str = MimeTypes.AUDIO_AMR_WB;
            String str2 = z10 ? MimeTypes.AUDIO_AMR_WB : "audio/amr";
            if (!z10) {
                str = MimeTypes.AUDIO_AMR_NB;
            }
            int i11 = z10 ? 16000 : 8000;
            int i12 = z10 ? f28752r[8] : f28751q[7];
            M m10 = this.f28765k;
            r.a aVar = new r.a();
            aVar.f86958m = A.n(str2);
            aVar.f86959n = A.n(str);
            aVar.f86960o = i12;
            aVar.f86931F = 1;
            aVar.f86932G = i11;
            C1365w.a(aVar, m10);
        }
        int i13 = 0;
        if (this.f28760f == 0) {
            try {
                int iF = f((C2802j) interfaceC2807o);
                this.f28759e = iF;
                this.f28760f = iF;
                if (this.f28761g == -1) {
                    long j11 = ((C2802j) interfaceC2807o).f28092d;
                    this.f28761g = iF;
                }
                if (this.f28761g == iF) {
                    this.f28762h++;
                }
                F f10 = this.f28766m;
                if (f10 instanceof C) {
                    C c10 = (C) f10;
                    long j12 = this.f28763i + this.f28758d + 20000;
                    j10 = 20000;
                    long j13 = ((C2802j) interfaceC2807o).f28092d + ((long) iF);
                    C1006y c1006y = c10.f27958b;
                    int i14 = c1006y.f1833a;
                    if (i14 == 0 || j12 - c1006y.c(i14 - 1) >= 100000) {
                        C1006y c1006y2 = c10.f27958b;
                        int i15 = c1006y2.f1833a;
                        C1006y c1006y3 = c10.f27957a;
                        if (i15 == 0 && j12 > 0) {
                            c1006y3.a(0L);
                            c1006y2.a(0L);
                        }
                        c1006y3.a(j13);
                        c1006y2.a(j12);
                    }
                    if (this.f28767n && Math.abs(this.f28768o - j12) < 20000) {
                        this.f28767n = false;
                        this.l = this.f28765k;
                    }
                } else {
                    j10 = 20000;
                }
            } catch (EOFException unused) {
            }
        } else {
            j10 = 20000;
        }
        int iA = this.l.a(interfaceC2807o, this.f28760f, true);
        if (iA == -1) {
            i13 = -1;
        } else {
            int i16 = this.f28760f - iA;
            this.f28760f = i16;
            if (i16 <= 0) {
                this.l.e(this.f28763i + this.f28758d, 1, this.f28759e, 0, null);
                this.f28758d += j10;
            }
        }
        if (this.f28766m == null) {
            F.b bVar = new F.b(com.google.android.exoplayer2.C.TIME_UNSET);
            this.f28766m = bVar;
            this.f28764j.b(bVar);
        }
        if (i13 == -1) {
            F f11 = this.f28766m;
            if (f11 instanceof C) {
                long j14 = this.f28763i + this.f28758d;
                ((C) f11).f27959c = j14;
                this.f28764j.b(f11);
                this.f28765k.g(j14);
            }
        }
        return i13;
    }

    public final int f(C2802j c2802j) throws IOException {
        boolean z10;
        c2802j.f28094f = 0;
        byte[] bArr = this.f28755a;
        c2802j.peekFully(bArr, 0, 1, false);
        byte b10 = bArr[0];
        if ((b10 & 131) > 0) {
            throw B.a(null, "Invalid padding bits for frame header " + ((int) b10));
        }
        int i10 = (b10 >> 3) & 15;
        if (i10 >= 0 && i10 <= 15 && (((z10 = this.f28757c) && (i10 < 10 || i10 > 13)) || (!z10 && (i10 < 12 || i10 > 14)))) {
            return z10 ? f28752r[i10] : f28751q[i10];
        }
        StringBuilder sb2 = new StringBuilder("Illegal AMR ");
        sb2.append(this.f28757c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw B.a(null, sb2.toString());
    }

    public final boolean g(C2802j c2802j) throws IOException {
        c2802j.f28094f = 0;
        byte[] bArr = f28753s;
        byte[] bArr2 = new byte[bArr.length];
        c2802j.peekFully(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f28757c = false;
            c2802j.h(bArr.length, false);
            return true;
        }
        c2802j.f28094f = 0;
        byte[] bArr3 = f28754t;
        byte[] bArr4 = new byte[bArr3.length];
        c2802j.peekFully(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f28757c = true;
        c2802j.h(bArr3.length, false);
        return true;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f28758d = 0L;
        this.f28759e = 0;
        this.f28760f = 0;
        this.f28768o = j11;
        F f10 = this.f28766m;
        if (!(f10 instanceof C)) {
            if (j10 == 0 || !(f10 instanceof C2801i)) {
                this.f28763i = 0L;
                return;
            } else {
                C2801i c2801i = (C2801i) f10;
                this.f28763i = (Math.max(0L, j10 - c2801i.f28082b) * 8000000) / ((long) c2801i.f28085e);
                return;
            }
        }
        C c10 = (C) f10;
        C1006y c1006y = c10.f27958b;
        long jC = c1006y.f1833a == 0 ? com.google.android.exoplayer2.C.TIME_UNSET : c1006y.c(d0.c(c10.f27957a, j10));
        this.f28763i = jC;
        if (Math.abs(this.f28768o - jC) < 20000) {
            return;
        }
        this.f28767n = true;
        this.l = this.f28756b;
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
