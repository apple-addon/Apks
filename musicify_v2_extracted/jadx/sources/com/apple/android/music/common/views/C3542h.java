package com.apple.android.music.common.views;

import J4.C1483x;
import Nj.C1709l;
import com.apple.android.music.player.C3890e;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.common.views.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3542h implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1483x f42589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42590b;

    public C3542h(C1483x c1483x, C1709l c1709l) {
        this.f42589a = c1483x;
        this.f42590b = c1709l;
    }

    @Override // z3.F.c
    public final void onMediaMetadataChanged(p509z3.y metadata) {
        kotlin.jvm.internal.l.g(metadata, "metadata");
        C7059w c7059wC = this.f42589a.c();
        String str = c7059wC != null ? c7059wC.f86989a : null;
        C3890e.G(this);
        C1709l c1709l = this.f42590b;
        if (c1709l.isActive()) {
            c1709l.resumeWith(str);
        }
    }
}
