package com.apple.android.medialibrary.playlist.events;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.medialibrary.playlist.events.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10507a extends C10512f {

    /* JADX INFO: renamed from: b */
    public final String f38403b;

    /* JADX INFO: renamed from: c */
    public final int f38404c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10507a(String mediaEntityID, int i10) {
        super(C10512f.a.ITEM_UNDO_SELECT_PROCESSED);
        C19981l.m26525g(mediaEntityID, "mediaEntityID");
        this.f38403b = mediaEntityID;
        this.f38404c = i10;
    }
}
