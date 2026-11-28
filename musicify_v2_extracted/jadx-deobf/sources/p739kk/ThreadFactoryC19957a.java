package p739kk;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: kk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ThreadFactoryC19957a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f64573a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f64574b;

    public /* synthetic */ ThreadFactoryC19957a(String str, boolean z10) {
        this.f64573a = str;
        this.f64574b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String name = this.f64573a;
        C19981l.m26525g(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(this.f64574b);
        return thread;
    }
}
