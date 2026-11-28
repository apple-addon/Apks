package com.apple.android.music.utils;

import bi.C10075n;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: com.apple.android.music.utils.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15509M0 extends C15506L0 {

    /* JADX INFO: renamed from: e */
    public static final Set<Character.UnicodeBlock> f52533e = C10075n.m14383q0(new Character.UnicodeBlock[]{Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS, Character.UnicodeBlock.HIRAGANA, Character.UnicodeBlock.KATAKANA, Character.UnicodeBlock.THAI});

    /* JADX INFO: renamed from: com.apple.android.music.utils.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m19370a(CharSequence charSequence, Set languageClass) {
            C19981l.m26525g(languageClass, "languageClass");
            if (charSequence != null) {
                CharSequence charSequenceM2880k0 = C1708A.m2880k0(charSequence);
                for (int i10 = 0; i10 < charSequenceM2880k0.length(); i10++) {
                    if (languageClass.contains(Character.UnicodeBlock.of(charSequenceM2880k0.charAt(i10)))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
