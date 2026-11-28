package com.google.android.gms.internal.cast;

import com.google.android.gms.common.api.Status;
import java.util.Objects;
import p047C3.C0514b;
import p452Ve.C7202l;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC16492A0 extends BinderC16627R0 {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7202l f54299f;

    public BinderC16492A0(C16508C0 c16508c0, C7202l c7202l) {
        this.f54299f = c7202l;
        Objects.requireNonNull(c16508c0);
    }

    @Override // com.google.android.gms.internal.cast.BinderC16627R0, com.google.android.gms.internal.cast.InterfaceC16596N0
    /* JADX INFO: renamed from: Q0 */
    public final void mo20366Q0(Status status, C16572K0 c16572k0) {
        C16620Q0 c16620q0 = new C16620Q0(Status.f54256e, c16572k0);
        C16516D0 c16516d0 = new C16516D0();
        c16516d0.f54322a = c16620q0;
        C0514b.m954m(status, c16516d0, this.f54299f);
    }
}
