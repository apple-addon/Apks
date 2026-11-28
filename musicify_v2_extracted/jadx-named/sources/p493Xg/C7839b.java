package p493Xg;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Xg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7839b implements InterfaceC7844g {

    /* JADX INFO: renamed from: a */
    public final String f26739a;

    /* JADX INFO: renamed from: b */
    public final C7840c f26740b;

    public C7839b(Set<AbstractC7841d> set, C7840c c7840c) {
        this.f26739a = m10283a(set);
        this.f26740b = c7840c;
    }

    /* JADX INFO: renamed from: a */
    public static String m10283a(Set<AbstractC7841d> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<AbstractC7841d> it = set.iterator();
        while (it.hasNext()) {
            AbstractC7841d next = it.next();
            sb2.append(next.mo10281a());
            sb2.append('/');
            sb2.append(next.mo10282b());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // p493Xg.InterfaceC7844g
    public final String getUserAgent() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        C7840c c7840c = this.f26740b;
        synchronized (c7840c.f26742a) {
            setUnmodifiableSet = Collections.unmodifiableSet(c7840c.f26742a);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f26739a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(' ');
        synchronized (c7840c.f26742a) {
            setUnmodifiableSet2 = Collections.unmodifiableSet(c7840c.f26742a);
        }
        sb2.append(m10283a(setUnmodifiableSet2));
        return sb2.toString();
    }
}
