package com.apple.android.music.medialibrary.events;

import E9.b;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;", "LE9/b;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetOfflineAvailableSuccessMLEvent extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45415d;

    public SetOfflineAvailableSuccessMLEvent(int i10, long j10, String str) {
        super(i10, j10, str);
        this.f45415d = i10;
    }

    @Override // E9.b
    public final void a(int i10) {
        this.f45415d = i10;
    }
}
