package p337Q1;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p170I.C2081U0;

/* JADX INFO: renamed from: Q1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4719a {
    /* JADX INFO: renamed from: a */
    public static final ArrayList m7007a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static String m7008b(List list, String str, C2081U0 c2081u0, int i10) {
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        String str2 = (i10 & 2) != 0 ? "" : "[\n\t";
        String str3 = (i10 & 4) == 0 ? "\n]" : "";
        if ((i10 & 32) != 0) {
            c2081u0 = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            i11++;
            if (i11 > 1) {
                sb2.append((CharSequence) str);
            }
            if (c2081u0 != null) {
                sb2.append((CharSequence) c2081u0.invoke(obj));
            } else if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final Void m7009c(String str) {
        throw new NoSuchElementException(str);
    }

    /* JADX INFO: renamed from: d */
    public static final void m7010d(String str) {
        throw new UnsupportedOperationException(str);
    }
}
