package p297O3;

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
import p112F3.C1255m;
import p154H3.C1887c;
import p481X3.C7642i;

/* JADX INFO: renamed from: O3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4316A implements InterfaceC4332o {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f14611a;

    /* JADX INFO: renamed from: b */
    public final C4331n f14612b;

    /* JADX INFO: renamed from: O3.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4332o.b {
        /* JADX INFO: renamed from: b */
        public static MediaCodec m6574b(InterfaceC4332o.a aVar) throws IOException {
            C4335r c4335r = aVar.f14665a;
            StringBuilder sb2 = new StringBuilder("createCodec:");
            String str = c4335r.f14672a;
            sb2.append(str);
            Trace.beginSection(sb2.toString());
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            return mediaCodecCreateByCodecName;
        }

        @Override // p297O3.InterfaceC4332o.b
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: a */
        public final InterfaceC4332o mo6575a(InterfaceC4332o.a aVar) throws IOException {
            MediaCodec mediaCodecM6574b = null;
            try {
                mediaCodecM6574b = m6574b(aVar);
                Trace.beginSection("configureCodec");
                Surface surface = aVar.f14668d;
                mediaCodecM6574b.configure(aVar.f14666b, surface, aVar.f14669e, (surface == null && aVar.f14665a.f14679h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                Trace.endSection();
                Trace.beginSection("startCodec");
                mediaCodecM6574b.start();
                Trace.endSection();
                return new C4316A(mediaCodecM6574b, aVar.f14670f);
            } catch (IOException | RuntimeException e10) {
                if (mediaCodecM6574b != null) {
                    mediaCodecM6574b.release();
                }
                throw e10;
            }
        }
    }

    public C4316A(MediaCodec mediaCodec, C4331n c4331n) {
        this.f14611a = mediaCodec;
        this.f14612b = c4331n;
        if (Build.VERSION.SDK_INT < 35 || c4331n == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = c4331n.f14662c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            C1255m.m2211y(c4331n.f14660a.add(mediaCodec));
        }
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: a */
    public final void mo6559a(int i10, C1887c c1887c, long j10, int i11) {
        Objects.toString(c1887c);
        this.f14611a.queueSecureInputBuffer(i10, 0, c1887c.f6112i, j10, i11);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: b */
    public final void mo6560b(Bundle bundle) {
        this.f14611a.setParameters(bundle);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: c */
    public final void mo6561c(int i10, int i11, long j10, int i12) {
        this.f14611a.queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: f */
    public final MediaFormat mo6562f() {
        return this.f14611a.getOutputFormat();
    }

    @Override // p297O3.InterfaceC4332o
    public final void flush() {
        this.f14611a.flush();
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: g */
    public final void mo6563g() {
        this.f14611a.detachOutputSurface();
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: h */
    public final ByteBuffer mo6564h(int i10) {
        return this.f14611a.getInputBuffer(i10);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: i */
    public final void mo6565i(Surface surface) {
        Objects.toString(surface);
        this.f14611a.setOutputSurface(surface);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: j */
    public final void mo6566j(int i10) {
        this.f14611a.releaseOutputBuffer(i10, false);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: k */
    public final void mo6567k(int i10, long j10) {
        this.f14611a.releaseOutputBuffer(i10, j10);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: l */
    public final int mo6568l() {
        return this.f14611a.dequeueInputBuffer(0L);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: m */
    public final int mo6569m(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f14611a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: n */
    public final ByteBuffer mo6570n(int i10) {
        return this.f14611a.getOutputBuffer(i10);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: o */
    public final void mo6571o(ArrayList arrayList) {
        this.f14611a.subscribeToVendorParameters(arrayList);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: p */
    public final void mo6572p(ArrayList arrayList) {
        this.f14611a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: q */
    public final void mo6573q(final C7642i.e eVar, Handler handler) {
        this.f14611a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: O3.z
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f14777a.getClass();
                eVar.m10162a(j10);
            }
        }, handler);
    }

    @Override // p297O3.InterfaceC4332o
    public final void release() {
        C4331n c4331n = this.f14612b;
        MediaCodec mediaCodec = this.f14611a;
        try {
            if (Build.VERSION.SDK_INT < 33) {
                mediaCodec.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && c4331n != null) {
                c4331n.m6596a(mediaCodec);
            }
            mediaCodec.release();
        }
    }

    @Override // p297O3.InterfaceC4332o
    public final void setVideoScalingMode(int i10) {
        this.f14611a.setVideoScalingMode(i10);
    }
}
