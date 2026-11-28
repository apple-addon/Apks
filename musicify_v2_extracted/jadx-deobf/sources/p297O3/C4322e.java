package p297O3;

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
import p047C3.C0519d0;
import p047C3.C0528i;
import p112F3.C1255m;
import p154H3.C1887c;
import p196J4.RunnableC2542A2;
import p196J4.RunnableC2547B2;
import p481X3.C7642i;

/* JADX INFO: renamed from: O3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4322e implements InterfaceC4332o {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f14618a;

    /* JADX INFO: renamed from: b */
    public final C4324g f14619b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4333p f14620c;

    /* JADX INFO: renamed from: d */
    public final C4331n f14621d;

    /* JADX INFO: renamed from: e */
    public boolean f14622e;

    /* JADX INFO: renamed from: f */
    public int f14623f = 0;

    /* JADX INFO: renamed from: O3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4332o.b {

        /* JADX INFO: renamed from: a */
        public final C4320c f14624a;

        /* JADX INFO: renamed from: b */
        public final C4321d f14625b;

        /* JADX INFO: renamed from: c */
        public boolean f14626c = true;

        public a(C4320c c4320c, C4321d c4321d) {
            this.f14624a = c4320c;
            this.f14625b = c4321d;
        }

        @Override // p297O3.InterfaceC4332o.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C4322e mo6575a(InterfaceC4332o.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            InterfaceC4333p c4323f;
            int i10;
            String str = aVar.f14665a.f14672a;
            C4322e c4322e = null;
            try {
                Trace.beginSection("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (!this.f14626c || Build.VERSION.SDK_INT < 36) {
                        c4323f = new C4323f(mediaCodecCreateByCodecName, (HandlerThread) this.f14625b.get());
                        i10 = 0;
                    } else {
                        c4323f = new C4317B(mediaCodecCreateByCodecName);
                        i10 = 4;
                    }
                    C4322e c4322e2 = new C4322e(mediaCodecCreateByCodecName, (HandlerThread) this.f14624a.get(), c4323f, aVar.f14670f);
                    try {
                        Trace.endSection();
                        Surface surface = aVar.f14668d;
                        if (surface == null && aVar.f14665a.f14679h && Build.VERSION.SDK_INT >= 35) {
                            i10 |= 8;
                        }
                        C4322e.m6581r(c4322e2, aVar.f14666b, surface, aVar.f14669e, i10);
                        return c4322e2;
                    } catch (Exception e10) {
                        e = e10;
                        c4322e = c4322e2;
                        if (c4322e != null) {
                            c4322e.release();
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

    public C4322e(MediaCodec mediaCodec, HandlerThread handlerThread, InterfaceC4333p interfaceC4333p, C4331n c4331n) {
        this.f14618a = mediaCodec;
        this.f14619b = new C4324g(handlerThread);
        this.f14620c = interfaceC4333p;
        this.f14621d = c4331n;
    }

    /* JADX INFO: renamed from: r */
    public static void m6581r(C4322e c4322e, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        C4331n c4331n;
        LoudnessCodecController loudnessCodecController;
        Objects.toString(mediaFormat);
        Objects.toString(surface);
        Objects.toString(mediaCrypto);
        C4324g c4324g = c4322e.f14619b;
        C1255m.m2211y(c4324g.f14643c == null);
        HandlerThread handlerThread = c4324g.f14642b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = c4322e.f14618a;
        mediaCodec.setCallback(c4324g, handler);
        c4324g.f14643c = handler;
        mediaCodec.getName();
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i10);
        Trace.endSection();
        c4322e.f14620c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (c4331n = c4322e.f14621d) != null && ((loudnessCodecController = c4331n.f14662c) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            C1255m.m2211y(c4331n.f14660a.add(mediaCodec));
        }
        c4322e.f14623f = 1;
    }

    /* JADX INFO: renamed from: s */
    public static String m6582s(int i10, String str) {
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

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: a */
    public final void mo6559a(int i10, C1887c c1887c, long j10, int i11) {
        this.f14620c.mo6576a(i10, c1887c, j10, i11);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: b */
    public final void mo6560b(Bundle bundle) {
        this.f14620c.mo6577b(bundle);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: c */
    public final void mo6561c(int i10, int i11, long j10, int i12) {
        this.f14620c.mo6578c(i10, i11, j10, i12);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: d */
    public final void mo6583d(RunnableC4337t runnableC4337t) {
        RunnableC2542A2 runnableC2542A2 = new RunnableC2542A2(this, runnableC4337t);
        C4324g c4324g = this.f14619b;
        synchronized (c4324g.f14641a) {
            c4324g.m6588b();
            runnableC2542A2.run();
        }
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: e */
    public final boolean mo6584e(AbstractC4338u.b bVar) {
        C4324g c4324g = this.f14619b;
        synchronized (c4324g.f14641a) {
            c4324g.f14655o = bVar;
        }
        return true;
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: f */
    public final MediaFormat mo6562f() {
        MediaFormat mediaFormat;
        C4324g c4324g = this.f14619b;
        synchronized (c4324g.f14641a) {
            try {
                mediaFormat = c4324g.f14648h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    @Override // p297O3.InterfaceC4332o
    public final void flush() {
        this.f14620c.flush();
        try {
            this.f14618a.flush();
            C4324g c4324g = this.f14619b;
            synchronized (c4324g.f14641a) {
                c4324g.f14652l++;
                Handler handler = c4324g.f14643c;
                int i10 = C0519d0.f1713a;
                handler.post(new RunnableC2547B2(c4324g, 1));
            }
            this.f14618a.start();
        } catch (MediaCodec.CodecException e10) {
            this.f14618a.getName();
            String str = Build.MODEL;
            throw e10;
        }
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: g */
    public final void mo6563g() {
        this.f14618a.detachOutputSurface();
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: h */
    public final ByteBuffer mo6564h(int i10) {
        return this.f14618a.getInputBuffer(i10);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: i */
    public final void mo6565i(Surface surface) {
        Objects.toString(surface);
        this.f14618a.setOutputSurface(surface);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: j */
    public final void mo6566j(int i10) {
        this.f14618a.releaseOutputBuffer(i10, false);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: k */
    public final void mo6567k(int i10, long j10) {
        this.f14618a.releaseOutputBuffer(i10, j10);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: l */
    public final int mo6568l() {
        this.f14620c.mo6579d();
        C4324g c4324g = this.f14619b;
        synchronized (c4324g.f14641a) {
            try {
                c4324g.m6588b();
                int i10 = -1;
                if (c4324g.f14652l > 0 || c4324g.f14653m) {
                    return -1;
                }
                C0528i c0528i = c4324g.f14644d;
                int i11 = c0528i.f1752b;
                int i12 = c0528i.f1753c;
                if (!(i11 == i12)) {
                    if (i11 == i12) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i10 = c0528i.f1751a[i11];
                    c0528i.f1752b = (i11 + 1) & c0528i.f1754d;
                }
                return i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: m */
    public final int mo6569m(MediaCodec.BufferInfo bufferInfo) {
        this.f14620c.mo6579d();
        C4324g c4324g = this.f14619b;
        synchronized (c4324g.f14641a) {
            try {
                c4324g.m6588b();
                if (c4324g.f14652l > 0 || c4324g.f14653m) {
                    return -1;
                }
                C0528i c0528i = c4324g.f14645e;
                int i10 = c0528i.f1752b;
                int i11 = c0528i.f1753c;
                if (i10 == i11) {
                    return -1;
                }
                if (i10 == i11) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i12 = c0528i.f1751a[i10];
                c0528i.f1752b = c0528i.f1754d & (i10 + 1);
                if (i12 >= 0) {
                    c4324g.f14648h.getClass();
                    MediaCodec.BufferInfo bufferInfoRemove = c4324g.f14646f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (i12 == -2) {
                    c4324g.f14648h = c4324g.f14647g.remove();
                }
                return i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: n */
    public final ByteBuffer mo6570n(int i10) {
        return this.f14618a.getOutputBuffer(i10);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: o */
    public final void mo6571o(ArrayList arrayList) {
        this.f14618a.subscribeToVendorParameters(arrayList);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: p */
    public final void mo6572p(ArrayList arrayList) {
        this.f14618a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // p297O3.InterfaceC4332o
    /* JADX INFO: renamed from: q */
    public final void mo6573q(final C7642i.e eVar, Handler handler) {
        this.f14618a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: O3.b
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f14614a.getClass();
                eVar.m10162a(j10);
            }
        }, handler);
    }

    @Override // p297O3.InterfaceC4332o
    public final void release() {
        C4331n c4331n;
        C4331n c4331n2;
        try {
            if (this.f14623f == 1) {
                this.f14620c.shutdown();
                C4324g c4324g = this.f14619b;
                synchronized (c4324g.f14641a) {
                    c4324g.f14653m = true;
                    c4324g.f14642b.quit();
                    c4324g.m6587a();
                }
            }
            this.f14623f = 2;
            if (this.f14622e) {
                return;
            }
            try {
                if (Build.VERSION.SDK_INT < 33) {
                    this.f14618a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (c4331n2 = this.f14621d) != null) {
                    c4331n2.m6596a(this.f14618a);
                }
                this.f14618a.release();
                this.f14622e = true;
            }
        } catch (Throwable th2) {
            if (!this.f14622e) {
                try {
                    if (Build.VERSION.SDK_INT < 33) {
                        this.f14618a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (c4331n = this.f14621d) != null) {
                        c4331n.m6596a(this.f14618a);
                    }
                    this.f14618a.release();
                    this.f14622e = true;
                }
            }
            throw th2;
        }
    }

    @Override // p297O3.InterfaceC4332o
    public final void setVideoScalingMode(int i10) {
        this.f14618a.setVideoScalingMode(i10);
    }
}
