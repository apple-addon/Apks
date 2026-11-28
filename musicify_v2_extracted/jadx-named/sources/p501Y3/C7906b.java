package p501Y3;

import androidx.media3.exoplayer.AbstractC9198a;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import p047C3.C0497K;
import p047C3.C0519d0;
import p154H3.C1890f;
import p174I3.C2209b0;
import p174I3.C2226k;
import p987z3.C25739r;

/* JADX INFO: renamed from: Y3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7906b extends AbstractC9198a {

    /* JADX INFO: renamed from: U */
    public final C1890f f26965U;

    /* JADX INFO: renamed from: V */
    public final C0497K f26966V;

    /* JADX INFO: renamed from: W */
    public InterfaceC7905a f26967W;

    /* JADX INFO: renamed from: X */
    public long f26968X;

    public C7906b() {
        super(6);
        this.f26965U = new C1890f(1);
        this.f26966V = new C0497K();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9235k
    /* JADX INFO: renamed from: a */
    public final int mo5814a(C25739r c25739r) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(c25739r.f88847o) ? InterfaceC9235k.m13040e(4, 0, 0, 0) : InterfaceC9235k.m13040e(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j, androidx.media3.exoplayer.InterfaceC9235k
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.C9232i.b
    public final void handleMessage(int i10, Object obj) throws C2226k {
        if (i10 == 8) {
            this.f26967W = (InterfaceC7905a) obj;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: p */
    public final void mo4999p() {
        InterfaceC7905a interfaceC7905a = this.f26967W;
        if (interfaceC7905a != null) {
            interfaceC7905a.onCameraMotionReset();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: r */
    public final void mo5001r(long j10, boolean z10, boolean z11) {
        this.f26968X = Long.MIN_VALUE;
        InterfaceC7905a interfaceC7905a = this.f26967W;
        if (interfaceC7905a != null) {
            interfaceC7905a.onCameraMotionReset();
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void render(long j10, long j11) {
        float[] fArr;
        while (!hasReadStreamToEnd() && this.f26968X < 100000 + j10) {
            C1890f c1890f = this.f26965U;
            c1890f.mo3180g();
            C2209b0 c2209b0 = this.f32117c;
            c2209b0.m3573a();
            if (m12837y(c2209b0, c1890f, 0) != -4 || c1890f.m3177e(4)) {
                return;
            }
            long j12 = c1890f.f6120f;
            this.f26968X = j12;
            boolean z10 = j12 < this.f32126x;
            if (this.f26967W != null && !z10) {
                c1890f.m3183p();
                ByteBuffer byteBuffer = c1890f.f6118d;
                int i10 = C0519d0.f1713a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    C0497K c0497k = this.f26966V;
                    c0497k.m881L(bArrArray, iLimit);
                    c0497k.m883N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i11 = 0; i11 < 3; i11++) {
                        fArr2[i11] = Float.intBitsToFloat(c0497k.m896o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f26967W.onCameraMotion(this.f26968X - this.f32125l, fArr);
                }
            }
        }
    }
}
