package p163Hd;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import p205Jd.InterfaceC2864b;

/* JADX INFO: renamed from: Hd.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1954q implements InterfaceC2864b<Executor> {

    /* JADX INFO: renamed from: Hd.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C1954q f6342a = new C1954q();
    }

    @Override // p535Zh.InterfaceC8343a
    public final Object get() {
        return new ExecutorC1956s(Executors.newSingleThreadExecutor());
    }
}
