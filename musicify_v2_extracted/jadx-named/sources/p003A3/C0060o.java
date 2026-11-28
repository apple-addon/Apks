package p003A3;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: A3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0060o implements InterfaceC0057l {

    /* JADX INFO: renamed from: b */
    public int f210b;

    /* JADX INFO: renamed from: c */
    public float f211c;

    /* JADX INFO: renamed from: d */
    public float f212d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0057l.a f213e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0057l.a f214f;

    /* JADX INFO: renamed from: g */
    public InterfaceC0057l.a f215g;

    /* JADX INFO: renamed from: h */
    public InterfaceC0057l.a f216h;

    /* JADX INFO: renamed from: i */
    public boolean f217i;

    /* JADX INFO: renamed from: j */
    public C0059n f218j;

    /* JADX INFO: renamed from: k */
    public ByteBuffer f219k;

    /* JADX INFO: renamed from: l */
    public ByteBuffer f220l;

    /* JADX INFO: renamed from: m */
    public long f221m;

    /* JADX INFO: renamed from: n */
    public long f222n;

    /* JADX INFO: renamed from: o */
    public boolean f223o;

    @Override // p003A3.InterfaceC0057l
    /* JADX INFO: renamed from: a */
    public final InterfaceC0057l.a mo148a(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        int i10 = aVar.f166c;
        if (i10 != 2 && i10 != 4) {
            throw new InterfaceC0057l.c(aVar);
        }
        int i11 = this.f210b;
        if (i11 == -1) {
            i11 = aVar.f164a;
        }
        this.f213e = aVar;
        InterfaceC0057l.a aVar2 = new InterfaceC0057l.a(i11, aVar.f165b, i10);
        this.f214f = aVar2;
        this.f217i = true;
        return aVar2;
    }

    @Override // p003A3.InterfaceC0057l
    /* JADX INFO: renamed from: b */
    public final long mo149b(long j10) {
        if (this.f222n < 1024) {
            return (long) (j10 / ((double) this.f211c));
        }
        long j11 = this.f221m;
        C0059n c0059n = this.f218j;
        c0059n.getClass();
        long jMo174q = j11 - ((long) (c0059n.f185i.mo174q() * (c0059n.f186j * c0059n.f178b)));
        int i10 = this.f216h.f164a;
        int i11 = this.f215g.f164a;
        return i10 == i11 ? C0519d0.m977V(j10, this.f222n, jMo174q, RoundingMode.DOWN) : C0519d0.m977V(j10, this.f222n * ((long) i11), jMo174q * ((long) i10), RoundingMode.DOWN);
    }

    @Override // p003A3.InterfaceC0057l
    /* JADX INFO: renamed from: c */
    public final void mo150c(InterfaceC0057l.b bVar) {
        if (isActive()) {
            InterfaceC0057l.a aVar = this.f213e;
            this.f215g = aVar;
            InterfaceC0057l.a aVar2 = this.f214f;
            this.f216h = aVar2;
            if (this.f217i) {
                this.f218j = new C0059n(aVar.f164a, aVar.f165b, this.f211c, this.f212d, aVar2.f164a, aVar.f166c == 4);
            } else {
                C0059n c0059n = this.f218j;
                if (c0059n != null) {
                    c0059n.f186j = 0;
                    c0059n.f187k = 0;
                    c0059n.f188l = 0;
                    c0059n.f189m = 0;
                    c0059n.f190n = 0;
                    c0059n.f191o = 0;
                    c0059n.f192p = 0;
                    c0059n.f193q = 0.0d;
                    c0059n.f185i.flush();
                }
            }
        }
        this.f220l = InterfaceC0057l.f162a;
        this.f221m = 0L;
        this.f222n = 0L;
        this.f223o = false;
    }

    @Override // p003A3.InterfaceC0057l
    public final ByteBuffer getOutput() {
        C0059n c0059n = this.f218j;
        if (c0059n != null) {
            C1255m.m2211y(c0059n.f187k >= 0);
            int i10 = c0059n.f187k;
            int i11 = c0059n.f178b;
            C0059n.b<?> bVar = c0059n.f185i;
            int iMo174q = bVar.mo174q() * i10 * i11;
            if (iMo174q > 0) {
                if (this.f219k.capacity() < iMo174q) {
                    this.f219k = ByteBuffer.allocateDirect(iMo174q).order(ByteOrder.nativeOrder());
                } else {
                    this.f219k.clear();
                }
                ByteBuffer byteBuffer = this.f219k;
                C1255m.m2211y(c0059n.f187k >= 0);
                int iMin = Math.min(byteBuffer.remaining() / (bVar.mo174q() * i11), c0059n.f187k);
                bVar.mo159b(iMin, byteBuffer);
                c0059n.f187k -= iMin;
                System.arraycopy(bVar.mo171n(), iMin * i11, bVar.mo171n(), 0, c0059n.f187k * i11);
                this.f219k.flip();
                this.f222n += (long) iMo174q;
                this.f220l = this.f219k;
            }
        }
        ByteBuffer byteBuffer2 = this.f220l;
        this.f220l = InterfaceC0057l.f162a;
        return byteBuffer2;
    }

    @Override // p003A3.InterfaceC0057l
    public final boolean isActive() {
        if (this.f214f.f164a != -1) {
            return Math.abs(this.f211c - 1.0f) >= 1.0E-4f || Math.abs(this.f212d - 1.0f) >= 1.0E-4f || this.f214f.f164a != this.f213e.f164a;
        }
        return false;
    }

    @Override // p003A3.InterfaceC0057l
    public final boolean isEnded() {
        if (this.f223o) {
            C0059n c0059n = this.f218j;
            if (c0059n != null) {
                C1255m.m2211y(c0059n.f187k >= 0);
                if (c0059n.f185i.mo174q() * c0059n.f187k * c0059n.f178b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p003A3.InterfaceC0057l
    public final void queueEndOfStream() {
        C0059n c0059n = this.f218j;
        if (c0059n != null) {
            int i10 = c0059n.f186j;
            float f10 = c0059n.f179c;
            float f11 = c0059n.f180d;
            double d10 = f10 / f11;
            double d11 = c0059n.f181e * f11;
            int i11 = c0059n.f191o;
            int i12 = c0059n.f187k + ((int) ((((((((double) (i10 - i11)) / d10) + ((double) i11)) + c0059n.f193q) + ((double) c0059n.f188l)) / d11) + 0.5d));
            c0059n.f193q = 0.0d;
            int i13 = c0059n.f184h * 2;
            C0059n.b<?> bVar = c0059n.f185i;
            bVar.mo166i(i13 + i10);
            bVar.mo160c(i10 * c0059n.f178b, i13);
            c0059n.f186j = i13 + c0059n.f186j;
            c0059n.m157b();
            if (c0059n.f187k > i12) {
                c0059n.f187k = Math.max(i12, 0);
            }
            c0059n.f186j = 0;
            c0059n.f191o = 0;
            c0059n.f188l = 0;
        }
        this.f223o = true;
    }

    @Override // p003A3.InterfaceC0057l
    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C0059n c0059n = this.f218j;
            c0059n.getClass();
            this.f221m += (long) byteBuffer.remaining();
            int iRemaining = byteBuffer.remaining();
            C0059n.b<?> bVar = c0059n.f185i;
            int iMo174q = iRemaining / (bVar.mo174q() * c0059n.f178b);
            bVar.mo166i(iMo174q);
            bVar.mo158a(iRemaining, byteBuffer);
            c0059n.f186j += iMo174q;
            c0059n.m157b();
        }
    }

    @Override // p003A3.InterfaceC0057l
    public final void reset() {
        this.f211c = 1.0f;
        this.f212d = 1.0f;
        InterfaceC0057l.a aVar = InterfaceC0057l.a.f163e;
        this.f213e = aVar;
        this.f214f = aVar;
        this.f215g = aVar;
        this.f216h = aVar;
        ByteBuffer byteBuffer = InterfaceC0057l.f162a;
        this.f219k = byteBuffer;
        this.f220l = byteBuffer;
        this.f210b = -1;
        this.f217i = false;
        this.f218j = null;
        this.f221m = 0L;
        this.f222n = 0L;
        this.f223o = false;
    }
}
