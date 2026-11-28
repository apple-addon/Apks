package p875t2;

import android.os.Handler;

/* JADX INFO: renamed from: t2.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23263p<T> implements Runnable {

    /* JADX INFO: renamed from: a */
    public CallableC23256i f77602a;

    /* JADX INFO: renamed from: b */
    public C23257j f77603b;

    /* JADX INFO: renamed from: c */
    public Handler f77604c;

    /* JADX INFO: renamed from: t2.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C23257j f77605a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f77606b;

        public a(C23257j c23257j, Object obj) {
            this.f77605a = c23257j;
            this.f77606b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f77605a.accept(this.f77606b);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.f77602a.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.f77604c.post(new a(this.f77603b, objCall));
    }
}
