package com.apple.android.music.common.views;

import J4.C1483x;
import Nj.C1709l;
import com.apple.android.music.player.C3890e;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.apple.android.music.common.views.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3540g implements C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3542h f42585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42586b;

    public C3540g(C3542h c3542h, C1709l c1709l) {
        this.f42585a = c3542h;
        this.f42586b = c1709l;
    }

    @Override // J4.B.a
    public final void l(J4.B controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        C3890e.G(this.f42585a);
        C3890e.H(this);
        C1709l c1709l = this.f42586b;
        if (c1709l.isActive()) {
            c1709l.q(new CancellationException("MediaController session disconnected while waiting for metadata change"));
        }
    }
}
