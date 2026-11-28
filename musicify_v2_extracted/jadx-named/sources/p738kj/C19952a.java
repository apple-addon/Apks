package p738kj;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p085Dj.C0904a;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1157n0;

/* JADX INFO: renamed from: kj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19952a implements C0904a.c {

    /* JADX INFO: renamed from: a */
    public static final C19952a f64567a = new C19952a();

    @Override // p085Dj.C0904a.c
    /* JADX INFO: renamed from: d */
    public final Iterable mo1099d(Object obj) {
        int i10 = C19955d.f64569a;
        Collection<? extends InterfaceC1130a> collectionMo1857k = ((InterfaceC1157n0) obj).mo1857k();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(collectionMo1857k, 10));
        Iterator<T> it = collectionMo1857k.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1157n0) it.next()).mo1846a());
        }
        return arrayList;
    }
}
