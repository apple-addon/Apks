package Hh;

import java.util.concurrent.CountDownLatch;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends CountDownLatch implements o<T>, p522zh.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f6315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f6316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ah.b f6317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f6318d;

    @Override // p522zh.o
    public final void a(Ah.b bVar) {
        this.f6317c = bVar;
        if (this.f6318d) {
            bVar.dispose();
        }
    }

    @Override // p522zh.h
    public final void b() {
        countDown();
    }

    @Override // p522zh.o
    public final void onError(Throwable th2) {
        this.f6316b = th2;
        countDown();
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(T t9) {
        this.f6315a = t9;
        countDown();
    }
}
