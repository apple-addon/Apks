package p782nj;

import bi.C10080s;
import dj.C18167f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: nj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20899n {
    /* JADX INFO: renamed from: a */
    public static final HashSet m27461a(Iterable iterable) {
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set<C18167f> setMo3319e = ((InterfaceC20897l) it.next()).mo3319e();
            if (setMo3319e == null) {
                return null;
            }
            C10080s.m14400D(setMo3319e, hashSet);
        }
        return hashSet;
    }
}
