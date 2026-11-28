package com.apple.android.music.common.views;

import com.apple.android.music.player.C13653e;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;
import p196J4.C2544B;
import p196J4.C2806x;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12133g implements C2806x.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12135h f43791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43792b;

    public C12133g(C12135h c12135h, C4111l c4111l) {
        this.f43791a = c12135h;
        this.f43792b = c4111l;
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: l */
    public final void mo4142l(C2544B controller) {
        C19981l.m26525g(controller, "controller");
        C13653e.m17284G(this.f43791a);
        C13653e.m17285H(this);
        C4111l c4111l = this.f43792b;
        if (c4111l.isActive()) {
            c4111l.mo6231q(new CancellationException("MediaController session disconnected while waiting for metadata change"));
        }
    }
}
