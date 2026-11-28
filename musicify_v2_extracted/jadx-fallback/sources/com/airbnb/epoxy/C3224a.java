package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3224a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<com.airbnb.epoxy.j0> f37460a;

    public C3224a() {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 5
            r0.<init>(r1)
            r2.f37460a = r0
            return
    }

    public static androidx.lifecycle.AbstractC2922u a(android.content.Context r1) {
            boolean r0 = r1 instanceof androidx.lifecycle.C
            if (r0 == 0) goto Lb
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            androidx.lifecycle.u r1 = r1.getLifecycle()
            return r1
        Lb:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L1f
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            java.lang.String r0 = "baseContext"
            kotlin.jvm.internal.l.f(r1, r0)
            androidx.lifecycle.u r1 = a(r1)
            return r1
        L1f:
            r1 = 0
            return r1
    }
}
