package H3;

import java.nio.ByteBuffer;
import p509z3.r;
import p509z3.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends H3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f6066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f6067c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f6068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f6071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6072h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends IllegalStateException {
    }

    static {
        x.a("media3.decoder");
    }

    public f(int i10) {
        this.f6072h = i10;
    }

    public void g() {
        this.f6053a = 0;
        ByteBuffer byteBuffer = this.f6068d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f6071g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f6069e = false;
    }

    public final ByteBuffer n(int i10) {
        int i11 = this.f6072h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f6068d;
        throw new a(B3.b.a("Buffer too small (", byteBuffer == null ? 0 : byteBuffer.capacity(), " < ", i10, ")"));
    }

    public final void o(int i10) {
        ByteBuffer byteBuffer = this.f6068d;
        if (byteBuffer == null) {
            this.f6068d = n(i10);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i11 = i10 + iPosition;
        if (iCapacity >= i11) {
            this.f6068d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferN = n(i11);
        byteBufferN.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferN.put(byteBuffer);
        }
        this.f6068d = byteBufferN;
    }

    public final void p() {
        ByteBuffer byteBuffer = this.f6068d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f6071g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
