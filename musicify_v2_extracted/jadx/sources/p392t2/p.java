package p392t2;

import android.os.Handler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f75865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f75866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f75867c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f75868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f75869b;

        public a(j jVar, Object obj) {
            this.f75868a = jVar;
            this.f75869b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f75868a.accept(this.f75869b);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.f75865a.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.f75867c.post(new a(this.f75866b, objCall));
    }
}
