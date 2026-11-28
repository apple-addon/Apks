package com.apple.android.medialibrary.playlist.events;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K6.a f37811c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(K6.a errorType, String str) {
        super(f.a.ERROR);
        l.g(errorType, "errorType");
        this.f37810b = str;
        this.f37811c = errorType;
    }
}
