package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4391e6 extends J5 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f53121j;

    public RunnableC4391e6(Runnable runnable) {
        runnable.getClass();
        this.f53121j = runnable;
    }

    @Override // com.google.android.gms.internal.cast.K5
    public final String q() {
        String string = this.f53121j.toString();
        return F9.k.c(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f53121j.run();
        } catch (Throwable th2) {
            if (T5.f52995h.g(this, null, new H5(th2))) {
                K5.s(this);
            }
            throw th2;
        }
    }
}
