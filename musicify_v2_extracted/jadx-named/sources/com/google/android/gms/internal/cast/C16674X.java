package com.google.android.gms.internal.cast;

import android.os.Looper;
import ge.C18732b;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16674X {

    /* JADX INFO: renamed from: c */
    public static final C18732b f54463c = new C18732b("MediaRouterOPTListener", null);

    /* JADX INFO: renamed from: a */
    public final C16726d0 f54464a;

    /* JADX INFO: renamed from: b */
    public final HandlerC16861s0 f54465b;

    public C16674X(C16726d0 c16726d0) {
        C20856m.m27427h(c16726d0);
        this.f54464a = c16726d0;
        this.f54465b = new HandlerC16861s0(Looper.getMainLooper());
    }
}
