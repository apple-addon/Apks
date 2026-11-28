package p481X3;

import android.os.SystemClock;
import com.google.android.exoplayer2.C16311C;
import java.util.NoSuchElementException;
import p003A3.RunnableC0046a;
import p003A3.RunnableC0047b;
import p047C3.C0505T;
import p047C3.C0519d0;
import p047C3.C0552z;
import p174I3.C2226k;
import p196J4.RunnableC2616P1;
import p987z3.C25700A;
import p987z3.C25721W;
import p987z3.C25739r;

/* JADX INFO: renamed from: X3.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7658y {

    /* JADX INFO: renamed from: a */
    public final C7638e.a f26118a;

    /* JADX INFO: renamed from: b */
    public final C7648o f26119b;

    /* JADX INFO: renamed from: c */
    public final C7648o.a f26120c = new C7648o.a();

    /* JADX INFO: renamed from: d */
    public final C0505T<C25721W> f26121d = new C0505T<>();

    /* JADX INFO: renamed from: e */
    public final C0505T<Long> f26122e = new C0505T<>();

    /* JADX INFO: renamed from: f */
    public final C0552z f26123f;

    /* JADX INFO: renamed from: g */
    public final C7649p f26124g;

    /* JADX INFO: renamed from: h */
    public long f26125h;

    /* JADX INFO: renamed from: i */
    public long f26126i;

    /* JADX INFO: renamed from: j */
    public long f26127j;

    /* JADX INFO: renamed from: k */
    public C25721W f26128k;

    /* JADX INFO: renamed from: l */
    public long f26129l;

    public C7658y(C7638e.a aVar, C7648o c7648o, C7649p c7649p) {
        this.f26118a = aVar;
        this.f26119b = c7648o;
        this.f26124g = c7649p;
        C0552z c0552z = new C0552z();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        c0552z.f1829a = 0;
        c0552z.f1830b = -1;
        c0552z.f1831c = 0;
        c0552z.f1832d = new long[iHighestOneBit];
        c0552z.f1833e = iHighestOneBit - 1;
        this.f26123f = c0552z;
        this.f26125h = C16311C.TIME_UNSET;
        this.f26128k = C25721W.f88614d;
        this.f26126i = C16311C.TIME_UNSET;
        this.f26127j = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    public final void m10197a(long j10, long j11) throws C2226k {
        while (true) {
            C0552z c0552z = this.f26123f;
            int i10 = c0552z.f1831c;
            if (i10 == 0) {
                return;
            }
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            long j12 = c0552z.f1832d[c0552z.f1829a];
            Long lM926f = this.f26122e.m926f(j12);
            C7648o c7648o = this.f26119b;
            if (lM926f != null && lM926f.longValue() != this.f26129l) {
                this.f26129l = lM926f.longValue();
                c7648o.m10176e(2);
            }
            long j13 = this.f26129l;
            C7648o.a aVar = this.f26120c;
            int iM10172a = this.f26119b.m10172a(j12, j10, j11, j13, false, false, aVar);
            if (iM10172a != 5 && iM10172a != 4) {
                this.f26124g.m10180a(j12, aVar.f26086a);
            }
            C7638e.a aVar2 = this.f26118a;
            C7638e c7638e = C7638e.this;
            if (iM10172a == 0 || iM10172a == 1) {
                this.f26126i = j12;
                boolean z10 = iM10172a == 0;
                long jM1067a = c0552z.m1067a();
                C25721W c25721wM926f = this.f26121d.m926f(jM1067a);
                if (c25721wM926f != null && !c25721wM926f.equals(C25721W.f88614d) && !c25721wM926f.equals(this.f26128k)) {
                    this.f26128k = c25721wM926f;
                    C25739r.a aVar3 = new C25739r.a();
                    aVar3.f88900u = c25721wM926f.f88618a;
                    aVar3.f88901v = c25721wM926f.f88619b;
                    aVar3.f88893n = C25700A.m32069n("video/raw");
                    aVar2.f25935a = new C25739r(aVar3);
                    c7638e.f25933i.execute(new RunnableC2616P1(aVar2, 2, c25721wM926f));
                }
                long jNanoTime = z10 ? System.nanoTime() : aVar.f26087b;
                boolean z11 = c7648o.f26075e != 3;
                c7648o.f26075e = 3;
                c7648o.f26082l.getClass();
                c7648o.f26077g = C0519d0.m969N(SystemClock.elapsedRealtime());
                if (z11 && c7638e.f25929e != null) {
                    c7638e.f25933i.execute(new RunnableC0046a(aVar2, 2));
                }
                C25739r c25739r = aVar2.f25935a;
                c7638e.f25934j.mo3561a(jM1067a, jNanoTime, c25739r == null ? new C25739r(new C25739r.a()) : c25739r, null);
                ((InterfaceC7633J.b) c7638e.f25928d.remove()).mo10135a(jNanoTime);
            } else if (iM10172a == 2 || iM10172a == 3) {
                this.f26126i = j12;
                c0552z.m1067a();
                c7638e.f25933i.execute(new RunnableC0047b(aVar2, 3));
                ((InterfaceC7633J.b) c7638e.f25928d.remove()).mo10136b();
            } else {
                if (iM10172a != 4) {
                    if (iM10172a != 5) {
                        throw new IllegalStateException(String.valueOf(iM10172a));
                    }
                    return;
                }
                this.f26126i = j12;
            }
        }
    }
}
