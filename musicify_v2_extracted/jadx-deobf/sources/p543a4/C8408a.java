package p543a4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p047C3.C0519d0;
import p047C3.C0551y;
import p195J3.C2531w;
import p521Z3.C8173C;
import p521Z3.C8175E;
import p521Z3.C8195i;
import p521Z3.C8196j;
import p521Z3.C8198l;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: a4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8408a implements InterfaceC8200n {

    /* JADX INFO: renamed from: q */
    public static final int[] f29159q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: r */
    public static final int[] f29160r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s */
    public static final byte[] f29161s;

    /* JADX INFO: renamed from: t */
    public static final byte[] f29162t;

    /* JADX INFO: renamed from: b */
    public final C8198l f29164b;

    /* JADX INFO: renamed from: c */
    public boolean f29165c;

    /* JADX INFO: renamed from: d */
    public long f29166d;

    /* JADX INFO: renamed from: e */
    public int f29167e;

    /* JADX INFO: renamed from: f */
    public int f29168f;

    /* JADX INFO: renamed from: h */
    public int f29170h;

    /* JADX INFO: renamed from: i */
    public long f29171i;

    /* JADX INFO: renamed from: j */
    public InterfaceC8202p f29172j;

    /* JADX INFO: renamed from: k */
    public InterfaceC8183M f29173k;

    /* JADX INFO: renamed from: l */
    public InterfaceC8183M f29174l;

    /* JADX INFO: renamed from: m */
    public InterfaceC8176F f29175m;

    /* JADX INFO: renamed from: n */
    public boolean f29176n;

    /* JADX INFO: renamed from: o */
    public long f29177o;

    /* JADX INFO: renamed from: p */
    public boolean f29178p;

    /* JADX INFO: renamed from: a */
    public final byte[] f29163a = new byte[1];

    /* JADX INFO: renamed from: g */
    public int f29169g = -1;

    static {
        int i10 = C0519d0.f1713a;
        Charset charset = StandardCharsets.UTF_8;
        f29161s = "#!AMR\n".getBytes(charset);
        f29162t = "#!AMR-WB\n".getBytes(charset);
    }

    public C8408a() {
        C8198l c8198l = new C8198l();
        this.f29164b = c8198l;
        this.f29174l = c8198l;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f29172j = interfaceC8202p;
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(0, 1);
        this.f29173k = interfaceC8183MTrack;
        this.f29174l = interfaceC8183MTrack;
        interfaceC8202p.endTracks();
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        return m10910g((C8196j) interfaceC8201o);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        long j10;
        this.f29173k.getClass();
        int i10 = C0519d0.f1713a;
        if (((C8196j) interfaceC8201o).f28489d == 0 && !m10910g((C8196j) interfaceC8201o)) {
            throw C25701B.m32071a(null, "Could not find AMR header.");
        }
        if (!this.f29178p) {
            this.f29178p = true;
            boolean z10 = this.f29165c;
            String str = MimeTypes.AUDIO_AMR_WB;
            String str2 = z10 ? MimeTypes.AUDIO_AMR_WB : "audio/amr";
            if (!z10) {
                str = MimeTypes.AUDIO_AMR_NB;
            }
            int i11 = z10 ? 16000 : 8000;
            int i12 = z10 ? f29160r[8] : f29159q[7];
            InterfaceC8183M interfaceC8183M = this.f29173k;
            C25739r.a aVar = new C25739r.a();
            aVar.f88892m = C25700A.m32069n(str2);
            aVar.f88893n = C25700A.m32069n(str);
            aVar.f88894o = i12;
            aVar.f88864F = 1;
            aVar.f88865G = i11;
            C2531w.m4039a(aVar, interfaceC8183M);
        }
        int i13 = 0;
        if (this.f29168f == 0) {
            try {
                int iM10909f = m10909f((C8196j) interfaceC8201o);
                this.f29167e = iM10909f;
                this.f29168f = iM10909f;
                if (this.f29169g == -1) {
                    long j11 = ((C8196j) interfaceC8201o).f28489d;
                    this.f29169g = iM10909f;
                }
                if (this.f29169g == iM10909f) {
                    this.f29170h++;
                }
                InterfaceC8176F interfaceC8176F = this.f29175m;
                if (interfaceC8176F instanceof C8173C) {
                    C8173C c8173c = (C8173C) interfaceC8176F;
                    long j12 = this.f29171i + this.f29166d + 20000;
                    j10 = 20000;
                    long j13 = ((C8196j) interfaceC8201o).f28489d + ((long) iM10909f);
                    C0551y c0551y = c8173c.f28354b;
                    int i14 = c0551y.f1827a;
                    if (i14 == 0 || j12 - c0551y.m1066c(i14 - 1) >= 100000) {
                        C0551y c0551y2 = c8173c.f28354b;
                        int i15 = c0551y2.f1827a;
                        C0551y c0551y3 = c8173c.f28353a;
                        if (i15 == 0 && j12 > 0) {
                            c0551y3.m1064a(0L);
                            c0551y2.m1064a(0L);
                        }
                        c0551y3.m1064a(j13);
                        c0551y2.m1064a(j12);
                    }
                    if (this.f29176n && Math.abs(this.f29177o - j12) < 20000) {
                        this.f29176n = false;
                        this.f29174l = this.f29173k;
                    }
                } else {
                    j10 = 20000;
                }
            } catch (EOFException unused) {
            }
        } else {
            j10 = 20000;
        }
        int iMo7218a = this.f29174l.mo7218a(interfaceC8201o, this.f29168f, true);
        if (iMo7218a == -1) {
            i13 = -1;
        } else {
            int i16 = this.f29168f - iMo7218a;
            this.f29168f = i16;
            if (i16 <= 0) {
                this.f29174l.mo5384e(this.f29171i + this.f29166d, 1, this.f29167e, 0, null);
                this.f29166d += j10;
            }
        }
        if (this.f29175m == null) {
            InterfaceC8176F.b bVar = new InterfaceC8176F.b(C16311C.TIME_UNSET);
            this.f29175m = bVar;
            this.f29172j.mo5365b(bVar);
        }
        if (i13 == -1) {
            InterfaceC8176F interfaceC8176F2 = this.f29175m;
            if (interfaceC8176F2 instanceof C8173C) {
                long j14 = this.f29171i + this.f29166d;
                ((C8173C) interfaceC8176F2).f28355c = j14;
                this.f29172j.mo5365b(interfaceC8176F2);
                this.f29173k.mo10697g(j14);
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: f */
    public final int m10909f(C8196j c8196j) throws IOException {
        boolean z10;
        c8196j.f28491f = 0;
        byte[] bArr = this.f29163a;
        c8196j.peekFully(bArr, 0, 1, false);
        byte b10 = bArr[0];
        if ((b10 & 131) > 0) {
            throw C25701B.m32071a(null, "Invalid padding bits for frame header " + ((int) b10));
        }
        int i10 = (b10 >> 3) & 15;
        if (i10 >= 0 && i10 <= 15 && (((z10 = this.f29165c) && (i10 < 10 || i10 > 13)) || (!z10 && (i10 < 12 || i10 > 14)))) {
            return z10 ? f29160r[i10] : f29159q[i10];
        }
        StringBuilder sb2 = new StringBuilder("Illegal AMR ");
        sb2.append(this.f29165c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw C25701B.m32071a(null, sb2.toString());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10910g(C8196j c8196j) throws IOException {
        c8196j.f28491f = 0;
        byte[] bArr = f29161s;
        byte[] bArr2 = new byte[bArr.length];
        c8196j.peekFully(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f29165c = false;
            c8196j.m10730h(bArr.length, false);
            return true;
        }
        c8196j.f28491f = 0;
        byte[] bArr3 = f29162t;
        byte[] bArr4 = new byte[bArr3.length];
        c8196j.peekFully(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f29165c = true;
        c8196j.m10730h(bArr3.length, false);
        return true;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f29166d = 0L;
        this.f29167e = 0;
        this.f29168f = 0;
        this.f29177o = j11;
        InterfaceC8176F interfaceC8176F = this.f29175m;
        if (!(interfaceC8176F instanceof C8173C)) {
            if (j10 == 0 || !(interfaceC8176F instanceof C8195i)) {
                this.f29171i = 0L;
                return;
            } else {
                C8195i c8195i = (C8195i) interfaceC8176F;
                this.f29171i = (Math.max(0L, j10 - c8195i.f28479b) * 8000000) / ((long) c8195i.f28482e);
                return;
            }
        }
        C8173C c8173c = (C8173C) interfaceC8176F;
        C0551y c0551y = c8173c.f28354b;
        long jM1066c = c0551y.f1827a == 0 ? C16311C.TIME_UNSET : c0551y.m1066c(C0519d0.m986c(c8173c.f28353a, j10));
        this.f29171i = jM1066c;
        if (Math.abs(this.f29177o - jM1066c) < 20000) {
            return;
        }
        this.f29176n = true;
        this.f29174l = this.f29164b;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
