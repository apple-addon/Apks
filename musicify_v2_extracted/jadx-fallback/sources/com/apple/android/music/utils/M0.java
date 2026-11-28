package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M0 extends com.apple.android.music.utils.L0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.Set<java.lang.Character.UnicodeBlock> f51153e = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(java.lang.CharSequence r3, java.util.Set r4) {
                java.lang.String r0 = "languageClass"
                kotlin.jvm.internal.l.g(r4, r0)
                r0 = 0
                if (r3 == 0) goto L26
                java.lang.CharSequence r3 = Gj.A.k0(r3)
                r1 = r0
            Ld:
                int r2 = r3.length()
                if (r1 >= r2) goto L26
                char r2 = r3.charAt(r1)
                java.lang.Character$UnicodeBlock r2 = java.lang.Character.UnicodeBlock.of(r2)
                boolean r2 = r4.contains(r2)
                if (r2 == 0) goto L23
                r3 = 1
                return r3
            L23:
                int r1 = r1 + 1
                goto Ld
            L26:
                return r0
        }
    }

    static {
            java.lang.Character$UnicodeBlock r0 = java.lang.Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS
            java.lang.Character$UnicodeBlock r1 = java.lang.Character.UnicodeBlock.HIRAGANA
            java.lang.Character$UnicodeBlock r2 = java.lang.Character.UnicodeBlock.KATAKANA
            java.lang.Character$UnicodeBlock r3 = java.lang.Character.UnicodeBlock.THAI
            java.lang.Character$UnicodeBlock[] r0 = new java.lang.Character.UnicodeBlock[]{r0, r1, r2, r3}
            java.util.Set r0 = p042bi.n.q0(r0)
            com.apple.android.music.utils.M0.f51153e = r0
            return
    }
}
