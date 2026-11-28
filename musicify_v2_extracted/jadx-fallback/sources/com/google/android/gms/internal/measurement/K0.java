package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K0 implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.concurrent.ThreadFactory f53468a;

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ThreadFactory r0 = r0.f53468a
            java.lang.Thread r0 = r0.newThread(r1)
            java.lang.String r1 = "ScionFrontendApi"
            r0.setName(r1)
            return r0
    }
}
