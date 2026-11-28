package Ua;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Ua.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2453d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f22426a;

    static {
        p425ui.f fVarN = p425ui.j.n(0, 11);
        ArrayList arrayList = new ArrayList(p042bi.p.A(fVarN, 10));
        Iterator<Integer> it = fVarN.iterator();
        while (((p425ui.e) it).f76981c) {
            ((p042bi.D) it).a();
            p387si.c.f75702a.getClass();
            arrayList.add(Float.valueOf(((p387si.c.f75703b.d().nextFloat() * 2) - 1) * 6));
        }
        f22426a = arrayList;
    }
}
