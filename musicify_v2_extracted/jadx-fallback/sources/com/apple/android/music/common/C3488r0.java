package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3488r0 extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41709a;

    public C3488r0(p020ai.k r1) {
            r0 = this;
            r0.f41709a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final p374s3.a invoke() {
            r1 = this;
            java.lang.Object r1 = r1.f41709a
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r0 == 0) goto Lf
            androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
            goto L10
        Lf:
            r1 = 0
        L10:
            if (r1 == 0) goto L17
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            return r1
        L17:
            s3.a$a r1 = p374s3.a.C0822a.f75177b
            return r1
    }
}
