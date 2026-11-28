package com.google.android.gms.internal.cast;

import Ve.InterfaceC2603f;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b7 implements InterfaceC2603f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4363b2 f53088b = new C4363b2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f53089a;

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        C4377d0 c4377d0 = (C4377d0) this.f53089a;
        c4377d0.getClass();
        C4377d0.f53100j.c("Fail to store SessionState", new Object[0]);
        c4377d0.c(100);
    }

    public b7() {
        int i10 = C4455m6.f53209a;
        a7 a7Var = new a7(F6.f52906a, f53088b);
        Charset charset = Q6.f52973a;
        this.f53089a = a7Var;
    }
}
