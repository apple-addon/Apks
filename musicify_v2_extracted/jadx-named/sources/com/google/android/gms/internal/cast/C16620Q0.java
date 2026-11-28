package com.google.android.gms.internal.cast;

import com.google.android.gms.common.api.Status;
import ke.InterfaceC19930k;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16620Q0 implements InterfaceC19930k {

    /* JADX INFO: renamed from: a */
    public final Status f54406a;

    /* JADX INFO: renamed from: b */
    public final C16572K0 f54407b;

    public C16620Q0(Status status, C16572K0 c16572k0) {
        this.f54406a = status;
        this.f54407b = c16572k0;
    }

    @Override // ke.InterfaceC19930k
    /* JADX INFO: renamed from: d */
    public final Status mo5443d() {
        return this.f54406a;
    }

    public final String toString() {
        C16572K0 c16572k0 = this.f54407b;
        C20856m.m27427h(c16572k0);
        return "OptInOptionsResultImpl[" + (c16572k0.f54373a == 1) + "]";
    }
}
