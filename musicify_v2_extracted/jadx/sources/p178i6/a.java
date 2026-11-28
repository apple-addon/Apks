package p178i6;

import Nj.InterfaceC1721r0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2922u f59562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1721r0 f59563b;

    public a(AbstractC2922u abstractC2922u, InterfaceC1721r0 interfaceC1721r0) {
        this.f59562a = abstractC2922u;
        this.f59563b = interfaceC1721r0;
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(C c10) {
        this.f59563b.a(null);
    }

    @Override // p178i6.m
    public final void start() {
        this.f59562a.a(this);
    }

    @Override // p178i6.m
    public final void u() {
        this.f59562a.d(this);
    }
}
