package p441V3;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.concurrent.Executors;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.ThreadFactoryC0511Z;
import p112F3.C1255m;
import p163Hd.C1939b;
import p461W3.ExecutorC7398a;

/* JADX INFO: renamed from: V3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7036j {

    /* JADX INFO: renamed from: d */
    public static final b f23721d = new b(0, C16311C.TIME_UNSET);

    /* JADX INFO: renamed from: e */
    public static final b f23722e = new b(2, C16311C.TIME_UNSET);

    /* JADX INFO: renamed from: f */
    public static final b f23723f = new b(3, C16311C.TIME_UNSET);

    /* JADX INFO: renamed from: a */
    public final ExecutorC7398a f23724a;

    /* JADX INFO: renamed from: b */
    public c<? extends d> f23725b;

    /* JADX INFO: renamed from: c */
    public IOException f23726c;

    /* JADX INFO: renamed from: V3.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f23727a;

        /* JADX INFO: renamed from: b */
        public final long f23728b;

        public b(int i10, long j10) {
            this.f23727a = i10;
            this.f23728b = j10;
        }
    }

    /* JADX INFO: renamed from: V3.j$c */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public final class c<T extends d> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f23729a;

        /* JADX INFO: renamed from: b */
        public final T f23730b;

        /* JADX INFO: renamed from: c */
        public final long f23731c;

        /* JADX INFO: renamed from: d */
        public a<T> f23732d;

        /* JADX INFO: renamed from: e */
        public IOException f23733e;

        /* JADX INFO: renamed from: f */
        public int f23734f;

        /* JADX INFO: renamed from: g */
        public Thread f23735g;

        /* JADX INFO: renamed from: h */
        public boolean f23736h;

        /* JADX INFO: renamed from: j */
        public volatile boolean f23737j;

        public c(Looper looper, T t9, a<T> aVar, int i10, long j10) {
            super(looper);
            this.f23730b = t9;
            this.f23732d = aVar;
            this.f23729a = i10;
            this.f23731c = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m9540a(boolean z10) {
            this.f23737j = z10;
            this.f23733e = null;
            if (hasMessages(1)) {
                this.f23736h = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f23736h = true;
                        this.f23730b.cancelLoad();
                        Thread thread = this.f23735g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                C7036j.this.f23725b = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                a<T> aVar = this.f23732d;
                aVar.getClass();
                aVar.mo5366c(this.f23730b, jElapsedRealtime, jElapsedRealtime - this.f23731c, true);
                this.f23732d = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m9541b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f23731c;
            a<T> aVar = this.f23732d;
            aVar.getClass();
            aVar.mo5367e(this.f23730b, jElapsedRealtime, j10, this.f23734f);
            this.f23733e = null;
            C7036j c7036j = C7036j.this;
            ExecutorC7398a executorC7398a = c7036j.f23724a;
            c<? extends d> cVar = c7036j.f23725b;
            cVar.getClass();
            executorC7398a.execute(cVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.f23737j) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                m9541b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            C7036j.this.f23725b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f23731c;
            a<T> aVar = this.f23732d;
            aVar.getClass();
            if (this.f23736h) {
                aVar.mo5366c(this.f23730b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    aVar.mo5368f(this.f23730b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    C0550x.m1060e("Unexpected exception handling load completed", e10);
                    C7036j.this.f23726c = new g(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f23733e = iOException;
            int i12 = this.f23734f + 1;
            this.f23734f = i12;
            b bVarMo5369j = aVar.mo5369j(this.f23730b, jElapsedRealtime, j10, iOException, i12);
            int i13 = bVarMo5369j.f23727a;
            if (i13 == 3) {
                C7036j.this.f23726c = this.f23733e;
                return;
            }
            if (i13 != 2) {
                if (i13 == 1) {
                    this.f23734f = 1;
                }
                long jMin = bVarMo5369j.f23728b;
                if (jMin == C16311C.TIME_UNSET) {
                    jMin = Math.min((this.f23734f - 1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 5000);
                }
                C7036j c7036j = C7036j.this;
                C1255m.m2211y(c7036j.f23725b == null);
                c7036j.f23725b = this;
                if (jMin > 0) {
                    sendEmptyMessageDelayed(1, jMin);
                } else {
                    m9541b();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f23736h;
                    this.f23735g = Thread.currentThread();
                }
                if (!z10) {
                    Trace.beginSection("load:".concat(this.f23730b.getClass().getSimpleName()));
                    try {
                        this.f23730b.load();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.f23735g = null;
                    Thread.interrupted();
                }
                if (this.f23737j) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f23737j) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Exception e11) {
                if (this.f23737j) {
                    return;
                }
                C0550x.m1060e("Unexpected exception loading stream", e11);
                obtainMessage(3, new g(e11)).sendToTarget();
            } catch (OutOfMemoryError e12) {
                if (this.f23737j) {
                    return;
                }
                C0550x.m1060e("OutOfMemory error loading stream", e12);
                obtainMessage(3, new g(e12)).sendToTarget();
            } catch (Error e13) {
                if (!this.f23737j) {
                    C0550x.m1060e("Unexpected error loading stream", e13);
                    obtainMessage(4, e13).sendToTarget();
                }
                throw e13;
            }
        }
    }

    /* JADX INFO: renamed from: V3.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void cancelLoad();

        void load() throws IOException;
    }

    /* JADX INFO: renamed from: V3.j$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void onLoaderReleased();
    }

    /* JADX INFO: renamed from: V3.j$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Object f23739a;

        public f(e eVar) {
            this.f23739a = eVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [V3.j$e, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            this.f23739a.onLoaderReleased();
        }
    }

    /* JADX INFO: renamed from: V3.j$g */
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
    public C7036j(String str) {
        String strConcat = "ExoPlayer:Loader:".concat(str);
        int i10 = C0519d0.f1713a;
        this(new ExecutorC7398a(Executors.newSingleThreadExecutor(new ThreadFactoryC0511Z(strConcat)), new C1939b(4)));
    }

    /* JADX INFO: renamed from: a */
    public final void m9536a() {
        c<? extends d> cVar = this.f23725b;
        cVar.getClass();
        cVar.m9540a(false);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9537b() {
        return this.f23725b != null;
    }

    /* JADX INFO: renamed from: c */
    public final void m9538c(e eVar) {
        c<? extends d> cVar = this.f23725b;
        if (cVar != null) {
            cVar.m9540a(true);
        }
        ExecutorC7398a executorC7398a = this.f23724a;
        if (eVar != null) {
            executorC7398a.execute(new f(eVar));
        }
        executorC7398a.f25061a.shutdown();
    }

    /* JADX INFO: renamed from: d */
    public final void m9539d(d dVar, a aVar, int i10) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.f23726c = null;
        c<? extends d> cVar = new c<>(looperMyLooper, dVar, aVar, i10, SystemClock.elapsedRealtime());
        C1255m.m2211y(this.f23725b == null);
        this.f23725b = cVar;
        cVar.m9541b();
    }

    public C7036j(ExecutorC7398a executorC7398a) {
        this.f23724a = executorC7398a;
    }

    /* JADX INFO: renamed from: V3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends d> {
        /* JADX INFO: renamed from: c */
        void mo5366c(T t9, long j10, long j11, boolean z10);

        /* JADX INFO: renamed from: f */
        void mo5368f(T t9, long j10, long j11);

        /* JADX INFO: renamed from: j */
        b mo5369j(T t9, long j10, long j11, IOException iOException, int i10);

        /* JADX INFO: renamed from: e */
        default void mo5367e(T t9, long j10, long j11, int i10) {
        }
    }
}
