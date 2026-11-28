package V3;

import C3.C1005x;
import C3.Z;
import C3.d0;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f23417d = new b(0, C.TIME_UNSET);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f23418e = new b(2, C.TIME_UNSET);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f23419f = new b(3, C.TIME_UNSET);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W3.a f23420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<? extends d> f23421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f23422c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23424b;

        public b(int i10, long j10) {
            this.f23423a = i10;
            this.f23424b = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public final class c<T extends d> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f23426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f23427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a<T> f23428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public IOException f23429e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23430f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Thread f23431g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f23432h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f23433j;

        public c(Looper looper, T t9, a<T> aVar, int i10, long j10) {
            super(looper);
            this.f23426b = t9;
            this.f23428d = aVar;
            this.f23425a = i10;
            this.f23427c = j10;
        }

        public final void a(boolean z10) {
            this.f23433j = z10;
            this.f23429e = null;
            if (hasMessages(1)) {
                this.f23432h = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f23432h = true;
                        this.f23426b.cancelLoad();
                        Thread thread = this.f23431g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                j.this.f23421b = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                a<T> aVar = this.f23428d;
                aVar.getClass();
                aVar.c(this.f23426b, jElapsedRealtime, jElapsedRealtime - this.f23427c, true);
                this.f23428d = null;
            }
        }

        public final void b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f23427c;
            a<T> aVar = this.f23428d;
            aVar.getClass();
            aVar.e(this.f23426b, jElapsedRealtime, j10, this.f23430f);
            this.f23429e = null;
            j jVar = j.this;
            W3.a aVar2 = jVar.f23420a;
            c<? extends d> cVar = jVar.f23421b;
            cVar.getClass();
            aVar2.execute(cVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.f23433j) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            j.this.f23421b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f23427c;
            a<T> aVar = this.f23428d;
            aVar.getClass();
            if (this.f23432h) {
                aVar.c(this.f23426b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    aVar.f(this.f23426b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    C1005x.e("Unexpected exception handling load completed", e10);
                    j.this.f23422c = new g(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f23429e = iOException;
            int i12 = this.f23430f + 1;
            this.f23430f = i12;
            b bVarJ = aVar.j(this.f23426b, jElapsedRealtime, j10, iOException, i12);
            int i13 = bVarJ.f23423a;
            if (i13 == 3) {
                j.this.f23422c = this.f23429e;
                return;
            }
            if (i13 != 2) {
                if (i13 == 1) {
                    this.f23430f = 1;
                }
                long jMin = bVarJ.f23424b;
                if (jMin == C.TIME_UNSET) {
                    jMin = Math.min((this.f23430f - 1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 5000);
                }
                j jVar = j.this;
                F3.m.y(jVar.f23421b == null);
                jVar.f23421b = this;
                if (jMin > 0) {
                    sendEmptyMessageDelayed(1, jMin);
                } else {
                    b();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f23432h;
                    this.f23431g = Thread.currentThread();
                }
                if (!z10) {
                    Trace.beginSection("load:".concat(this.f23426b.getClass().getSimpleName()));
                    try {
                        this.f23426b.load();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.f23431g = null;
                    Thread.interrupted();
                }
                if (this.f23433j) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f23433j) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Exception e11) {
                if (this.f23433j) {
                    return;
                }
                C1005x.e("Unexpected exception loading stream", e11);
                obtainMessage(3, new g(e11)).sendToTarget();
            } catch (OutOfMemoryError e12) {
                if (this.f23433j) {
                    return;
                }
                C1005x.e("OutOfMemory error loading stream", e12);
                obtainMessage(3, new g(e12)).sendToTarget();
            } catch (Error e13) {
                if (!this.f23433j) {
                    C1005x.e("Unexpected error loading stream", e13);
                    obtainMessage(4, e13).sendToTarget();
                }
                throw e13;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void cancelLoad();

        void load() throws IOException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void onLoaderReleased();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f23435a;

        public f(e eVar) {
            this.f23435a = eVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [V3.j$e, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            this.f23435a.onLoaderReleased();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends IOException {
        public g(Throwable th2) {
            String str;
            StringBuilder sb2 = new StringBuilder("Unexpected ");
            sb2.append(th2.getClass().getSimpleName());
            if (th2.getMessage() != null) {
                str = ": " + th2.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(String str) {
        String strConcat = "ExoPlayer:Loader:".concat(str);
        int i10 = d0.f1720a;
        this(new W3.a(Executors.newSingleThreadExecutor(new Z(strConcat)), new Hd.b(4)));
    }

    public final void a() {
        c<? extends d> cVar = this.f23421b;
        cVar.getClass();
        cVar.a(false);
    }

    public final boolean b() {
        return this.f23421b != null;
    }

    public final void c(e eVar) {
        c<? extends d> cVar = this.f23421b;
        if (cVar != null) {
            cVar.a(true);
        }
        W3.a aVar = this.f23420a;
        if (eVar != null) {
            aVar.execute(new f(eVar));
        }
        aVar.f24736a.shutdown();
    }

    public final void d(d dVar, a aVar, int i10) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.f23422c = null;
        c<? extends d> cVar = new c<>(looperMyLooper, dVar, aVar, i10, SystemClock.elapsedRealtime());
        F3.m.y(this.f23421b == null);
        this.f23421b = cVar;
        cVar.b();
    }

    public j(W3.a aVar) {
        this.f23420a = aVar;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends d> {
        void c(T t9, long j10, long j11, boolean z10);

        void f(T t9, long j10, long j11);

        b j(T t9, long j10, long j11, IOException iOException, int i10);

        default void e(T t9, long j10, long j11, int i10) {
        }
    }
}
