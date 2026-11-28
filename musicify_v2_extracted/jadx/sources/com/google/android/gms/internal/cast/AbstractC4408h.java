package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4408h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f53143a;

    public AbstractC4408h(Unsafe unsafe) {
        this.f53143a = unsafe;
    }

    public abstract void a(Object obj, long j10, byte b10);

    public abstract boolean b(long j10, Object obj);

    public abstract void c(boolean z10, long j10, Object obj);

    public abstract float d(long j10, Object obj);

    public abstract void e(Object obj, long j10, float f10);

    public abstract double f(long j10, Object obj);

    public abstract void g(Object obj, long j10, double d10);
}
