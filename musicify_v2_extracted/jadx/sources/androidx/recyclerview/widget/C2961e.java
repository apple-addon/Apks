package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2961e<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f33395h = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2958b f33396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2959c<T> f33397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f33398c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<T> f33400e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33402g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f33399d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<T> f33401f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void a();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f33403a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f33403a.post(runnable);
        }
    }

    public C2961e(C2958b c2958b, C2959c c2959c) {
        this.f33396a = c2958b;
        this.f33397b = c2959c;
        p296o6.a aVar = c2959c.f33383a;
        if (aVar != null) {
            this.f33398c = aVar;
        } else {
            this.f33398c = f33395h;
        }
    }

    public final void a(List list) {
        Iterator it = this.f33399d.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a();
        }
    }
}
