package com.apple.android.music.common.views;

import J4.C1483x;
import Nj.C1709l;
import com.apple.android.music.player.C3890e;
import java.util.Objects;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.common.views.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3548k implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1483x f42604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42605b;

    public C3548k(C1483x c1483x, C1709l c1709l) {
        this.f42604a = c1483x;
        this.f42605b = c1709l;
    }

    @Override // z3.F.c
    public final void onTimelineChanged(p509z3.M timeline, int i10) {
        kotlin.jvm.internal.l.g(timeline, "timeline");
        timeline.o();
        C3890e.G(this);
        C1483x c1483x = this.f42604a;
        C7059w c7059w = c1483x.getCurrentTimeline().m(1, c1483x.f7994a, 0L).f86534c;
        kotlin.jvm.internal.l.f(c7059w, "getMediaItemAt(...)");
        Objects.toString(c7059w.f86992d.f87169a);
        C1709l c1709l = this.f42605b;
        if (c1709l.isActive()) {
            c1709l.resumeWith(c7059w);
        }
    }
}
