package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p791o6.ExecutorC21053a;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9434c<T> {

    /* JADX INFO: renamed from: a */
    public final ExecutorC21053a f33889a;

    /* JADX INFO: renamed from: b */
    public final Executor f33890b;

    /* JADX INFO: renamed from: c */
    public final C9444m.e<T> f33891c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public static final Object f33892a = new Object();

        /* JADX INFO: renamed from: b */
        public static ExecutorService f33893b;
    }

    public C9434c(ExecutorC21053a executorC21053a, Executor executor, C9444m.e eVar) {
        this.f33889a = executorC21053a;
        this.f33890b = executor;
        this.f33891c = eVar;
    }
}
