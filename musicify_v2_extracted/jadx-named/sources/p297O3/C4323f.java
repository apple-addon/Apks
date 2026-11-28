package p297O3;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p047C3.C0519d0;
import p047C3.C0538n;
import p154H3.C1887c;

/* JADX INFO: renamed from: O3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4323f implements InterfaceC4333p {

    /* JADX INFO: renamed from: g */
    public static final ArrayDeque<b> f14627g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h */
    public static final Object f14628h = new Object();

    /* JADX INFO: renamed from: a */
    public final MediaCodec f14629a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f14630b;

    /* JADX INFO: renamed from: c */
    public a f14631c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<RuntimeException> f14632d;

    /* JADX INFO: renamed from: e */
    public final C0538n f14633e;

    /* JADX INFO: renamed from: f */
    public boolean f14634f;

    /* JADX INFO: renamed from: O3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C4323f c4323f = C4323f.this;
            c4323f.getClass();
            int i10 = message.what;
            b bVar = null;
            if (i10 == 1) {
                b bVar2 = (b) message.obj;
                int i11 = bVar2.f14636a;
                int i12 = bVar2.f14637b;
                long j10 = bVar2.f14639d;
                int i13 = bVar2.f14640e;
                try {
                    c4323f.f14629a.getName();
                    c4323f.f14629a.queueInputBuffer(i11, 0, i12, j10, i13);
                } catch (RuntimeException e10) {
                    AtomicReference<RuntimeException> atomicReference = c4323f.f14632d;
                    while (!atomicReference.compareAndSet(null, e10) && atomicReference.get() == null) {
                    }
                }
                bVar = bVar2;
            } else if (i10 == 2) {
                b bVar3 = (b) message.obj;
                int i14 = bVar3.f14636a;
                MediaCodec.CryptoInfo cryptoInfo = bVar3.f14638c;
                long j11 = bVar3.f14639d;
                int i15 = bVar3.f14640e;
                try {
                    if (Build.VERSION.SDK_INT >= 31) {
                        c4323f.f14629a.queueSecureInputBuffer(i14, 0, cryptoInfo, j11, i15);
                    } else {
                        synchronized (C4323f.f14628h) {
                            c4323f.f14629a.queueSecureInputBuffer(i14, 0, cryptoInfo, j11, i15);
                        }
                    }
                } catch (RuntimeException e11) {
                    e11.getMessage();
                    AtomicReference<RuntimeException> atomicReference2 = c4323f.f14632d;
                    while (!atomicReference2.compareAndSet(null, e11) && atomicReference2.get() == null) {
                    }
                }
                bVar = bVar3;
            } else if (i10 == 3) {
                c4323f.f14633e.m1038d();
            } else if (i10 != 4) {
                AtomicReference<RuntimeException> atomicReference3 = c4323f.f14632d;
                IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                }
            } else {
                try {
                    c4323f.f14629a.setParameters((Bundle) message.obj);
                } catch (RuntimeException e12) {
                    AtomicReference<RuntimeException> atomicReference4 = c4323f.f14632d;
                    while (!atomicReference4.compareAndSet(null, e12) && atomicReference4.get() == null) {
                    }
                }
            }
            if (bVar != null) {
                ArrayDeque<b> arrayDeque = C4323f.f14627g;
                synchronized (arrayDeque) {
                    arrayDeque.add(bVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O3.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f14636a;

        /* JADX INFO: renamed from: b */
        public int f14637b;

        /* JADX INFO: renamed from: c */
        public final MediaCodec.CryptoInfo f14638c = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: d */
        public long f14639d;

        /* JADX INFO: renamed from: e */
        public int f14640e;
    }

    public C4323f(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C0538n c0538n = new C0538n();
        this.f14629a = mediaCodec;
        this.f14630b = handlerThread;
        this.f14633e = c0538n;
        this.f14632d = new AtomicReference<>();
    }

    /* JADX INFO: renamed from: e */
    public static b m6586e() {
        ArrayDeque<b> arrayDeque = f14627g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: a */
    public final void mo6576a(int i10, C1887c c1887c, long j10, int i11) {
        mo6579d();
        b bVarM6586e = m6586e();
        bVarM6586e.f14636a = i10;
        bVarM6586e.f14637b = 0;
        bVarM6586e.f14639d = j10;
        bVarM6586e.f14640e = i11;
        int i12 = c1887c.f6109f;
        MediaCodec.CryptoInfo cryptoInfo = bVarM6586e.f14638c;
        cryptoInfo.numSubSamples = i12;
        int[] iArr = c1887c.f6107d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = c1887c.f6108e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = c1887c.f6105b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = c1887c.f6104a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = c1887c.f6106c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c1887c.f6110g, c1887c.f6111h));
        a aVar = this.f14631c;
        int i13 = C0519d0.f1713a;
        aVar.obtainMessage(2, bVarM6586e).sendToTarget();
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: b */
    public final void mo6577b(Bundle bundle) {
        mo6579d();
        a aVar = this.f14631c;
        int i10 = C0519d0.f1713a;
        aVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: c */
    public final void mo6578c(int i10, int i11, long j10, int i12) {
        mo6579d();
        b bVarM6586e = m6586e();
        bVarM6586e.f14636a = i10;
        bVarM6586e.f14637b = i11;
        bVarM6586e.f14639d = j10;
        bVarM6586e.f14640e = i12;
        a aVar = this.f14631c;
        int i13 = C0519d0.f1713a;
        aVar.obtainMessage(1, bVarM6586e).sendToTarget();
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: d */
    public final void mo6579d() {
        RuntimeException andSet = this.f14632d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // p297O3.InterfaceC4333p
    public final void flush() {
        if (this.f14634f) {
            try {
                a aVar = this.f14631c;
                aVar.getClass();
                aVar.removeCallbacksAndMessages(null);
                C0538n c0538n = this.f14633e;
                synchronized (c0538n) {
                    c0538n.f1784b = false;
                }
                a aVar2 = this.f14631c;
                aVar2.getClass();
                aVar2.obtainMessage(3).sendToTarget();
                c0538n.m1035a();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // p297O3.InterfaceC4333p
    public final void shutdown() {
        if (this.f14634f) {
            flush();
            this.f14630b.quit();
        }
        this.f14634f = false;
    }

    @Override // p297O3.InterfaceC4333p
    public final void start() {
        if (this.f14634f) {
            return;
        }
        HandlerThread handlerThread = this.f14630b;
        handlerThread.start();
        this.f14631c = new a(handlerThread.getLooper());
        this.f14634f = true;
    }
}
