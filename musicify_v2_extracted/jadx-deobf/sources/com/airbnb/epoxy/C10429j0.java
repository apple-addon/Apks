package com.airbnb.epoxy;

import android.content.Context;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9142L;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10429j0 implements InterfaceC9130B {

    /* JADX INFO: renamed from: a */
    public final RecyclerView.C9419t f38084a;

    /* JADX INFO: renamed from: b */
    public final C10408a f38085b;

    /* JADX INFO: renamed from: c */
    public final WeakReference<Context> f38086c;

    public C10429j0(Context context, RecyclerView.C9419t viewPool, C10408a parent) {
        C19981l.m26525g(viewPool, "viewPool");
        C19981l.m26525g(parent, "parent");
        this.f38084a = viewPool;
        this.f38085b = parent;
        this.f38086c = new WeakReference<>(context);
    }

    @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
    public final void onContextDestroyed() {
        C10408a c10408a = this.f38085b;
        c10408a.getClass();
        if (C10410b.m14939a(this.f38086c.get())) {
            this.f38084a.mo13608a();
            c10408a.f38048a.remove(this);
        }
    }
}
