package com.fasterxml.jackson.core;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f52459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f52460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f52461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f52462d;

    static {
        a aVar = new a("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f52459a = aVar;
        f52460b = new a(aVar, "MIME-NO-LINEFEEDS", Log.LOG_LEVEL_OFF);
        f52461c = new a(aVar, "PEM", 64);
        StringBuilder sb2 = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb2.setCharAt(sb2.indexOf("+"), '-');
        sb2.setCharAt(sb2.indexOf("/"), '_');
        f52462d = new a("MODIFIED-FOR-URL", sb2.toString(), false, (char) 0, Log.LOG_LEVEL_OFF);
    }
}
