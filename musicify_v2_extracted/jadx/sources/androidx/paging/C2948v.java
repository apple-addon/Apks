package androidx.paging;

import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.InterfaceC5264h;
import p020ai.InterfaceC2826f;

/* JADX INFO: renamed from: androidx.paging.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2948v implements AbstractC2935h.c, InterfaceC5264h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2947u<Object, Object> f32869a;

    public C2948v(C2947u<Object, Object> c2947u) {
        this.f32869a = c2947u;
    }

    @Override // androidx.paging.AbstractC2935h.c
    public final void a() {
        this.f32869a.c();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AbstractC2935h.c) && (obj instanceof InterfaceC5264h)) {
            return getFunctionDelegate().equals(((InterfaceC5264h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final InterfaceC2826f<?> getFunctionDelegate() {
        return new C5267k(0, this.f32869a, C2947u.class, "invalidate", "invalidate()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
