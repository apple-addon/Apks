package com.apple.android.music.medialibrary.events;

import kotlin.Metadata;
import p097E9.C1040b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m26487d2 = {"Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;", "LE9/b;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SetOfflineAvailableSuccessMLEvent extends C1040b {

    /* JADX INFO: renamed from: d */
    public int f46657d;

    public SetOfflineAvailableSuccessMLEvent(int i10, long j10, String str) {
        super(i10, j10, str);
        this.f46657d = i10;
    }

    @Override // p097E9.C1040b
    /* JADX INFO: renamed from: a */
    public final void mo1759a(int i10) {
        this.f46657d = i10;
    }
}
