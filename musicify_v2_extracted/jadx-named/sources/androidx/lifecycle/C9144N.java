package androidx.lifecycle;

import android.os.Handler;
import p352Qg.RunnableC4794e;

/* JADX INFO: renamed from: androidx.lifecycle.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9144N implements InterfaceC9131C {

    /* JADX INFO: renamed from: h */
    public static final C9144N f31920h = new C9144N();

    /* JADX INFO: renamed from: a */
    public int f31921a;

    /* JADX INFO: renamed from: b */
    public int f31922b;

    /* JADX INFO: renamed from: e */
    public Handler f31925e;

    /* JADX INFO: renamed from: c */
    public boolean f31923c = true;

    /* JADX INFO: renamed from: d */
    public boolean f31924d = true;

    /* JADX INFO: renamed from: f */
    public final C9134D f31926f = new C9134D(this);

    /* JADX INFO: renamed from: g */
    public final RunnableC4794e f31927g = new RunnableC4794e(this, 1);

    /* JADX INFO: renamed from: androidx.lifecycle.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    @Override // androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        return this.f31926f;
    }
}
