package W;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f24364a;

    public B(N n10) {
        this.f24364a = n10;
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        Object key = ((Y) t9).getKey();
        N n10 = this.f24364a;
        return com.apple.android.music.library3.librarypin.o.g(Integer.valueOf(n10.b(key)), Integer.valueOf(n10.b(((Y) t10).getKey())));
    }
}
