package p297O3;

import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import p112F3.C1255m;
import p154H3.C1890f;

/* JADX INFO: renamed from: O3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4325h extends C1890f {

    /* JADX INFO: renamed from: j */
    public long f14656j;

    /* JADX INFO: renamed from: k */
    public int f14657k;

    /* JADX INFO: renamed from: l */
    public int f14658l;

    @Override // p154H3.C1890f
    /* JADX INFO: renamed from: g */
    public final void mo3180g() {
        super.mo3180g();
        this.f14657k = 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m6589q(C1890f c1890f) {
        ByteBuffer byteBuffer;
        C1255m.m2200n(!c1890f.m3177e(C16311C.BUFFER_FLAG_ENCRYPTED));
        C1255m.m2200n(!c1890f.m3177e(268435456));
        C1255m.m2200n(!c1890f.m3177e(4));
        if (m6590r()) {
            if (this.f14657k >= this.f14658l) {
                return false;
            }
            ByteBuffer byteBuffer2 = c1890f.f6118d;
            if (byteBuffer2 != null && (byteBuffer = this.f6118d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i10 = this.f14657k;
        this.f14657k = i10 + 1;
        if (i10 == 0) {
            this.f6120f = c1890f.f6120f;
            if (c1890f.m3177e(1)) {
                this.f6103a = 1;
            }
        }
        ByteBuffer byteBuffer3 = c1890f.f6118d;
        if (byteBuffer3 != null) {
            m3182o(byteBuffer3.remaining());
            this.f6118d.put(byteBuffer3);
        }
        this.f14656j = c1890f.f6120f;
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6590r() {
        return this.f14657k > 0;
    }
}
