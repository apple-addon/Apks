package com.fasterxml.jackson.core;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16298b {

    /* JADX INFO: renamed from: a */
    public static final C16297a f53875a;

    /* JADX INFO: renamed from: b */
    public static final C16297a f53876b;

    /* JADX INFO: renamed from: c */
    public static final C16297a f53877c;

    /* JADX INFO: renamed from: d */
    public static final C16297a f53878d;

    static {
        C16297a c16297a = new C16297a("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f53875a = c16297a;
        f53876b = new C16297a(c16297a, "MIME-NO-LINEFEEDS", Log.LOG_LEVEL_OFF);
        f53877c = new C16297a(c16297a, "PEM", 64);
        StringBuilder sb2 = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb2.setCharAt(sb2.indexOf("+"), '-');
        sb2.setCharAt(sb2.indexOf("/"), '_');
        f53878d = new C16297a("MODIFIED-FOR-URL", sb2.toString(), false, (char) 0, Log.LOG_LEVEL_OFF);
    }
}
