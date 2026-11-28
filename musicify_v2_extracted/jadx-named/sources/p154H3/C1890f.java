package p154H3;

import java.nio.ByteBuffer;
import p025B3.C0230b;
import p987z3.C25739r;
import p987z3.C25745x;

/* JADX INFO: renamed from: H3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1890f extends AbstractC1885a {

    /* JADX INFO: renamed from: b */
    public C25739r f6116b;

    /* JADX INFO: renamed from: c */
    public final C1887c f6117c = new C1887c();

    /* JADX INFO: renamed from: d */
    public ByteBuffer f6118d;

    /* JADX INFO: renamed from: e */
    public boolean f6119e;

    /* JADX INFO: renamed from: f */
    public long f6120f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f6121g;

    /* JADX INFO: renamed from: h */
    public final int f6122h;

    /* JADX INFO: renamed from: H3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends IllegalStateException {
    }

    static {
        C25745x.m32169a("media3.decoder");
    }

    public C1890f(int i10) {
        this.f6122h = i10;
    }

    /* JADX INFO: renamed from: g */
    public void mo3180g() {
        this.f6103a = 0;
        ByteBuffer byteBuffer = this.f6118d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f6121g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f6119e = false;
    }

    /* JADX INFO: renamed from: n */
    public final ByteBuffer m3181n(int i10) {
        int i11 = this.f6122h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f6118d;
        throw new a(C0230b.m479a("Buffer too small (", byteBuffer == null ? 0 : byteBuffer.capacity(), " < ", i10, ")"));
    }

    /* JADX INFO: renamed from: o */
    public final void m3182o(int i10) {
        ByteBuffer byteBuffer = this.f6118d;
        if (byteBuffer == null) {
            this.f6118d = m3181n(i10);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i11 = i10 + iPosition;
        if (iCapacity >= i11) {
            this.f6118d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM3181n = m3181n(i11);
        byteBufferM3181n.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM3181n.put(byteBuffer);
        }
        this.f6118d = byteBufferM3181n;
    }

    /* JADX INFO: renamed from: p */
    public final void m3183p() {
        ByteBuffer byteBuffer = this.f6118d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f6121g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
