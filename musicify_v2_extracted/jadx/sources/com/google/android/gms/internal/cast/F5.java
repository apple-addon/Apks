package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F5 f52902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F5 f52903d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RuntimeException f52905b;

    static {
        if (T5.f52994g) {
            f52903d = null;
            f52902c = null;
        } else {
            f52903d = new F5(false, null);
            f52902c = new F5(true, null);
        }
    }

    public F5(boolean z10, RuntimeException runtimeException) {
        this.f52904a = z10;
        this.f52905b = runtimeException;
    }
}
