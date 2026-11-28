package O3;

import C3.C0996n;
import C3.d0;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayDeque<b> f14444g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f14445h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f14446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f14447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f14448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<RuntimeException> f14449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0996n f14450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14451f;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            f fVar = f.this;
            fVar.getClass();
            int i10 = message.what;
            b bVar = null;
            if (i10 == 1) {
                b bVar2 = (b) message.obj;
                int i11 = bVar2.f14453a;
                int i12 = bVar2.f14454b;
                long j10 = bVar2.f14456d;
                int i13 = bVar2.f14457e;
                try {
                    fVar.f14446a.getName();
                    fVar.f14446a.queueInputBuffer(i11, 0, i12, j10, i13);
                } catch (RuntimeException e10) {
                    AtomicReference<RuntimeException> atomicReference = fVar.f14449d;
                    while (!atomicReference.compareAndSet(null, e10) && atomicReference.get() == null) {
                    }
                }
                bVar = bVar2;
            } else if (i10 == 2) {
                b bVar3 = (b) message.obj;
                int i14 = bVar3.f14453a;
                MediaCodec.CryptoInfo cryptoInfo = bVar3.f14455c;
                long j11 = bVar3.f14456d;
                int i15 = bVar3.f14457e;
                try {
                    if (Build.VERSION.SDK_INT >= 31) {
                        fVar.f14446a.queueSecureInputBuffer(i14, 0, cryptoInfo, j11, i15);
                    } else {
                        synchronized (f.f14445h) {
                            fVar.f14446a.queueSecureInputBuffer(i14, 0, cryptoInfo, j11, i15);
                        }
                    }
                } catch (RuntimeException e11) {
                    e11.getMessage();
                    AtomicReference<RuntimeException> atomicReference2 = fVar.f14449d;
                    while (!atomicReference2.compareAndSet(null, e11) && atomicReference2.get() == null) {
                    }
                }
                bVar = bVar3;
            } else if (i10 == 3) {
                fVar.f14450e.d();
            } else if (i10 != 4) {
                AtomicReference<RuntimeException> atomicReference3 = fVar.f14449d;
                IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                }
            } else {
                try {
                    fVar.f14446a.setParameters((Bundle) message.obj);
                } catch (RuntimeException e12) {
                    AtomicReference<RuntimeException> atomicReference4 = fVar.f14449d;
                    while (!atomicReference4.compareAndSet(null, e12) && atomicReference4.get() == null) {
                    }
                }
            }
            if (bVar != null) {
                ArrayDeque<b> arrayDeque = f.f14444g;
                synchronized (arrayDeque) {
                    arrayDeque.add(bVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f14455c = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f14456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14457e;
    }

    public f(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C0996n c0996n = new C0996n();
        this.f14446a = mediaCodec;
        this.f14447b = handlerThread;
        this.f14450e = c0996n;
        this.f14449d = new AtomicReference<>();
    }

    public static b e() {
        ArrayDeque<b> arrayDeque = f14444g;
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

    @Override // O3.p
    public final void a(int i10, H3.c cVar, long j10, int i11) {
        d();
        b bVarE = e();
        bVarE.f14453a = i10;
        bVarE.f14454b = 0;
        bVarE.f14456d = j10;
        bVarE.f14457e = i11;
        int i12 = cVar.f6059f;
        MediaCodec.CryptoInfo cryptoInfo = bVarE.f14455c;
        cryptoInfo.numSubSamples = i12;
        int[] iArr = cVar.f6057d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = cVar.f6058e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = cVar.f6055b;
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
        byte[] bArr2 = cVar.f6054a;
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
        cryptoInfo.mode = cVar.f6056c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f6060g, cVar.f6061h));
        a aVar = this.f14448c;
        int i13 = d0.f1720a;
        aVar.obtainMessage(2, bVarE).sendToTarget();
    }

    @Override // O3.p
    public final void b(Bundle bundle) {
        d();
        a aVar = this.f14448c;
        int i10 = d0.f1720a;
        aVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // O3.p
    public final void c(int i10, int i11, long j10, int i12) {
        d();
        b bVarE = e();
        bVarE.f14453a = i10;
        bVarE.f14454b = i11;
        bVarE.f14456d = j10;
        bVarE.f14457e = i12;
        a aVar = this.f14448c;
        int i13 = d0.f1720a;
        aVar.obtainMessage(1, bVarE).sendToTarget();
    }

    @Override // O3.p
    public final void d() {
        RuntimeException andSet = this.f14449d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // O3.p
    public final void flush() {
        if (this.f14451f) {
            try {
                a aVar = this.f14448c;
                aVar.getClass();
                aVar.removeCallbacksAndMessages(null);
                C0996n c0996n = this.f14450e;
                synchronized (c0996n) {
                    c0996n.f1790b = false;
                }
                a aVar2 = this.f14448c;
                aVar2.getClass();
                aVar2.obtainMessage(3).sendToTarget();
                c0996n.a();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // O3.p
    public final void shutdown() {
        if (this.f14451f) {
            flush();
            this.f14447b.quit();
        }
        this.f14451f = false;
    }

    @Override // O3.p
    public final void start() {
        if (this.f14451f) {
            return;
        }
        HandlerThread handlerThread = this.f14447b;
        handlerThread.start();
        this.f14448c = new a(handlerThread.getLooper());
        this.f14451f = true;
    }
}
