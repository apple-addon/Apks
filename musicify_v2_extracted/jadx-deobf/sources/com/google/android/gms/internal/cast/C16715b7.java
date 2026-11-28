package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import p452Ve.InterfaceC7196f;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16715b7 implements InterfaceC7196f {

    /* JADX INFO: renamed from: b */
    public static final C16710b2 f54527b = new C16710b2();

    /* JADX INFO: renamed from: a */
    public final Object f54528a;

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        C16726d0 c16726d0 = (C16726d0) this.f54528a;
        c16726d0.getClass();
        C16726d0.f54539j.m24858c("Fail to store SessionState", new Object[0]);
        c16726d0.m20517c(100);
    }

    public C16715b7() {
        int i10 = C16813m6.f54648a;
        C16706a7 c16706a7 = new C16706a7(C16538F6.f54342a, f54527b);
        Charset charset = C16626Q6.f54409a;
        this.f54528a = c16706a7;
    }
}
