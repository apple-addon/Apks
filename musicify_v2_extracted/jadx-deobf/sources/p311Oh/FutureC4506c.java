package p311Oh;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p017Ah.InterfaceC0136b;

/* JADX INFO: renamed from: Oh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FutureC4506c implements Future<Object> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0136b f15273a;

    public FutureC4506c(InterfaceC0136b interfaceC0136b) {
        this.f15273a = interfaceC0136b;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        this.f15273a.dispose();
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return null;
    }
}
