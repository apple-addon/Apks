package O3;

import C3.C0991i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f14459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f14460c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f14465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f14466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f14467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f14468k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IllegalStateException f14470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u.b f14471o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14458a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0991i f14461d = new C0991i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0991i f14462e = new C0991i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque<MediaCodec.BufferInfo> f14463f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque<MediaFormat> f14464g = new ArrayDeque<>();

    public g(HandlerThread handlerThread) {
        this.f14459b = handlerThread;
    }

    public final void a() {
        ArrayDeque<MediaFormat> arrayDeque = this.f14464g;
        if (!arrayDeque.isEmpty()) {
            this.f14466i = arrayDeque.getLast();
        }
        C0991i c0991i = this.f14461d;
        c0991i.f1759c = c0991i.f1758b;
        C0991i c0991i2 = this.f14462e;
        c0991i2.f1759c = c0991i2.f1758b;
        this.f14463f.clear();
        arrayDeque.clear();
    }

    public final void b() {
        IllegalStateException illegalStateException = this.f14470n;
        if (illegalStateException != null) {
            this.f14470n = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.f14467j;
        if (codecException != null) {
            this.f14467j = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.f14468k;
        if (cryptoException == null) {
            return;
        }
        this.f14468k = null;
        throw cryptoException;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f14458a) {
            this.f14468k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f14458a) {
            this.f14467j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        androidx.media3.exoplayer.j.a aVar;
        synchronized (this.f14458a) {
            this.f14461d.a(i10);
            u.b bVar = this.f14471o;
            if (bVar != null && (aVar = u.this.f14553k0) != null) {
                aVar.b();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        androidx.media3.exoplayer.j.a aVar;
        synchronized (this.f14458a) {
            try {
                MediaFormat mediaFormat = this.f14466i;
                if (mediaFormat != null) {
                    this.f14462e.a(-2);
                    this.f14464g.add(mediaFormat);
                    this.f14466i = null;
                }
                this.f14462e.a(i10);
                this.f14463f.add(bufferInfo);
                u.b bVar = this.f14471o;
                if (bVar != null && (aVar = u.this.f14553k0) != null) {
                    aVar.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f14458a) {
            this.f14462e.a(-2);
            this.f14464g.add(mediaFormat);
            this.f14466i = null;
        }
    }
}
