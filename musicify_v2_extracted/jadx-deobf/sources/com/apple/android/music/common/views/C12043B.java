package com.apple.android.music.common.views;

import android.os.Bundle;
import com.apple.android.music.player.C13653e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p196J4.C2544B;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2806x;
import p292Nj.C4111l;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: com.apple.android.music.common.views.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12043B implements C2806x.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f43398a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43399b;

    public C12043B(String str, C4111l c4111l) {
        this.f43398a = str;
        this.f43399b = c4111l;
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: i */
    public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B controller, C2775r4 c2775r4, Bundle args) {
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(args, "args");
        if (C19981l.m26521c(c2775r4.f9098b, this.f43398a)) {
            C13653e.m17285H(this);
            C4111l c4111l = this.f43399b;
            if (c4111l.isActive()) {
                c4111l.resumeWith(Unit.f64582a);
            }
        }
        return C1363i.m2294e(0);
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: l */
    public final void mo4142l(C2544B controller) {
        C19981l.m26525g(controller, "controller");
        C13653e.m17285H(this);
        this.f43399b.mo6231q(new CancellationException("MediaController session disconnected. Cancel coroutine"));
    }
}
