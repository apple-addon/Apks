package androidx.lifecycle;

import androidx.lifecycle.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0<VM extends androidx.lifecycle.b0> implements p020ai.k<VM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.d<VM> f31544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<androidx.lifecycle.f0> f31545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<androidx.lifecycle.e0.c> f31546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<p374s3.a> f31547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public VM f31548e;

    public d0(p445vi.d<VM> r2, p308oi.a<? extends androidx.lifecycle.f0> r3, p308oi.a<? extends androidx.lifecycle.e0.c> r4, p308oi.a<? extends p374s3.a> r5) {
            r1 = this;
            java.lang.String r0 = "viewModelClass"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f31544a = r2
            r1.f31545b = r3
            r1.f31546c = r4
            r1.f31547d = r5
            return
    }

    @Override // p020ai.k
    public final java.lang.Object getValue() {
            r4 = this;
            VM extends androidx.lifecycle.b0 r0 = r4.f31548e
            if (r0 != 0) goto L38
            oi.a<androidx.lifecycle.f0> r0 = r4.f31545b
            java.lang.Object r0 = r0.invoke()
            androidx.lifecycle.f0 r0 = (androidx.lifecycle.f0) r0
            oi.a<androidx.lifecycle.e0$c> r1 = r4.f31546c
            java.lang.Object r1 = r1.invoke()
            androidx.lifecycle.e0$c r1 = (androidx.lifecycle.e0.c) r1
            oi.a<s3.a> r2 = r4.f31547d
            java.lang.Object r2 = r2.invoke()
            s3.a r2 = (p374s3.a) r2
            java.lang.String r3 = "store"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "factory"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "extras"
            kotlin.jvm.internal.l.g(r2, r3)
            androidx.lifecycle.e0 r3 = new androidx.lifecycle.e0
            r3.<init>(r0, r1, r2)
            vi.d<VM extends androidx.lifecycle.b0> r0 = r4.f31544a
            androidx.lifecycle.b0 r0 = r3.b(r0)
            r4.f31548e = r0
        L38:
            return r0
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
            r0 = this;
            VM extends androidx.lifecycle.b0 r0 = r0.f31548e
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
