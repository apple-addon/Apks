package com.apple.android.medialibrary.playlist.events;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37809c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String mediaEntityID, int i10) {
        super(f.a.ITEM_UNDO_SELECT_PROCESSED);
        l.g(mediaEntityID, "mediaEntityID");
        this.f37808b = mediaEntityID;
        this.f37809c = i10;
    }
}
