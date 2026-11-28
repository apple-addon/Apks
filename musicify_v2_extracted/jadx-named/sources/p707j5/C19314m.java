package p707j5;

import bi.C10083v;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1728s;

/* JADX INFO: renamed from: j5.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19314m {
    /* JADX INFO: renamed from: a */
    public static final boolean m25642a(String current, String str) {
        C19981l.m26525g(current, "current");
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
                C19981l.m26524f(strSubstring, "substring(...)");
                return C19981l.m26521c(C1708A.m2880k0(strSubstring).toString(), str);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final String m25643b(Collection<?> collection) {
        C19981l.m26525g(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return C1728s.m2960j(C10083v.m14454j0(collection, ",\n", "\n", "\n", null, 56), "    ") + "},";
    }
}
