package com.apple.android.music.common.views;

import com.apple.android.music.player.C13653e;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;
import p196J4.C2544B;
import p196J4.C2806x;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12139j implements C2806x.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12141k f43806a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43807b;

    public C12139j(C12141k c12141k, C4111l c4111l) {
        this.f43806a = c12141k;
        this.f43807b = c4111l;
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: l */
    public final void mo4142l(C2544B controller) {
        C19981l.m26525g(controller, "controller");
        C13653e.m17284G(this.f43806a);
        C13653e.m17285H(this);
        C4111l c4111l = this.f43807b;
        if (c4111l.isActive()) {
            c4111l.mo6231q(new CancellationException("MediaController session disconnected while waiting for queue change at index 1"));
        }
    }
}
