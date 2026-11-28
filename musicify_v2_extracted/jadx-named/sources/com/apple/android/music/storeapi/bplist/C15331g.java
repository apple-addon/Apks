package com.apple.android.music.storeapi.bplist;

import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15331g {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f51940a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        f51940a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        simpleDateFormat.setLenient(true);
    }
}
