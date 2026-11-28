package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3236m implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f37502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37503b;

    @Override // com.airbnb.epoxy.k0
    public final void b(String str) {
        if (this.f37502a != -1) {
            throw new IllegalStateException("Timer was already started");
        }
        this.f37502a = System.nanoTime();
        this.f37503b = str;
    }

    @Override // com.airbnb.epoxy.k0
    public final void stop() {
        if (this.f37502a == -1) {
            throw new IllegalStateException("Timer was not started");
        }
        String.format(J3.B.a(new StringBuilder(), this.f37503b, ": %.3fms"), Float.valueOf((System.nanoTime() - this.f37502a) / 1000000.0f));
        this.f37502a = -1L;
        this.f37503b = null;
    }
}
