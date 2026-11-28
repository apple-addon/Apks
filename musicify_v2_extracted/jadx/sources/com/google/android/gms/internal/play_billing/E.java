package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f53944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f53945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f53946c;

    public E(Object obj, Object obj2, Object obj3) {
        this.f53944a = obj;
        this.f53945b = obj2;
        this.f53946c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f53944a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f53945b);
        return new IllegalArgumentException(F9.k.c(A6.m.b("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.f53946c)));
    }
}
