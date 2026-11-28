package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p791o6.ExecutorC21053a;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9436e<T> {

    /* JADX INFO: renamed from: h */
    public static final b f33901h = new b();

    /* JADX INFO: renamed from: a */
    public final C9433b f33902a;

    /* JADX INFO: renamed from: b */
    public final C9434c<T> f33903b;

    /* JADX INFO: renamed from: c */
    public final Executor f33904c;

    /* JADX INFO: renamed from: e */
    public List<T> f33906e;

    /* JADX INFO: renamed from: g */
    public int f33908g;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList f33905d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    public List<T> f33907f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo13705a();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f33909a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f33909a.post(runnable);
        }
    }

    public C9436e(C9433b c9433b, C9434c c9434c) {
        this.f33902a = c9433b;
        this.f33903b = c9434c;
        ExecutorC21053a executorC21053a = c9434c.f33889a;
        if (executorC21053a != null) {
            this.f33904c = executorC21053a;
        } else {
            this.f33904c = f33901h;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13704a(List list) {
        Iterator it = this.f33905d.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo13705a();
        }
    }
}
