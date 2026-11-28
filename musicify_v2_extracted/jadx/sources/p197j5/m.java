package p197j5;

import Gj.A;
import Gj.s;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final boolean a(String current, String str) {
        l.g(current, "current");
        if (current.equals(str)) {
            return true;
        }
        if (current.length() != 0) {
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i10 < current.length()) {
                char cCharAt = current.charAt(i10);
                int i13 = i12 + 1;
                if (i12 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i11++;
                    } else if (cCharAt == ')' && (i11 = i11 - 1) == 0 && i12 != current.length() - 1) {
                    }
                    i10++;
                    i12 = i13;
                }
            }
            if (i11 == 0) {
                String strSubstring = current.substring(1, current.length() - 1);
                l.f(strSubstring, "substring(...)");
                return l.c(A.k0(strSubstring).toString(), str);
            }
        }
        return false;
    }

    public static final String b(Collection<?> collection) {
        l.g(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return s.j(v.j0(collection, ",\n", "\n", "\n", null, 56), "    ") + "},";
    }
}
