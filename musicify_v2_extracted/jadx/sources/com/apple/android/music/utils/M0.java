package com.apple.android.music.utils;

import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M0 extends L0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set<Character.UnicodeBlock> f51153e = p042bi.n.q0(new Character.UnicodeBlock[]{Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS, Character.UnicodeBlock.HIRAGANA, Character.UnicodeBlock.KATAKANA, Character.UnicodeBlock.THAI});

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(CharSequence charSequence, Set languageClass) {
            kotlin.jvm.internal.l.g(languageClass, "languageClass");
            if (charSequence != null) {
                CharSequence charSequenceK0 = Gj.A.k0(charSequence);
                for (int i10 = 0; i10 < charSequenceK0.length(); i10++) {
                    if (languageClass.contains(Character.UnicodeBlock.of(charSequenceK0.charAt(i10)))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
