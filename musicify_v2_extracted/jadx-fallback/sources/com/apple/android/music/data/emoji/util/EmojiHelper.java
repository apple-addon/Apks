package com.apple.android.music.data.emoji.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/data/emoji/util/EmojiHelper;", "", "<init>", "()V", "getEmojiInUnicode", "", "codePoint", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiHelper {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.util.EmojiHelper INSTANCE = null;

    static {
            com.apple.android.music.data.emoji.util.EmojiHelper r0 = new com.apple.android.music.data.emoji.util.EmojiHelper
            r0.<init>()
            com.apple.android.music.data.emoji.util.EmojiHelper.INSTANCE = r0
            return
    }

    private EmojiHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getEmojiInUnicode(java.lang.String r9) {
            r8 = this;
            java.lang.String r8 = "codePoint"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = " "
            java.lang.String[] r8 = new java.lang.String[]{r8}
            r0 = 6
            java.util.List r8 = Gj.A.a0(r9, r8, r0)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        L19:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r0.length()
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r4 = r3
            r5 = r4
        L2e:
            if (r4 > r1) goto L53
            if (r5 != 0) goto L34
            r6 = r4
            goto L35
        L34:
            r6 = r1
        L35:
            char r6 = r0.charAt(r6)
            r7 = 32
            int r6 = kotlin.jvm.internal.l.h(r6, r7)
            if (r6 > 0) goto L43
            r6 = r2
            goto L44
        L43:
            r6 = r3
        L44:
            if (r5 != 0) goto L4d
            if (r6 != 0) goto L4a
            r5 = r2
            goto L2e
        L4a:
            int r4 = r4 + 1
            goto L2e
        L4d:
            if (r6 != 0) goto L50
            goto L53
        L50:
            int r1 = r1 + (-1)
            goto L2e
        L53:
            int r1 = r1 + 1
            java.lang.CharSequence r0 = r0.subSequence(r4, r1)
            java.lang.String r0 = r0.toString()
            java.lang.Integer r0 = java.lang.Integer.decode(r0)
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.intValue()
            char[] r0 = java.lang.Character.toChars(r0)
            int r1 = r0.length
        L6d:
            if (r3 >= r1) goto L19
            char r2 = r0[r3]
            r9.append(r2)
            int r3 = r3 + 1
            goto L6d
        L77:
            java.lang.String r8 = r9.toString()
            java.lang.String r9 = "toString(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            return r8
    }
}
