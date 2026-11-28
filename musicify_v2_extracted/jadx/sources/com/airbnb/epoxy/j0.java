package com.airbnb.epoxy;

import android.content.Context;
import androidx.lifecycle.AbstractC2922u;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements androidx.lifecycle.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView.t f37496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3224a f37497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<Context> f37498c;

    public j0(Context context, RecyclerView.t viewPool, C3224a parent) {
        kotlin.jvm.internal.l.g(viewPool, "viewPool");
        kotlin.jvm.internal.l.g(parent, "parent");
        this.f37496a = viewPool;
        this.f37497b = parent;
        this.f37498c = new WeakReference<>(context);
    }

    @androidx.lifecycle.L(AbstractC2922u.a.ON_DESTROY)
    public final void onContextDestroyed() {
        C3224a c3224a = this.f37497b;
        c3224a.getClass();
        if (C3225b.a(this.f37498c.get())) {
            this.f37496a.a();
            c3224a.f37460a.remove(this);
        }
    }
}
