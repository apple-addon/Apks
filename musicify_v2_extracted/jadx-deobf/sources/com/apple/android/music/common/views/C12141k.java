package com.apple.android.music.common.views;

import com.apple.android.music.player.C13653e;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p292Nj.C4111l;
import p987z3.AbstractC25712M;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: com.apple.android.music.common.views.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12141k implements InterfaceC25705F.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2806x f43810a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43811b;

    public C12141k(C2806x c2806x, C4111l c4111l) {
        this.f43810a = c2806x;
        this.f43811b = c4111l;
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onTimelineChanged(AbstractC25712M timeline, int i10) {
        C19981l.m26525g(timeline, "timeline");
        timeline.mo3618o();
        C13653e.m17284G(this);
        C2806x c2806x = this.f43810a;
        C25744w c25744w = c2806x.getCurrentTimeline().mo3571m(1, c2806x.f8085a, 0L).f88455c;
        C19981l.m26524f(c25744w, "getMediaItemAt(...)");
        Objects.toString(c25744w.f88928d.f89110a);
        C4111l c4111l = this.f43811b;
        if (c4111l.isActive()) {
            c4111l.resumeWith(c25744w);
        }
    }
}
