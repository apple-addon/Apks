package androidx.lifecycle;

import java.util.HashMap;

/* JADX INFO: renamed from: androidx.lifecycle.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2907e implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2918p[] f31549a;

    public C2907e(InterfaceC2918p[] interfaceC2918pArr) {
        this.f31549a = interfaceC2918pArr;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        new HashMap();
        InterfaceC2918p[] interfaceC2918pArr = this.f31549a;
        for (InterfaceC2918p interfaceC2918p : interfaceC2918pArr) {
            interfaceC2918p.a();
        }
        for (InterfaceC2918p interfaceC2918p2 : interfaceC2918pArr) {
            interfaceC2918p2.a();
        }
    }
}
