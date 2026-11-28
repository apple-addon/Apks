package com.apple.android.music.data.emoji.util;

import Gj.A;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/data/emoji/util/EmojiHelper;", "", "<init>", "()V", "getEmojiInUnicode", "", "codePoint", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiHelper {
    public static final int $stable = 0;
    public static final EmojiHelper INSTANCE = new EmojiHelper();

    private EmojiHelper() {
    }

    public final String getEmojiInUnicode(String codePoint) {
        l.g(codePoint, "codePoint");
        List<String> listA0 = A.a0(codePoint, new String[]{" "}, 6);
        StringBuilder sb2 = new StringBuilder();
        for (String str : listA0) {
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = l.h(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            Integer numDecode = Integer.decode(str.subSequence(i10, length + 1).toString());
            l.d(numDecode);
            for (char c10 : Character.toChars(numDecode.intValue())) {
                sb2.append(c10);
            }
        }
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }
}
