package Hd;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Jd.b<Executor> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f6288a = new q();
    }

    @Override // Zh.a
    public final Object get() {
        return new s(Executors.newSingleThreadExecutor());
    }
}
