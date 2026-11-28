package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42277c;

    public /* synthetic */ E(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f42275a = r2
            r0.f42276b = r1
            r0.f42277c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f42275a
            switch(r0) {
                case 0: goto L35;
                default: goto L5;
            }
        L5:
            r1 = r10
            X0.e r1 = (X0.e) r1
            java.lang.String r10 = "$this$record"
            kotlin.jvm.internal.l.g(r1, r10)
            java.lang.Object r10 = r9.f42277c
            mh.V r10 = (p268mh.V) r10
            mh.k r3 = r10.f65542a
            r3.getClass()
            mh.k r10 = r10.f65542a
            mh.q$a r10 = r10.f65582i0
            if (r10 == 0) goto L22
            V0.v r10 = p268mh.C5509f.a(r10)
        L20:
            r8 = r10
            goto L24
        L22:
            r10 = 0
            goto L20
        L24:
            java.lang.Object r9 = r9.f42276b
            r2 = r9
            mh.z r2 = (p268mh.z) r2
            long r6 = r1.c()
            r4 = 0
            p268mh.C5507d.c(r1, r2, r3, r4, r6, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L35:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            java.lang.Object r10 = r9.f42276b
            androidx.lifecycle.MutableLiveData r10 = (androidx.lifecycle.MutableLiveData) r10
            java.lang.Object r9 = r9.f42277c
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$4$observer$1 r9 = (com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$4$observer$1) r9
            r10.removeObserver(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
