package p403te;

import Oa.k;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f76249b = Executors.defaultThreadFactory();

    public b(String str) {
        C5538m.i(str, "Name must not be null");
        this.f76248a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f76249b.newThread(new k(runnable, 1));
        threadNewThread.setName(this.f76248a);
        return threadNewThread;
    }
}
