package com.google.android.gms.internal.cast;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.I5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16561I5 {

    /* JADX INFO: renamed from: d */
    public static final C16561I5 f54364d = new C16561I5();

    /* JADX INFO: renamed from: a */
    public final Runnable f54365a;

    /* JADX INFO: renamed from: b */
    public final Executor f54366b;

    /* JADX INFO: renamed from: c */
    public C16561I5 f54367c;

    public C16561I5() {
        this.f54365a = null;
        this.f54366b = null;
    }

    public C16561I5(Runnable runnable, Executor executor) {
        this.f54365a = runnable;
        this.f54366b = executor;
    }
}
