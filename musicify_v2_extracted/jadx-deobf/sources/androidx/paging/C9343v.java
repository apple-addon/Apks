package androidx.paging;

import ai.InterfaceC8529f;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.InterfaceC19977h;

/* JADX INFO: renamed from: androidx.paging.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9343v implements AbstractC9320h.c, InterfaceC19977h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9342u<Object, Object> f33369a;

    public C9343v(C9342u<Object, Object> c9342u) {
        this.f33369a = c9342u;
    }

    @Override // androidx.paging.AbstractC9320h.c
    /* JADX INFO: renamed from: a */
    public final void mo13207a() {
        this.f33369a.m13193c();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AbstractC9320h.c) && (obj instanceof InterfaceC19977h)) {
            return getFunctionDelegate().equals(((InterfaceC19977h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC19977h
    public final InterfaceC8529f<?> getFunctionDelegate() {
        return new C19980k(0, this.f33369a, C9342u.class, "invalidate", "invalidate()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
