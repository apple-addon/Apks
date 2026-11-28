package p288nj;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p042bi.s;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static final HashSet a(Iterable iterable) {
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set<f> setE = ((l) it.next()).e();
            if (setE == null) {
                return null;
            }
            s.D(setE, hashSet);
        }
        return hashSet;
    }
}
