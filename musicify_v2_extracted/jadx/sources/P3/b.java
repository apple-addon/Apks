package P3;

import C3.C1004w;
import C3.d0;
import F3.m;
import I3.C1281b0;
import I3.M;
import R3.InterfaceC1871v;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.c;
import androidx.media3.exoplayer.k;
import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p082de.AbstractC4927f;
import p509z3.F;
import p509z3.r;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.media3.exoplayer.a implements Handler.Callback {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final a.C0160a f15285U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final c.b f15286V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Handler f15287W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p176i4.a f15288X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public AbstractC4927f f15289Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f15290Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f15291a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f15292b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public z f15293c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f15294d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c.b bVar, Looper looper) {
        Handler handler;
        super(5);
        a.C0160a c0160a = a.f15284a;
        this.f15286V = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = d0.f1720a;
            handler = new Handler(looper, this);
        }
        this.f15287W = handler;
        this.f15285U = c0160a;
        this.f15288X = new p176i4.a(1);
        this.f15294d0 = C.TIME_UNSET;
    }

    public final long A(long j10) {
        m.y(j10 != C.TIME_UNSET);
        m.y(this.f15294d0 != C.TIME_UNSET);
        return j10 - this.f15294d0;
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(r rVar) {
        if (this.f15285U.b(rVar)) {
            return k.e(rVar.f86894P == 0 ? 4 : 2, 0, 0, 0);
        }
        return k.e(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        z zVar = (z) message.obj;
        c.b bVar = this.f15286V;
        c cVar = c.this;
        y.a aVarA = cVar.f31735n0.a();
        int i10 = 0;
        while (true) {
            z.a[] aVarArr = zVar.f87227a;
            if (i10 >= aVarArr.length) {
                break;
            }
            aVarArr[i10].a(aVarA);
            i10++;
        }
        cVar.f31735n0 = new y(aVarA);
        y yVarQ0 = cVar.q0();
        boolean zEquals = yVarQ0.equals(cVar.f31701R);
        C1004w<F.c> c1004w = cVar.f31732m;
        if (!zEquals) {
            cVar.f31701R = yVarQ0;
            c1004w.c(14, new M(bVar));
        }
        c1004w.c(28, new C2.a(zVar, 3));
        c1004w.b();
        return true;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
        return this.f15291a0;
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
        this.f15293c0 = null;
        this.f15289Y = null;
        this.f15294d0 = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long j10, boolean z10, boolean z11) {
        this.f15293c0 = null;
        this.f15290Z = false;
        this.f15291a0 = false;
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long j10, long j11) {
        boolean z10 = true;
        while (z10) {
            int i10 = 0;
            if (!this.f15290Z && this.f15293c0 == null) {
                p176i4.a aVar = this.f15288X;
                aVar.g();
                C1281b0 c1281b0 = this.f31650c;
                c1281b0.a();
                int iY = y(c1281b0, aVar, 0);
                if (iY == -4) {
                    if (aVar.e(4)) {
                        this.f15290Z = true;
                    } else if (aVar.f6070f >= this.f31658x) {
                        aVar.f59560j = this.f15292b0;
                        aVar.p();
                        AbstractC4927f abstractC4927f = this.f15289Y;
                        int i11 = d0.f1720a;
                        z zVarJ0 = abstractC4927f.J0(aVar);
                        if (zVarJ0 != null) {
                            ArrayList arrayList = new ArrayList(zVarJ0.f87227a.length);
                            z(zVarJ0, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f15293c0 = new z(A(aVar.f6070f), (z.a[]) arrayList.toArray(new z.a[0]));
                            }
                        }
                    }
                } else if (iY == -5) {
                    r rVar = (r) c1281b0.f7018b;
                    rVar.getClass();
                    this.f15292b0 = rVar.f86920t;
                }
            }
            z zVar = this.f15293c0;
            if (zVar == null || zVar.f87228b > A(j10)) {
                z10 = false;
            } else {
                z zVar2 = this.f15293c0;
                Handler handler = this.f15287W;
                if (handler != null) {
                    handler.obtainMessage(1, zVar2).sendToTarget();
                } else {
                    c.b bVar = this.f15286V;
                    c cVar = c.this;
                    y.a aVarA = cVar.f31735n0.a();
                    while (true) {
                        z.a[] aVarArr = zVar2.f87227a;
                        if (i10 >= aVarArr.length) {
                            break;
                        }
                        aVarArr[i10].a(aVarA);
                        i10++;
                    }
                    cVar.f31735n0 = new y(aVarA);
                    y yVarQ0 = cVar.q0();
                    boolean zEquals = yVarQ0.equals(cVar.f31701R);
                    C1004w<F.c> c1004w = cVar.f31732m;
                    if (!zEquals) {
                        cVar.f31701R = yVarQ0;
                        c1004w.c(14, new M(bVar));
                    }
                    c1004w.c(28, new C2.a(zVar2, 3));
                    c1004w.b();
                }
                this.f15293c0 = null;
                z10 = true;
            }
            if (this.f15290Z && this.f15293c0 == null) {
                this.f15291a0 = true;
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void w(r[] rVarArr, long j10, long j11, InterfaceC1871v.b bVar) {
        this.f15289Y = this.f15285U.a(rVarArr[0]);
        z zVar = this.f15293c0;
        if (zVar != null) {
            long j12 = this.f15294d0;
            long j13 = zVar.f87228b;
            long j14 = (j12 + j13) - j11;
            if (j13 != j14) {
                zVar = new z(j14, zVar.f87227a);
            }
            this.f15293c0 = zVar;
        }
        this.f15294d0 = j11;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    public final void z(z zVar, ArrayList arrayList) {
        int i10 = 0;
        while (true) {
            z.a[] aVarArr = zVar.f87227a;
            if (i10 >= aVarArr.length) {
                return;
            }
            r wrappedMetadataFormat = aVarArr[i10].getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null) {
                a.C0160a c0160a = this.f15285U;
                if (c0160a.b(wrappedMetadataFormat)) {
                    AbstractC4927f abstractC4927fA = c0160a.a(wrappedMetadataFormat);
                    byte[] wrappedMetadataBytes = aVarArr[i10].getWrappedMetadataBytes();
                    wrappedMetadataBytes.getClass();
                    p176i4.a aVar = this.f15288X;
                    aVar.g();
                    aVar.o(wrappedMetadataBytes.length);
                    ByteBuffer byteBuffer = aVar.f6068d;
                    int i11 = d0.f1720a;
                    byteBuffer.put(wrappedMetadataBytes);
                    aVar.p();
                    z zVarJ0 = abstractC4927fA.J0(aVar);
                    if (zVarJ0 != null) {
                        z(zVarJ0, arrayList);
                    }
                } else {
                    arrayList.add(aVarArr[i10]);
                }
            } else {
                arrayList.add(aVarArr[i10]);
            }
            i10++;
        }
    }
}
