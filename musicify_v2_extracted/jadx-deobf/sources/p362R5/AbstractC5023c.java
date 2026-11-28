package p362R5;

import com.apple.android.music.library3.C12947Q0;
import kotlin.jvm.internal.C19981l;
import p258M5.C3626e;
import p355Qj.C4854b;
import p383S5.AbstractC5742i;

/* JADX INFO: renamed from: R5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5023c<T> implements InterfaceC5026f {

    /* JADX INFO: renamed from: a */
    public final AbstractC5742i<T> f17152a;

    public AbstractC5023c(AbstractC5742i<T> tracker) {
        C19981l.m26525g(tracker, "tracker");
        this.f17152a = tracker;
    }

    @Override // p362R5.InterfaceC5026f
    /* JADX INFO: renamed from: b */
    public final C4854b mo7025b(C3626e constraints) {
        C19981l.m26525g(constraints, "constraints");
        return C12947Q0.m16678h(new C5022b(this, null));
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo7325c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo7326d(T t9);
}
