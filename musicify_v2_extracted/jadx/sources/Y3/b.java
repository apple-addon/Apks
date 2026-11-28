package Y3;

import C3.K;
import C3.d0;
import I3.C1281b0;
import I3.C1290k;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.media3.exoplayer.a {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final H3.f f26607U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final K f26608V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public a f26609W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f26610X;

    public b() {
        super(6);
        this.f26607U = new H3.f(1);
        this.f26608V = new K();
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(r rVar) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(rVar.f86915o) ? androidx.media3.exoplayer.k.e(4, 0, 0, 0) : androidx.media3.exoplayer.k.e(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public final void handleMessage(int i10, Object obj) throws C1290k {
        if (i10 == 8) {
            this.f26609W = (a) obj;
        }
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
        a aVar = this.f26609W;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long j10, boolean z10, boolean z11) {
        this.f26610X = Long.MIN_VALUE;
        a aVar = this.f26609W;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long j10, long j11) {
        float[] fArr;
        while (!hasReadStreamToEnd() && this.f26610X < 100000 + j10) {
            H3.f fVar = this.f26607U;
            fVar.g();
            C1281b0 c1281b0 = this.f31650c;
            c1281b0.a();
            if (y(c1281b0, fVar, 0) != -4 || fVar.e(4)) {
                return;
            }
            long j12 = fVar.f6070f;
            this.f26610X = j12;
            boolean z10 = j12 < this.f31658x;
            if (this.f26609W != null && !z10) {
                fVar.p();
                ByteBuffer byteBuffer = fVar.f6068d;
                int i10 = d0.f1720a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    K k10 = this.f26608V;
                    k10.L(bArrArray, iLimit);
                    k10.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i11 = 0; i11 < 3; i11++) {
                        fArr2[i11] = Float.intBitsToFloat(k10.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f26609W.onCameraMotion(this.f26610X - this.l, fArr);
                }
            }
        }
    }
}
