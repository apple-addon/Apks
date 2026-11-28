package p962y;

import java.util.HashSet;

/* JADX INFO: renamed from: y.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25219a {

    /* JADX INFO: renamed from: b */
    public static final C25219a f86036b = new C25219a(new int[]{0, 1, 2, 3, 4, 5, 6, 7});

    /* JADX INFO: renamed from: a */
    public final HashSet<Integer> f86037a = new HashSet<>();

    static {
        new C25219a(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public C25219a(int[] iArr) {
        for (int i10 : iArr) {
            this.f86037a.add(Integer.valueOf(i10));
        }
    }
}
