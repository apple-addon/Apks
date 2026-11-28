package O3;

import X3.C2715i;
import android.annotation.SuppressLint;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f14428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f14429b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements o.b {
        public static MediaCodec b(o.a aVar) throws IOException {
            r rVar = aVar.f14480a;
            StringBuilder sb2 = new StringBuilder("createCodec:");
            String str = rVar.f14487a;
            sb2.append(str);
            Trace.beginSection(sb2.toString());
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            return mediaCodecCreateByCodecName;
        }

        @Override // O3.o.b
        @SuppressLint({"WrongConstant"})
        public final o a(o.a aVar) throws IOException {
            MediaCodec mediaCodecB = null;
            try {
                mediaCodecB = b(aVar);
                Trace.beginSection("configureCodec");
                Surface surface = aVar.f14483d;
                mediaCodecB.configure(aVar.f14481b, surface, aVar.f14484e, (surface == null && aVar.f14480a.f14494h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                Trace.endSection();
                Trace.beginSection("startCodec");
                mediaCodecB.start();
                Trace.endSection();
                return new A(mediaCodecB, aVar.f14485f);
            } catch (IOException | RuntimeException e10) {
                if (mediaCodecB != null) {
                    mediaCodecB.release();
                }
                throw e10;
            }
        }
    }

    public A(MediaCodec mediaCodec, n nVar) {
        this.f14428a = mediaCodec;
        this.f14429b = nVar;
        if (Build.VERSION.SDK_INT < 35 || nVar == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = nVar.f14477c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            F3.m.y(nVar.f14475a.add(mediaCodec));
        }
    }

    @Override // O3.o
    public final void a(int i10, H3.c cVar, long j10, int i11) {
        Objects.toString(cVar);
        this.f14428a.queueSecureInputBuffer(i10, 0, cVar.f6062i, j10, i11);
    }

    @Override // O3.o
    public final void b(Bundle bundle) {
        this.f14428a.setParameters(bundle);
    }

    @Override // O3.o
    public final void c(int i10, int i11, long j10, int i12) {
        this.f14428a.queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // O3.o
    public final MediaFormat f() {
        return this.f14428a.getOutputFormat();
    }

    @Override // O3.o
    public final void flush() {
        this.f14428a.flush();
    }

    @Override // O3.o
    public final void g() {
        this.f14428a.detachOutputSurface();
    }

    @Override // O3.o
    public final ByteBuffer h(int i10) {
        return this.f14428a.getInputBuffer(i10);
    }

    @Override // O3.o
    public final void i(Surface surface) {
        Objects.toString(surface);
        this.f14428a.setOutputSurface(surface);
    }

    @Override // O3.o
    public final void j(int i10) {
        this.f14428a.releaseOutputBuffer(i10, false);
    }

    @Override // O3.o
    public final void k(int i10, long j10) {
        this.f14428a.releaseOutputBuffer(i10, j10);
    }

    @Override // O3.o
    public final int l() {
        return this.f14428a.dequeueInputBuffer(0L);
    }

    @Override // O3.o
    public final int m(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f14428a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // O3.o
    public final ByteBuffer n(int i10) {
        return this.f14428a.getOutputBuffer(i10);
    }

    @Override // O3.o
    public final void o(ArrayList arrayList) {
        this.f14428a.subscribeToVendorParameters(arrayList);
    }

    @Override // O3.o
    public final void p(ArrayList arrayList) {
        this.f14428a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // O3.o
    public final void q(final C2715i.e eVar, Handler handler) {
        this.f14428a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: O3.z
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f14591a.getClass();
                eVar.a(j10);
            }
        }, handler);
    }

    @Override // O3.o
    public final void release() {
        n nVar = this.f14429b;
        MediaCodec mediaCodec = this.f14428a;
        try {
            if (Build.VERSION.SDK_INT < 33) {
                mediaCodec.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && nVar != null) {
                nVar.a(mediaCodec);
            }
            mediaCodec.release();
        }
    }

    @Override // O3.o
    public final void setVideoScalingMode(int i10) {
        this.f14428a.setVideoScalingMode(i10);
    }
}
