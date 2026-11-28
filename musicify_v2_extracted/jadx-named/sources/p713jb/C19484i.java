package p713jb;

import java.util.ArrayList;

/* JADX INFO: renamed from: jb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19484i {

    /* JADX INFO: renamed from: a */
    public static final C19484i f62639a = new C19484i();

    /* JADX INFO: renamed from: b */
    public static final ArrayList<Runnable> f62640b = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public static void m25839a() {
        ArrayList<Runnable> arrayList = f62640b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).run();
        }
    }
}
