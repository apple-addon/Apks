package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class F extends RecyclerView.k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33051g;

    public F() {
        this.f33240a = null;
        this.f33241b = new ArrayList<>();
        this.f33242c = 120L;
        this.f33243d = 120L;
        this.f33244e = 250L;
        this.f33245f = 250L;
        this.f33051g = true;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract void k(RecyclerView.D d10);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean l(RecyclerView.D d10, RecyclerView.D d11, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean m(RecyclerView.D d10, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public abstract void n(RecyclerView.D d10);

    @SuppressLint({"UnknownNullness"})
    public final void o(RecyclerView.D d10) {
        r(d10);
        c(d10);
    }

    @SuppressLint({"UnknownNullness"})
    public void p(RecyclerView.D d10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void q(RecyclerView.D d10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void r(RecyclerView.D d10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void s(RecyclerView.D d10) {
    }
}
