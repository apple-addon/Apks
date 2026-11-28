package com.apple.android.music.common.views;

import J4.C1483x;
import J4.r4;
import J4.v4;
import Nj.C1709l;
import android.os.Bundle;
import com.apple.android.music.player.C3890e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B implements C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f42201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42202b;

    public B(String str, C1709l c1709l) {
        this.f42201a = str;
        this.f42202b = c1709l;
    }

    @Override // J4.B.a
    public final Zf.q<v4> i(J4.B controller, r4 r4Var, Bundle args) {
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(args, "args");
        if (kotlin.jvm.internal.l.c(r4Var.f8990b, this.f42201a)) {
            C3890e.H(this);
            C1709l c1709l = this.f42202b;
            if (c1709l.isActive()) {
                c1709l.resumeWith(Unit.f62964a);
            }
        }
        return F9.i.e(0);
    }

    @Override // J4.B.a
    public final void l(J4.B controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        C3890e.H(this);
        this.f42202b.q(new CancellationException("MediaController session disconnected. Cancel coroutine"));
    }
}
