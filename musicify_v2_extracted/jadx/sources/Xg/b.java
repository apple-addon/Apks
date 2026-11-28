package Xg;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f26387b;

    public b(Set<d> set, c cVar) {
        this.f26386a = a(set);
        this.f26387b = cVar;
    }

    public static String a(Set<d> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            d next = it.next();
            sb2.append(next.a());
            sb2.append('/');
            sb2.append(next.b());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // Xg.g
    public final String getUserAgent() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        c cVar = this.f26387b;
        synchronized (cVar.f26389a) {
            setUnmodifiableSet = Collections.unmodifiableSet(cVar.f26389a);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f26386a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(' ');
        synchronized (cVar.f26389a) {
            setUnmodifiableSet2 = Collections.unmodifiableSet(cVar.f26389a);
        }
        sb2.append(a(setUnmodifiableSet2));
        return sb2.toString();
    }
}
