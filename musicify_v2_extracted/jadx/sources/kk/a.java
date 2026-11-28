package kk;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f62956b;

    public /* synthetic */ a(String str, boolean z10) {
        this.f62955a = str;
        this.f62956b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String name = this.f62955a;
        l.g(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(this.f62956b);
        return thread;
    }
}
