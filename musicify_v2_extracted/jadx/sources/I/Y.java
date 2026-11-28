package I;

import Aj.C;
import F.C1104l;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y<T, E extends Aj.C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6689a = BR.negativeOptionDrawable;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.B<E> f6691c;

    public Y() {
        F.B b10 = C1104l.f3644a;
        this.f6691c = new F.B<>();
    }

    public final Aj.C a(int i10, Object obj) {
        X.a aVar = new X.a(obj);
        this.f6691c.i(i10, aVar);
        return aVar;
    }
}
