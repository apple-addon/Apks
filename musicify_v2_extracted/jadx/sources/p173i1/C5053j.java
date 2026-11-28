package p173i1;

import F.C1112u;
import java.util.ArrayList;

/* JADX INFO: renamed from: i1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5053j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1112u<x> f59497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f59498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59499c;

    public C5053j(C1112u<x> c1112u, z zVar) {
        this.f59497a = c1112u;
        this.f59498b = zVar;
    }

    public final boolean a(long j10) {
        Object obj;
        ArrayList arrayList = this.f59498b.f59549a;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            if (w.a(((A) obj).f59408a, j10)) {
                break;
            }
            i10++;
        }
        A a10 = (A) obj;
        if (a10 != null) {
            return a10.f59415h;
        }
        return false;
    }
}
