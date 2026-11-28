package p622ed;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ed.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18272e {

    /* JADX INFO: renamed from: a */
    public static final a f58745a = new a();

    /* JADX INFO: renamed from: b */
    public static final b f58746b = new b();

    /* JADX INFO: renamed from: ed.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C18279l.m24293f().post(runnable);
        }
    }

    /* JADX INFO: renamed from: ed.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }
}
