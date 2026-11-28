package T3;

import C3.C1005x;
import C3.d0;
import G4.M;
import H3.f;
import I3.C1281b0;
import R3.InterfaceC1871v;
import Uf.E;
import Uf.l0;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import androidx.media3.exoplayer.k;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import p450w4.i;
import p450w4.j;
import p450w4.l;
import p450w4.m;
import p450w4.n;
import p509z3.A;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.media3.exoplayer.a implements Handler.Callback {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p450w4.a f20818U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final f f20819V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public a f20820W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final d.a f20821X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f20822Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f20823Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public i f20824a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public l f20825b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public m f20826c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public m f20827d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f20828e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Handler f20829f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.media3.exoplayer.c.b f20830g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final C1281b0 f20831h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f20832i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f20833j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public r f20834k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f20835l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f20836m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.media3.exoplayer.c.b bVar, Looper looper) {
        Handler handler;
        super(3);
        d.a aVar = d.f20816a;
        this.f20830g0 = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = d0.f1720a;
            handler = new Handler(looper, this);
        }
        this.f20829f0 = handler;
        this.f20821X = aVar;
        this.f20818U = new p450w4.a();
        this.f20819V = new f(1);
        this.f20831h0 = new C1281b0();
        this.f20836m0 = C.TIME_UNSET;
        this.f20835l0 = C.TIME_UNSET;
    }

    public final long A() {
        if (this.f20828e0 == -1) {
            return Long.MAX_VALUE;
        }
        this.f20826c0.getClass();
        if (this.f20828e0 >= this.f20826c0.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f20826c0.getEventTime(this.f20828e0);
    }

    public final long B(long j10) {
        F3.m.y(j10 != C.TIME_UNSET);
        return j10 - this.l;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    public final void C() {
        p450w4.e eVar;
        i bVar;
        byte b10 = 1;
        this.f20822Y = true;
        r rVar = this.f20834k0;
        rVar.getClass();
        d.a aVar = this.f20821X;
        aVar.getClass();
        String str = rVar.f86915o;
        if (str != null) {
            int i10 = rVar.f86890L;
            switch (str.hashCode()) {
                case 930165504:
                    b10 = !str.equals(MimeTypes.APPLICATION_MP4CEA608) ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals(MimeTypes.APPLICATION_CEA608)) {
                        b10 = -1;
                    }
                    break;
                case 1566016562:
                    b10 = !str.equals(MimeTypes.APPLICATION_CEA708) ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    bVar = new p470x4.a(i10);
                    break;
                case 2:
                    bVar = new p470x4.b(i10, rVar.f86918r);
                    break;
                default:
                    eVar = aVar.f20817b;
                    if (eVar.a(rVar)) {
                        throw new IllegalArgumentException(A.b.e("Attempted to create decoder for unsupported MIME type: ", str));
                    }
                    n nVarC = eVar.c(rVar);
                    nVarC.getClass().getSimpleName().concat("Decoder");
                    bVar = new b(nVarC);
                    break;
                    break;
            }
        } else {
            eVar = aVar.f20817b;
            if (eVar.a(rVar)) {
                throw new IllegalArgumentException(A.b.e("Attempted to create decoder for unsupported MIME type: ", str));
            }
            n nVarC2 = eVar.c(rVar);
            nVarC2.getClass().getSimpleName().concat("Decoder");
            bVar = new b(nVarC2);
        }
        this.f20824a0 = bVar;
        bVar.a(this.f31658x);
    }

    public final void D() {
        this.f20825b0 = null;
        this.f20828e0 = -1;
        m mVar = this.f20826c0;
        if (mVar != null) {
            mVar.n();
            this.f20826c0 = null;
        }
        m mVar2 = this.f20827d0;
        if (mVar2 != null) {
            mVar2.n();
            this.f20827d0 = null;
        }
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(r rVar) {
        if (!Objects.equals(rVar.f86915o, "application/x-media3-cues")) {
            d.a aVar = this.f20821X;
            aVar.getClass();
            if (!aVar.f20817b.a(rVar)) {
                String str = rVar.f86915o;
                if (!Objects.equals(str, MimeTypes.APPLICATION_CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_MP4CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_CEA708)) {
                    return A.l(str) ? k.e(1, 0, 0, 0) : k.e(0, 0, 0, 0);
                }
            }
        }
        return k.e(rVar.f86894P == 0 ? 4 : 2, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        B3.c cVar = (B3.c) message.obj;
        l0 l0Var = cVar.f872a;
        androidx.media3.exoplayer.c.b bVar = this.f20830g0;
        androidx.media3.exoplayer.c.this.f31732m.f(27, new C2.b(l0Var, 2));
        androidx.media3.exoplayer.c cVar2 = androidx.media3.exoplayer.c.this;
        cVar2.f31716d0 = cVar;
        cVar2.f31732m.f(27, new M(cVar, 1));
        return true;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
        return this.f20833j0;
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
        r rVar = this.f20834k0;
        if (rVar != null) {
            if (Objects.equals(rVar.f86915o, "application/x-media3-cues")) {
                a aVar = this.f20820W;
                aVar.getClass();
                if (aVar.d(this.f20835l0) == Long.MIN_VALUE) {
                    try {
                        maybeThrowStreamError();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.f20833j0) {
                    return false;
                }
                if (this.f20832i0) {
                    m mVar = this.f20826c0;
                    long j10 = this.f20835l0;
                    if (mVar == null || mVar.getEventTimeCount() <= 0 || mVar.getEventTime(mVar.getEventTimeCount() - 1) <= j10) {
                        m mVar2 = this.f20827d0;
                        long j11 = this.f20835l0;
                        if ((mVar2 == null || mVar2.getEventTimeCount() <= 0 || mVar2.getEventTime(mVar2.getEventTimeCount() - 1) <= j11) && this.f20825b0 != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
        this.f20834k0 = null;
        this.f20836m0 = C.TIME_UNSET;
        B3.c cVar = new B3.c(B(this.f20835l0), l0.f22820e);
        Handler handler = this.f20829f0;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            androidx.media3.exoplayer.c.b bVar = this.f20830g0;
            androidx.media3.exoplayer.c.this.f31732m.f(27, new C2.b(cVar.f872a, 2));
            androidx.media3.exoplayer.c cVar2 = androidx.media3.exoplayer.c.this;
            cVar2.f31716d0 = cVar;
            cVar2.f31732m.f(27, new M(cVar, 1));
        }
        this.f20835l0 = C.TIME_UNSET;
        if (this.f20824a0 != null) {
            D();
            i iVar = this.f20824a0;
            iVar.getClass();
            iVar.release();
            this.f20824a0 = null;
            this.f20823Z = 0;
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long j10, boolean z10, boolean z11) {
        this.f20835l0 = j10;
        a aVar = this.f20820W;
        if (aVar != null) {
            aVar.clear();
        }
        B3.c cVar = new B3.c(B(this.f20835l0), l0.f22820e);
        Handler handler = this.f20829f0;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            androidx.media3.exoplayer.c.b bVar = this.f20830g0;
            androidx.media3.exoplayer.c.this.f31732m.f(27, new C2.b(cVar.f872a, 2));
            androidx.media3.exoplayer.c cVar2 = androidx.media3.exoplayer.c.this;
            cVar2.f31716d0 = cVar;
            cVar2.f31732m.f(27, new M(cVar, 1));
        }
        this.f20832i0 = false;
        this.f20833j0 = false;
        this.f20836m0 = C.TIME_UNSET;
        r rVar = this.f20834k0;
        if (rVar == null || Objects.equals(rVar.f86915o, "application/x-media3-cues")) {
            return;
        }
        if (this.f20823Z == 0) {
            D();
            i iVar = this.f20824a0;
            iVar.getClass();
            iVar.flush();
            iVar.a(this.f31658x);
            return;
        }
        D();
        i iVar2 = this.f20824a0;
        iVar2.getClass();
        iVar2.release();
        this.f20824a0 = null;
        this.f20823Z = 0;
        C();
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long j10, long j11) throws H3.e {
        boolean z10;
        C1281b0 c1281b0;
        boolean z11;
        long eventTime;
        int i10 = 2;
        int i11 = 1;
        if (this.f31643H) {
            long j12 = this.f20836m0;
            if (j12 != C.TIME_UNSET && j10 >= j12) {
                D();
                this.f20833j0 = true;
            }
        }
        if (this.f20833j0) {
            return;
        }
        r rVar = this.f20834k0;
        rVar.getClass();
        boolean zEquals = Objects.equals(rVar.f86915o, "application/x-media3-cues");
        androidx.media3.exoplayer.c.b bVar = this.f20830g0;
        Handler handler = this.f20829f0;
        boolean zC = false;
        zC = false;
        zC = false;
        C1281b0 c1281b1 = this.f20831h0;
        if (zEquals) {
            this.f20820W.getClass();
            if (!this.f20832i0) {
                f fVar = this.f20819V;
                if (y(c1281b1, fVar, 0) == -4) {
                    if (fVar.e(4)) {
                        this.f20832i0 = true;
                    } else {
                        fVar.p();
                        ByteBuffer byteBuffer = fVar.f6068d;
                        byteBuffer.getClass();
                        long j13 = fVar.f6070f;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.f20818U.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        E.b bVar2 = E.f22670b;
                        E.a aVar = new E.a();
                        for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i12);
                            bundle2.getClass();
                            aVar.c(B3.a.b(bundle2));
                        }
                        p450w4.c cVar = new p450w4.c(aVar.g(), j13, bundle.getLong("d"));
                        fVar.g();
                        zC = this.f20820W.c(cVar, j10);
                    }
                }
            }
            long jD = this.f20820W.d(this.f20835l0);
            if (jD == Long.MIN_VALUE && this.f20832i0 && !zC) {
                this.f20833j0 = true;
            }
            if (jD != Long.MIN_VALUE && jD <= j10) {
                zC = true;
            }
            if (zC) {
                E<B3.a> eA = this.f20820W.a(j10);
                long jB = this.f20820W.b(j10);
                B3.c cVar2 = new B3.c(B(jB), eA);
                if (handler != null) {
                    handler.obtainMessage(1, cVar2).sendToTarget();
                } else {
                    androidx.media3.exoplayer.c.this.f31732m.f(27, new C2.b(cVar2.f872a, i10));
                    androidx.media3.exoplayer.c cVar3 = androidx.media3.exoplayer.c.this;
                    cVar3.f31716d0 = cVar2;
                    cVar3.f31732m.f(27, new M(cVar2, i11));
                }
                this.f20820W.e(jB);
            }
            this.f20835l0 = j10;
            return;
        }
        z();
        this.f20835l0 = j10;
        if (this.f20827d0 == null) {
            i iVar = this.f20824a0;
            iVar.getClass();
            iVar.setPositionUs(j10);
            try {
                i iVar2 = this.f20824a0;
                iVar2.getClass();
                this.f20827d0 = iVar2.dequeueOutputBuffer();
            } catch (j e10) {
                C1005x.e("Subtitle decoding failed. streamFormat=" + this.f20834k0, e10);
                B3.c cVar4 = new B3.c(B(this.f20835l0), l0.f22820e);
                if (handler != null) {
                    handler.obtainMessage(1, cVar4).sendToTarget();
                } else {
                    androidx.media3.exoplayer.c.this.f31732m.f(27, new C2.b(cVar4.f872a, i10));
                    androidx.media3.exoplayer.c cVar5 = androidx.media3.exoplayer.c.this;
                    cVar5.f31716d0 = cVar4;
                    cVar5.f31732m.f(27, new M(cVar4, i11));
                }
                D();
                i iVar3 = this.f20824a0;
                iVar3.getClass();
                iVar3.release();
                this.f20824a0 = null;
                this.f20823Z = 0;
                C();
                return;
            }
        }
        if (this.f31655h != 2) {
            return;
        }
        if (this.f20826c0 != null) {
            long jA = A();
            z10 = false;
            while (jA <= j10) {
                this.f20828e0++;
                jA = A();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        m mVar = this.f20827d0;
        if (mVar == null) {
            c1281b0 = c1281b1;
            z11 = z10;
        } else if (mVar.e(4)) {
            if (!z10 && A() == Long.MAX_VALUE) {
                if (this.f20823Z == 2) {
                    D();
                    i iVar4 = this.f20824a0;
                    iVar4.getClass();
                    iVar4.release();
                    this.f20824a0 = null;
                    this.f20823Z = 0;
                    C();
                } else {
                    D();
                    this.f20833j0 = true;
                }
            }
            c1281b0 = c1281b1;
            z11 = z10;
        } else {
            c1281b0 = c1281b1;
            z11 = z10;
            if (mVar.f6073b <= j10) {
                m mVar2 = this.f20826c0;
                if (mVar2 != null) {
                    mVar2.n();
                }
                this.f20828e0 = mVar.getNextEventTimeIndex(j10);
                this.f20826c0 = mVar;
                this.f20827d0 = null;
                z11 = true;
            }
        }
        if (z11) {
            this.f20826c0.getClass();
            int nextEventTimeIndex = this.f20826c0.getNextEventTimeIndex(j10);
            if (nextEventTimeIndex == 0 || this.f20826c0.getEventTimeCount() == 0) {
                eventTime = this.f20826c0.f6073b;
            } else if (nextEventTimeIndex == -1) {
                m mVar3 = this.f20826c0;
                eventTime = mVar3.getEventTime(mVar3.getEventTimeCount() - 1);
            } else {
                eventTime = this.f20826c0.getEventTime(nextEventTimeIndex - 1);
            }
            B3.c cVar6 = new B3.c(B(eventTime), this.f20826c0.getCues(j10));
            if (handler != null) {
                handler.obtainMessage(1, cVar6).sendToTarget();
            } else {
                androidx.media3.exoplayer.c.this.f31732m.f(27, new C2.b(cVar6.f872a, i10));
                androidx.media3.exoplayer.c cVar7 = androidx.media3.exoplayer.c.this;
                cVar7.f31716d0 = cVar6;
                cVar7.f31732m.f(27, new M(cVar6, i11));
            }
        }
        if (this.f20823Z == 2) {
            return;
        }
        while (!this.f20832i0) {
            try {
                l lVarDequeueInputBuffer = this.f20825b0;
                if (lVarDequeueInputBuffer == null) {
                    i iVar5 = this.f20824a0;
                    iVar5.getClass();
                    lVarDequeueInputBuffer = iVar5.dequeueInputBuffer();
                    if (lVarDequeueInputBuffer == null) {
                        return;
                    } else {
                        this.f20825b0 = lVarDequeueInputBuffer;
                    }
                }
                if (this.f20823Z == 1) {
                    lVarDequeueInputBuffer.f6053a = 4;
                    i iVar6 = this.f20824a0;
                    iVar6.getClass();
                    iVar6.b(lVarDequeueInputBuffer);
                    this.f20825b0 = null;
                    this.f20823Z = 2;
                    return;
                }
                int iY = y(c1281b0, lVarDequeueInputBuffer, 0);
                if (iY == -4) {
                    if (lVarDequeueInputBuffer.e(4)) {
                        this.f20832i0 = true;
                        this.f20822Y = false;
                    } else {
                        r rVar2 = (r) c1281b0.f7018b;
                        if (rVar2 == null) {
                            return;
                        }
                        lVarDequeueInputBuffer.f80230j = rVar2.f86920t;
                        lVarDequeueInputBuffer.p();
                        this.f20822Y &= !lVarDequeueInputBuffer.e(1);
                    }
                    if (!this.f20822Y) {
                        i iVar7 = this.f20824a0;
                        iVar7.getClass();
                        iVar7.b(lVarDequeueInputBuffer);
                        this.f20825b0 = null;
                    }
                } else if (iY == -3) {
                    return;
                }
            } catch (j e11) {
                C1005x.e("Subtitle decoding failed. streamFormat=" + this.f20834k0, e11);
                B3.c cVar8 = new B3.c(B(this.f20835l0), l0.f22820e);
                if (handler != null) {
                    handler.obtainMessage(1, cVar8).sendToTarget();
                } else {
                    androidx.media3.exoplayer.c.this.f31732m.f(27, new C2.b(cVar8.f872a, i10));
                    androidx.media3.exoplayer.c cVar9 = androidx.media3.exoplayer.c.this;
                    cVar9.f31716d0 = cVar8;
                    cVar9.f31732m.f(27, new M(cVar8, i11));
                }
                D();
                i iVar8 = this.f20824a0;
                iVar8.getClass();
                iVar8.release();
                this.f20824a0 = null;
                this.f20823Z = 0;
                C();
                return;
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void w(r[] rVarArr, long j10, long j11, InterfaceC1871v.b bVar) {
        r rVar = rVarArr[0];
        this.f20834k0 = rVar;
        if (Objects.equals(rVar.f86915o, "application/x-media3-cues")) {
            this.f20820W = this.f20834k0.f86891M == 1 ? new c() : new Dg.i();
            return;
        }
        z();
        if (this.f20824a0 != null) {
            this.f20823Z = 1;
        } else {
            C();
        }
    }

    public final void z() {
        boolean z10 = Objects.equals(this.f20834k0.f86915o, MimeTypes.APPLICATION_CEA608) || Objects.equals(this.f20834k0.f86915o, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(this.f20834k0.f86915o, MimeTypes.APPLICATION_CEA708);
        String str = this.f20834k0.f86915o;
        if (!z10) {
            throw new IllegalStateException(Bd.c.k("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
        }
    }
}
