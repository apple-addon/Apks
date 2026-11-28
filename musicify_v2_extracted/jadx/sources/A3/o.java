package A3;

import C3.d0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l.a f251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l.a f252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l.a f253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l.a f254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f257k;
    public ByteBuffer l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f260o;

    @Override // A3.l
    public final l.a a(l.a aVar) throws l.c {
        int i10 = aVar.f205c;
        if (i10 != 2 && i10 != 4) {
            throw new l.c(aVar);
        }
        int i11 = this.f248b;
        if (i11 == -1) {
            i11 = aVar.f203a;
        }
        this.f251e = aVar;
        l.a aVar2 = new l.a(i11, aVar.f204b, i10);
        this.f252f = aVar2;
        this.f255i = true;
        return aVar2;
    }

    @Override // A3.l
    public final long b(long j10) {
        if (this.f259n < 1024) {
            return (long) (j10 / ((double) this.f249c));
        }
        long j11 = this.f258m;
        n nVar = this.f256j;
        nVar.getClass();
        long jQ = j11 - ((long) (nVar.f224i.q() * (nVar.f225j * nVar.f217b)));
        int i10 = this.f254h.f203a;
        int i11 = this.f253g.f203a;
        return i10 == i11 ? d0.V(j10, this.f259n, jQ, RoundingMode.DOWN) : d0.V(j10, this.f259n * ((long) i11), jQ * ((long) i10), RoundingMode.DOWN);
    }

    @Override // A3.l
    public final void c(l.b bVar) {
        if (isActive()) {
            l.a aVar = this.f251e;
            this.f253g = aVar;
            l.a aVar2 = this.f252f;
            this.f254h = aVar2;
            if (this.f255i) {
                this.f256j = new n(aVar.f203a, aVar.f204b, this.f249c, this.f250d, aVar2.f203a, aVar.f205c == 4);
            } else {
                n nVar = this.f256j;
                if (nVar != null) {
                    nVar.f225j = 0;
                    nVar.f226k = 0;
                    nVar.l = 0;
                    nVar.f227m = 0;
                    nVar.f228n = 0;
                    nVar.f229o = 0;
                    nVar.f230p = 0;
                    nVar.f231q = 0.0d;
                    nVar.f224i.flush();
                }
            }
        }
        this.l = l.f201a;
        this.f258m = 0L;
        this.f259n = 0L;
        this.f260o = false;
    }

    @Override // A3.l
    public final ByteBuffer getOutput() {
        n nVar = this.f256j;
        if (nVar != null) {
            F3.m.y(nVar.f226k >= 0);
            int i10 = nVar.f226k;
            int i11 = nVar.f217b;
            n.b<?> bVar = nVar.f224i;
            int iQ = bVar.q() * i10 * i11;
            if (iQ > 0) {
                if (this.f257k.capacity() < iQ) {
                    this.f257k = ByteBuffer.allocateDirect(iQ).order(ByteOrder.nativeOrder());
                } else {
                    this.f257k.clear();
                }
                ByteBuffer byteBuffer = this.f257k;
                F3.m.y(nVar.f226k >= 0);
                int iMin = Math.min(byteBuffer.remaining() / (bVar.q() * i11), nVar.f226k);
                bVar.b(iMin, byteBuffer);
                nVar.f226k -= iMin;
                System.arraycopy(bVar.n(), iMin * i11, bVar.n(), 0, nVar.f226k * i11);
                this.f257k.flip();
                this.f259n += (long) iQ;
                this.l = this.f257k;
            }
        }
        ByteBuffer byteBuffer2 = this.l;
        this.l = l.f201a;
        return byteBuffer2;
    }

    @Override // A3.l
    public final boolean isActive() {
        if (this.f252f.f203a != -1) {
            return Math.abs(this.f249c - 1.0f) >= 1.0E-4f || Math.abs(this.f250d - 1.0f) >= 1.0E-4f || this.f252f.f203a != this.f251e.f203a;
        }
        return false;
    }

    @Override // A3.l
    public final boolean isEnded() {
        if (this.f260o) {
            n nVar = this.f256j;
            if (nVar != null) {
                F3.m.y(nVar.f226k >= 0);
                if (nVar.f224i.q() * nVar.f226k * nVar.f217b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // A3.l
    public final void queueEndOfStream() {
        n nVar = this.f256j;
        if (nVar != null) {
            int i10 = nVar.f225j;
            float f10 = nVar.f218c;
            float f11 = nVar.f219d;
            double d10 = f10 / f11;
            double d11 = nVar.f220e * f11;
            int i11 = nVar.f229o;
            int i12 = nVar.f226k + ((int) ((((((((double) (i10 - i11)) / d10) + ((double) i11)) + nVar.f231q) + ((double) nVar.l)) / d11) + 0.5d));
            nVar.f231q = 0.0d;
            int i13 = nVar.f223h * 2;
            n.b<?> bVar = nVar.f224i;
            bVar.i(i13 + i10);
            bVar.c(i10 * nVar.f217b, i13);
            nVar.f225j = i13 + nVar.f225j;
            nVar.b();
            if (nVar.f226k > i12) {
                nVar.f226k = Math.max(i12, 0);
            }
            nVar.f225j = 0;
            nVar.f229o = 0;
            nVar.l = 0;
        }
        this.f260o = true;
    }

    @Override // A3.l
    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            n nVar = this.f256j;
            nVar.getClass();
            this.f258m += (long) byteBuffer.remaining();
            int iRemaining = byteBuffer.remaining();
            n.b<?> bVar = nVar.f224i;
            int iQ = iRemaining / (bVar.q() * nVar.f217b);
            bVar.i(iQ);
            bVar.a(iRemaining, byteBuffer);
            nVar.f225j += iQ;
            nVar.b();
        }
    }

    @Override // A3.l
    public final void reset() {
        this.f249c = 1.0f;
        this.f250d = 1.0f;
        l.a aVar = l.a.f202e;
        this.f251e = aVar;
        this.f252f = aVar;
        this.f253g = aVar;
        this.f254h = aVar;
        ByteBuffer byteBuffer = l.f201a;
        this.f257k = byteBuffer;
        this.l = byteBuffer;
        this.f248b = -1;
        this.f255i = false;
        this.f256j = null;
        this.f258m = 0L;
        this.f259n = 0L;
        this.f260o = false;
    }
}
