package p232kj;

import Ei.InterfaceC1068a;
import Ei.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Dj.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f62949a = new a();

    @Override // Dj.a.c
    public final Iterable d(Object obj) {
        int i10 = d.f62951a;
        Collection<? extends InterfaceC1068a> collectionK = ((n0) obj).k();
        ArrayList arrayList = new ArrayList(p.A(collectionK, 10));
        Iterator<T> it = collectionK.iterator();
        while (it.hasNext()) {
            arrayList.add(((n0) it.next()).a());
        }
        return arrayList;
    }
}
