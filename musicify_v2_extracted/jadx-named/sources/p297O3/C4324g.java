package p297O3;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.exoplayer.InterfaceC9234j;
import java.util.ArrayDeque;
import p047C3.C0528i;

/* JADX INFO: renamed from: O3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4324g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    public final HandlerThread f14642b;

    /* JADX INFO: renamed from: c */
    public Handler f14643c;

    /* JADX INFO: renamed from: h */
    public MediaFormat f14648h;

    /* JADX INFO: renamed from: i */
    public MediaFormat f14649i;

    /* JADX INFO: renamed from: j */
    public MediaCodec.CodecException f14650j;

    /* JADX INFO: renamed from: k */
    public MediaCodec.CryptoException f14651k;

    /* JADX INFO: renamed from: l */
    public long f14652l;

    /* JADX INFO: renamed from: m */
    public boolean f14653m;

    /* JADX INFO: renamed from: n */
    public IllegalStateException f14654n;

    /* JADX INFO: renamed from: o */
    public AbstractC4338u.b f14655o;

    /* JADX INFO: renamed from: a */
    public final Object f14641a = new Object();

    /* JADX INFO: renamed from: d */
    public final C0528i f14644d = new C0528i();

    /* JADX INFO: renamed from: e */
    public final C0528i f14645e = new C0528i();

    /* JADX INFO: renamed from: f */
    public final ArrayDeque<MediaCodec.BufferInfo> f14646f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g */
    public final ArrayDeque<MediaFormat> f14647g = new ArrayDeque<>();

    public C4324g(HandlerThread handlerThread) {
        this.f14642b = handlerThread;
    }

    /* JADX INFO: renamed from: a */
    public final void m6587a() {
        ArrayDeque<MediaFormat> arrayDeque = this.f14647g;
        if (!arrayDeque.isEmpty()) {
            this.f14649i = arrayDeque.getLast();
        }
        C0528i c0528i = this.f14644d;
        c0528i.f1753c = c0528i.f1752b;
        C0528i c0528i2 = this.f14645e;
        c0528i2.f1753c = c0528i2.f1752b;
        this.f14646f.clear();
        arrayDeque.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m6588b() {
        IllegalStateException illegalStateException = this.f14654n;
        if (illegalStateException != null) {
            this.f14654n = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.f14650j;
        if (codecException != null) {
            this.f14650j = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.f14651k;
        if (cryptoException == null) {
            return;
        }
        this.f14651k = null;
        throw cryptoException;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f14641a) {
            this.f14651k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f14641a) {
            this.f14650j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        InterfaceC9234j.a aVar;
        synchronized (this.f14641a) {
            this.f14644d.m1021a(i10);
            AbstractC4338u.b bVar = this.f14655o;
            if (bVar != null && (aVar = AbstractC4338u.this.f14739k0) != null) {
                aVar.mo12957b();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        InterfaceC9234j.a aVar;
        synchronized (this.f14641a) {
            try {
                MediaFormat mediaFormat = this.f14649i;
                if (mediaFormat != null) {
                    this.f14645e.m1021a(-2);
                    this.f14647g.add(mediaFormat);
                    this.f14649i = null;
                }
                this.f14645e.m1021a(i10);
                this.f14646f.add(bufferInfo);
                AbstractC4338u.b bVar = this.f14655o;
                if (bVar != null && (aVar = AbstractC4338u.this.f14739k0) != null) {
                    aVar.mo12957b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f14641a) {
            this.f14645e.m1021a(-2);
            this.f14647g.add(mediaFormat);
            this.f14649i = null;
        }
    }
}
