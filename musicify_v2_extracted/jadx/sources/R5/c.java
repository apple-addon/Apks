package R5;

import M5.C1645e;
import Qj.C1823b;
import com.apple.android.music.library3.Q0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S5.i<T> f16936a;

    public c(S5.i<T> tracker) {
        l.g(tracker, "tracker");
        this.f16936a = tracker;
    }

    @Override // R5.f
    public final C1823b b(C1645e constraints) {
        l.g(constraints, "constraints");
        return Q0.h(new b(this, null));
    }

    public abstract int c();

    public abstract boolean d(T t9);
}
