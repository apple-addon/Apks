package p203jb;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f61050a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList<Runnable> f61051b = new ArrayList<>();

    public static void a() {
        ArrayList<Runnable> arrayList = f61051b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).run();
        }
    }
}
