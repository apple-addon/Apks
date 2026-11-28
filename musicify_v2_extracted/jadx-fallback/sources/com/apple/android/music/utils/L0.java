package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.util.Formatter f51148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.StringBuilder f51149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f51150c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern f51151d = null;

    static {
            java.lang.String r0 = "<(\"[^\"]*\"|'[^']*'|[^'\">])*>"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.utils.L0.f51150c = r0
            java.lang.String r0 = "&\\w*;"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.utils.L0.f51151d = r0
            return
    }

    public static boolean a(java.lang.String r4) {
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r4.length()
            r2 = r1
        Ld:
            if (r2 >= r0) goto L2b
            int r3 = r4.codePointAt(r2)
            boolean r3 = java.lang.Character.isLetter(r3)
            if (r3 == 0) goto L28
            char r4 = r4.charAt(r2)
            r0 = 1424(0x590, float:1.995E-42)
            if (r4 < r0) goto L27
            r0 = 1791(0x6ff, float:2.51E-42)
            if (r4 > r0) goto L27
            r4 = 1
            return r4
        L27:
            return r1
        L28:
            int r2 = r2 + 1
            goto Ld
        L2b:
            return r1
    }

    public static java.lang.String b(android.content.Context r1, int r2) {
            r0 = 2
            if (r2 == r0) goto L1c
            r0 = 3
            if (r2 == r0) goto L18
            r0 = 4
            if (r2 == r0) goto L14
            r0 = 6
            if (r2 == r0) goto L10
            r2 = 2132019891(0x7f140ab3, float:1.967813E38)
            goto L1f
        L10:
            r2 = 2132017679(0x7f14020f, float:1.9673643E38)
            goto L1f
        L14:
            r2 = 2132019182(0x7f1407ee, float:1.9676692E38)
            goto L1f
        L18:
            r2 = 2132017547(0x7f14018b, float:1.9673375E38)
            goto L1f
        L1c:
            r2 = 2132020172(0x7f140bcc, float:1.96787E38)
        L1f:
            java.lang.String r1 = r1.getString(r2)
            return r1
    }

    public static boolean c(java.lang.String r8) {
            java.util.regex.Pattern r0 = com.apple.android.music.utils.L0.f51150c
            java.util.regex.Matcher r0 = r0.matcher(r8)
            java.util.Stack r1 = new java.util.Stack
            r1.<init>()
            r2 = 0
            r3 = r2
        Ld:
            boolean r4 = r0.find()
            r5 = 1
            if (r4 == 0) goto L5f
            java.lang.String r3 = r0.group()
            java.lang.String r4 = "<|>"
            java.lang.String r6 = ""
            java.lang.String r3 = r3.replaceAll(r4, r6)
            java.lang.String r3 = r3.toLowerCase()
            int r4 = r3.length()
            int r4 = r4 - r5
            char r4 = r3.charAt(r4)
            r7 = 47
            if (r4 != r7) goto L32
            goto L5d
        L32:
            char r4 = r3.charAt(r2)
            if (r4 != r7) goto L5a
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L3f
            return r2
        L3f:
            java.lang.String r4 = "/"
            java.lang.String r3 = r3.replaceAll(r4, r6)
            java.lang.Object r4 = r1.pop()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r6 = " "
            java.lang.String[] r4 = r4.split(r6)
            r4 = r4[r2]
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L5d
            return r2
        L5a:
            r1.push(r3)
        L5d:
            r3 = r5
            goto Ld
        L5f:
            java.util.regex.Pattern r0 = com.apple.android.music.utils.L0.f51151d
            java.util.regex.Matcher r8 = r0.matcher(r8)
            boolean r8 = r8.find()
            if (r8 == 0) goto L6c
            return r5
        L6c:
            if (r3 != 0) goto L6f
            return r2
        L6f:
            int r8 = r1.size()
        L73:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L8c
            java.lang.Object r0 = r1.pop()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L73
            java.lang.String r3 = "br"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L73
            int r8 = r8 + (-1)
            goto L73
        L8c:
            if (r8 != 0) goto L8f
            return r5
        L8f:
            return r2
    }

    public static java.lang.String d(java.util.Date r10, java.util.Date r11, boolean r12, int... r13) {
            java.util.Formatter r0 = com.apple.android.music.utils.L0.f51148a
            if (r0 != 0) goto L1a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 50
            r0.<init>(r1)
            com.apple.android.music.utils.L0.f51149b = r0
            java.util.Formatter r0 = new java.util.Formatter
            java.lang.StringBuilder r1 = com.apple.android.music.utils.L0.f51149b
            java.util.Locale r2 = java.util.Locale.getDefault()
            r0.<init>(r1, r2)
            com.apple.android.music.utils.L0.f51148a = r0
        L1a:
            java.lang.StringBuilder r0 = com.apple.android.music.utils.L0.f51149b
            r1 = 0
            r0.setLength(r1)
            int r0 = r13.length
            r2 = 9
            if (r0 <= 0) goto L2e
            int r0 = r13.length
        L26:
            if (r1 >= r0) goto L2e
            r3 = r13[r1]
            r2 = r2 | r3
            int r1 = r1 + 1
            goto L26
        L2e:
            r9 = r2
            com.apple.android.music.AppleMusicApplication r13 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.util.Formatter r4 = com.apple.android.music.utils.L0.f51148a
            long r5 = r10.getTime()
            long r7 = r11.getTime()
            java.util.Formatter r13 = android.text.format.DateUtils.formatDateRange(r3, r4, r5, r7, r9)
            java.lang.String r13 = r13.toString()
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar
            r0.<init>()
            r0.setTime(r10)
            java.util.GregorianCalendar r10 = new java.util.GregorianCalendar
            r10.<init>()
            r10.setTime(r11)
            if (r12 == 0) goto L6d
            r11 = 7
            int r12 = r0.get(r11)
            int r10 = r10.get(r11)
            if (r12 != r10) goto L6d
            java.lang.String r10 = "\\s"
            java.lang.String r11 = ""
            java.lang.String r10 = r13.replaceAll(r10, r11)
            return r10
        L6d:
            return r13
    }
}
