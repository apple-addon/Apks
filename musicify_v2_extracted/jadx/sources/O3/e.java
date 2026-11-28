package O3;

import C3.C0991i;
import C3.d0;
import J4.A2;
import J4.B2;
import X3.C2715i;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f14435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f14436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f14437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f14438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14440f = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements o.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f14441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f14442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14443c = true;

        public a(c cVar, d dVar) {
            this.f14441a = cVar;
            this.f14442b = dVar;
        }

        @Override // O3.o.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final e a(o.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            p fVar;
            int i10;
            String str = aVar.f14480a.f14487a;
            e eVar = null;
            try {
                Trace.beginSection("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (!this.f14443c || Build.VERSION.SDK_INT < 36) {
                        fVar = new f(mediaCodecCreateByCodecName, (HandlerThread) this.f14442b.get());
                        i10 = 0;
                    } else {
                        fVar = new B(mediaCodecCreateByCodecName);
                        i10 = 4;
                    }
                    e eVar2 = new e(mediaCodecCreateByCodecName, (HandlerThread) this.f14441a.get(), fVar, aVar.f14485f);
                    try {
                        Trace.endSection();
                        Surface surface = aVar.f14483d;
                        if (surface == null && aVar.f14480a.f14494h && Build.VERSION.SDK_INT >= 35) {
                            i10 |= 8;
                        }
                        e.r(eVar2, aVar.f14481b, surface, aVar.f14484e, i10);
                        return eVar2;
                    } catch (Exception e10) {
                        e = e10;
                        eVar = eVar2;
                        if (eVar != null) {
                            eVar.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    public e(MediaCodec mediaCodec, HandlerThread handlerThread, p pVar, n nVar) {
        this.f14435a = mediaCodec;
        this.f14436b = new g(handlerThread);
        this.f14437c = pVar;
        this.f14438d = nVar;
    }

    public static void r(e eVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        n nVar;
        LoudnessCodecController loudnessCodecController;
        Objects.toString(mediaFormat);
        Objects.toString(surface);
        Objects.toString(mediaCrypto);
        g gVar = eVar.f14436b;
        F3.m.y(gVar.f14460c == null);
        HandlerThread handlerThread = gVar.f14459b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = eVar.f14435a;
        mediaCodec.setCallback(gVar, handler);
        gVar.f14460c = handler;
        mediaCodec.getName();
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i10);
        Trace.endSection();
        eVar.f14437c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (nVar = eVar.f14438d) != null && ((loudnessCodecController = nVar.f14477c) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            F3.m.y(nVar.f14475a.add(mediaCodec));
        }
        eVar.f14440f = 1;
    }

    public static String s(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // O3.o
    public final void a(int i10, H3.c cVar, long j10, int i11) {
        this.f14437c.a(i10, cVar, j10, i11);
    }

    @Override // O3.o
    public final void b(Bundle bundle) {
        this.f14437c.b(bundle);
    }

    @Override // O3.o
    public final void c(int i10, int i11, long j10, int i12) {
        this.f14437c.c(i10, i11, j10, i12);
    }

    @Override // O3.o
    public final void d(t tVar) {
        A2 a10 = new A2(this, tVar);
        g gVar = this.f14436b;
        synchronized (gVar.f14458a) {
            gVar.b();
            a10.run();
        }
    }

    @Override // O3.o
    public final boolean e(u.b bVar) {
        g gVar = this.f14436b;
        synchronized (gVar.f14458a) {
            gVar.f14471o = bVar;
        }
        return true;
    }

    @Override // O3.o
    public final MediaFormat f() {
        MediaFormat mediaFormat;
        g gVar = this.f14436b;
        synchronized (gVar.f14458a) {
            try {
                mediaFormat = gVar.f14465h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    @Override // O3.o
    public final void flush() {
        this.f14437c.flush();
        try {
            this.f14435a.flush();
            g gVar = this.f14436b;
            synchronized (gVar.f14458a) {
                gVar.l++;
                Handler handler = gVar.f14460c;
                int i10 = d0.f1720a;
                handler.post(new B2(gVar, 1));
            }
            this.f14435a.start();
        } catch (MediaCodec.CodecException e10) {
            this.f14435a.getName();
            String str = Build.MODEL;
            throw e10;
        }
    }

    @Override // O3.o
    public final void g() {
        this.f14435a.detachOutputSurface();
    }

    @Override // O3.o
    public final ByteBuffer h(int i10) {
        return this.f14435a.getInputBuffer(i10);
    }

    @Override // O3.o
    public final void i(Surface surface) {
        Objects.toString(surface);
        this.f14435a.setOutputSurface(surface);
    }

    @Override // O3.o
    public final void j(int i10) {
        this.f14435a.releaseOutputBuffer(i10, false);
    }

    @Override // O3.o
    public final void k(int i10, long j10) {
        this.f14435a.releaseOutputBuffer(i10, j10);
    }

    @Override // O3.o
    public final int l() {
        this.f14437c.d();
        g gVar = this.f14436b;
        synchronized (gVar.f14458a) {
            try {
                gVar.b();
                int i10 = -1;
                if (gVar.l > 0 || gVar.f14469m) {
                    return -1;
                }
                C0991i c0991i = gVar.f14461d;
                int i11 = c0991i.f1758b;
                int i12 = c0991i.f1759c;
                if (!(i11 == i12)) {
                    if (i11 == i12) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i10 = c0991i.f1757a[i11];
                    c0991i.f1758b = (i11 + 1) & c0991i.f1760d;
                }
                return i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // O3.o
    public final int m(MediaCodec.BufferInfo bufferInfo) {
        this.f14437c.d();
        g gVar = this.f14436b;
        synchronized (gVar.f14458a) {
            try {
                gVar.b();
                if (gVar.l > 0 || gVar.f14469m) {
                    return -1;
                }
                C0991i c0991i = gVar.f14462e;
                int i10 = c0991i.f1758b;
                int i11 = c0991i.f1759c;
                if (i10 == i11) {
                    return -1;
                }
                if (i10 == i11) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i12 = c0991i.f1757a[i10];
                c0991i.f1758b = c0991i.f1760d & (i10 + 1);
                if (i12 >= 0) {
                    gVar.f14465h.getClass();
                    MediaCodec.BufferInfo bufferInfoRemove = gVar.f14463f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (i12 == -2) {
                    gVar.f14465h = gVar.f14464g.remove();
                }
                return i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // O3.o
    public final ByteBuffer n(int i10) {
        return this.f14435a.getOutputBuffer(i10);
    }

    @Override // O3.o
    public final void o(ArrayList arrayList) {
        this.f14435a.subscribeToVendorParameters(arrayList);
    }

    @Override // O3.o
    public final void p(ArrayList arrayList) {
        this.f14435a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // O3.o
    public final void q(final C2715i.e eVar, Handler handler) {
        this.f14435a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: O3.b
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f14431a.getClass();
                eVar.a(j10);
            }
        }, handler);
    }

    @Override // O3.o
    public final void release() {
        n nVar;
        n nVar2;
        try {
            if (this.f14440f == 1) {
                this.f14437c.shutdown();
                g gVar = this.f14436b;
                synchronized (gVar.f14458a) {
                    gVar.f14469m = true;
                    gVar.f14459b.quit();
                    gVar.a();
                }
            }
            this.f14440f = 2;
            if (this.f14439e) {
                return;
            }
            try {
                if (Build.VERSION.SDK_INT < 33) {
                    this.f14435a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (nVar2 = this.f14438d) != null) {
                    nVar2.a(this.f14435a);
                }
                this.f14435a.release();
                this.f14439e = true;
            }
        } catch (Throwable th2) {
            if (!this.f14439e) {
                try {
                    if (Build.VERSION.SDK_INT < 33) {
                        this.f14435a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (nVar = this.f14438d) != null) {
                        nVar.a(this.f14435a);
                    }
                    this.f14435a.release();
                    this.f14439e = true;
                }
            }
            throw th2;
        }
    }

    @Override // O3.o
    public final void setVideoScalingMode(int i10) {
        this.f14435a.setVideoScalingMode(i10);
    }
}
