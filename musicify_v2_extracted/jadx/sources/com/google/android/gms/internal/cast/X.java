package com.google.android.gms.internal.cast;

import android.os.Looper;
import p146ge.C4993b;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4993b f53027c = new C4993b("MediaRouterOPTListener", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4377d0 f53028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerC4496s0 f53029b;

    public X(C4377d0 c4377d0) {
        C5538m.h(c4377d0);
        this.f53028a = c4377d0;
        this.f53029b = new HandlerC4496s0(Looper.getMainLooper());
    }
}
