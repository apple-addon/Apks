package com.apple.android.music.common.views;

import J4.C1483x;
import Nj.C1709l;
import com.apple.android.music.player.C3890e;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.apple.android.music.common.views.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3546j implements C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3548k f42600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42601b;

    public C3546j(C3548k c3548k, C1709l c1709l) {
        this.f42600a = c3548k;
        this.f42601b = c1709l;
    }

    @Override // J4.B.a
    public final void l(J4.B controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        C3890e.G(this.f42600a);
        C3890e.H(this);
        C1709l c1709l = this.f42601b;
        if (c1709l.isActive()) {
            c1709l.q(new CancellationException("MediaController session disconnected while waiting for queue change at index 1"));
        }
    }
}
