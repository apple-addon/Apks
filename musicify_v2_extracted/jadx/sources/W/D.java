package W;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f24368a;

    public D(N n10) {
        this.f24368a = n10;
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        Object key = ((Y) t10).getKey();
        N n10 = this.f24368a;
        return com.apple.android.music.library3.librarypin.o.g(Integer.valueOf(n10.b(key)), Integer.valueOf(n10.b(((Y) t9).getKey())));
    }
}
