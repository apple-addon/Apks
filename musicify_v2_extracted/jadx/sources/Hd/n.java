package Hd;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zh.a<Executor> f6280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Jd.c f6281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zh.a f6282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p381sa.d f6283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Zh.a<Od.m> f6284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Zh.a<y> f6285f;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f6284e.get().close();
    }
}
