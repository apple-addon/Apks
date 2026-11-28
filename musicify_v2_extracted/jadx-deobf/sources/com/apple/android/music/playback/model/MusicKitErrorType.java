package com.apple.android.music.playback.model;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/playback/model/MusicKitErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "CONNECTION_ERROR", "UNAUTHORIZED", "INVALID_MUT", "INVALID_SUBSCRIPTION", "SERVER_ERROR", "PARSE_ERROR", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum MusicKitErrorType {
    UNKNOWN,
    CONNECTION_ERROR,
    UNAUTHORIZED,
    INVALID_MUT,
    INVALID_SUBSCRIPTION,
    SERVER_ERROR,
    PARSE_ERROR;

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    public static InterfaceC18961a<MusicKitErrorType> getEntries() {
        return $ENTRIES;
    }
}
