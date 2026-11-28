package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/playback/util/LocaleUtil;", "", "<init>", "()V", "getChineseScript", "", "locale", "Ljava/util/Locale;", "getSystemLyricsLanguage", "getSystemLyricsScripts", "", "matchToSystemLyricsScript", "availableScriptNames", "Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocaleUtil {
    public static final com.apple.android.music.playback.util.LocaleUtil INSTANCE = null;

    static {
            com.apple.android.music.playback.util.LocaleUtil r0 = new com.apple.android.music.playback.util.LocaleUtil
            r0.<init>()
            com.apple.android.music.playback.util.LocaleUtil.INSTANCE = r0
            return
    }

    private LocaleUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String getChineseScript(java.util.Locale r6) {
            r5 = this;
            java.util.Locale r5 = java.util.Locale.SIMPLIFIED_CHINESE
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            r0 = 0
            if (r5 == 0) goto L10
            r5 = 73
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L4e
        L10:
            java.util.Locale r5 = java.util.Locale.TRADITIONAL_CHINESE
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            r1 = 74
            if (r5 == 0) goto L1f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            goto L4e
        L1f:
            java.util.Locale r5 = new java.util.Locale
            java.util.Locale r2 = java.util.Locale.CHINESE
            java.lang.String r3 = r2.getLanguage()
            java.lang.String r4 = "HK"
            r5.<init>(r3, r4)
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 == 0) goto L37
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            goto L4e
        L37:
            java.util.Locale r5 = new java.util.Locale
            java.lang.String r2 = r2.getLanguage()
            java.lang.String r3 = "MO"
            r5.<init>(r2, r3)
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 == 0) goto L4d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            goto L4e
        L4d:
            r5 = r0
        L4e:
            if (r5 == 0) goto L59
            int r5 = r5.intValue()
            java.lang.String r5 = android.icu.lang.UScript.getName(r5)
            return r5
        L59:
            return r0
    }

    public static final java.lang.String getSystemLyricsLanguage() {
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = r0.getScript()
            if (r1 == 0) goto L10
            boolean r2 = Gj.A.Q(r1)
            if (r2 == 0) goto L16
        L10:
            com.apple.android.music.playback.util.LocaleUtil r1 = com.apple.android.music.playback.util.LocaleUtil.INSTANCE
            java.lang.String r1 = r1.getChineseScript(r0)
        L16:
            java.lang.String r2 = r0.getLanguage()
            if (r1 == 0) goto L22
            boolean r3 = Gj.A.Q(r1)
            if (r3 == 0) goto L26
        L22:
            java.lang.String r1 = r0.getCountry()
        L26:
            java.lang.String r0 = "-"
            java.lang.String r0 = J3.C1334e.a(r2, r0, r1)
            return r0
    }

    public static final java.util.List<java.lang.String> getSystemLyricsScripts() {
            java.util.Locale r0 = java.util.Locale.getDefault()
            int[] r1 = android.icu.lang.UScript.getCode(r0)
            if (r1 == 0) goto L37
            java.util.Locale r2 = java.util.Locale.JAPAN
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L21
            r0 = 54
            java.lang.String r0 = android.icu.lang.UScript.getShortName(r0)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.ArrayList r0 = p042bi.o.v(r0)
            goto L26
        L21:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L26:
            int r2 = r1.length
            r3 = 0
        L28:
            if (r3 >= r2) goto L36
            r4 = r1[r3]
            java.lang.String r4 = android.icu.lang.UScript.getShortName(r4)
            r0.add(r4)
            int r3 = r3 + 1
            goto L28
        L36:
            return r0
        L37:
            r0 = 0
            return r0
    }

    public static final java.lang.String matchToSystemLyricsScript(com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r9) {
            java.util.List r0 = getSystemLyricsScripts()
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L5f
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L10
            goto L5f
        L10:
            if (r9 != 0) goto L13
            goto L5f
        L13:
            long r1 = r9.size()
            r3 = 0
        L19:
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 >= 0) goto L5f
            java.lang.String r5 = r9.get(r3)
            kotlin.jvm.internal.l.d(r5)
            r6 = 1
            char[] r6 = new char[r6]
            r7 = 45
            r8 = 0
            r6[r8] = r7
            java.util.List r6 = Gj.A.b0(r5, r6)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.HashSet r7 = new java.util.HashSet
            r8 = 12
            int r8 = p042bi.p.A(r6, r8)
            int r8 = p042bi.G.n(r8)
            r7.<init>(r8)
            p042bi.v.J0(r6, r7)
            java.util.Iterator r6 = r0.iterator()
        L48:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L5b
            java.lang.Object r8 = r6.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r7.contains(r8)
            if (r8 == 0) goto L48
            return r5
        L5b:
            r5 = 1
            long r3 = r3 + r5
            goto L19
        L5f:
            r9 = 0
            return r9
    }
}
