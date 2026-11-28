package O3;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends H3.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f14472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14473k;
    public int l;

    @Override // H3.f
    public final void g() {
        super.g();
        this.f14473k = 0;
    }

    public final boolean q(H3.f fVar) {
        ByteBuffer byteBuffer;
        F3.m.n(!fVar.e(C.BUFFER_FLAG_ENCRYPTED));
        F3.m.n(!fVar.e(268435456));
        F3.m.n(!fVar.e(4));
        if (r()) {
            if (this.f14473k >= this.l) {
                return false;
            }
            ByteBuffer byteBuffer2 = fVar.f6068d;
            if (byteBuffer2 != null && (byteBuffer = this.f6068d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i10 = this.f14473k;
        this.f14473k = i10 + 1;
        if (i10 == 0) {
            this.f6070f = fVar.f6070f;
            if (fVar.e(1)) {
                this.f6053a = 1;
            }
        }
        ByteBuffer byteBuffer3 = fVar.f6068d;
        if (byteBuffer3 != null) {
            o(byteBuffer3.remaining());
            this.f6068d.put(byteBuffer3);
        }
        this.f14472j = fVar.f6070f;
        return true;
    }

    public final boolean r() {
        return this.f14473k > 0;
    }
}
