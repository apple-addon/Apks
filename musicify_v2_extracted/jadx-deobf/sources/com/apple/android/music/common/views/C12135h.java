package com.apple.android.music.common.views;

import com.apple.android.music.player.C13653e;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p292Nj.C4111l;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: com.apple.android.music.common.views.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12135h implements InterfaceC25705F.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2806x f43795a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43796b;

    public C12135h(C2806x c2806x, C4111l c4111l) {
        this.f43795a = c2806x;
        this.f43796b = c4111l;
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onMediaMetadataChanged(C25746y metadata) {
        C19981l.m26525g(metadata, "metadata");
        C25744w c25744wMo4100c = this.f43795a.mo4100c();
        String str = c25744wMo4100c != null ? c25744wMo4100c.f88925a : null;
        C13653e.m17284G(this);
        C4111l c4111l = this.f43796b;
        if (c4111l.isActive()) {
            c4111l.resumeWith(str);
        }
    }
}
