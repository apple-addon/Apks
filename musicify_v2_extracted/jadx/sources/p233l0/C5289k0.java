package p233l0;

import E1.C1054m;
import E1.InterfaceC1051j;

/* JADX INFO: renamed from: l0.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5289k0 implements InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1051j[] f63309a;

    public C5289k0(InterfaceC1051j[] interfaceC1051jArr) {
        this.f63309a = interfaceC1051jArr;
    }

    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        for (InterfaceC1051j interfaceC1051j : this.f63309a) {
            interfaceC1051j.a(c1054m);
        }
    }
}
