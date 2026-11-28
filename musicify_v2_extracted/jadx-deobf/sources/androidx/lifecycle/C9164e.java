package androidx.lifecycle;

import java.util.HashMap;

/* JADX INFO: renamed from: androidx.lifecycle.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9164e implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9182p[] f32014a;

    public C9164e(InterfaceC9182p[] interfaceC9182pArr) {
        this.f32014a = interfaceC9182pArr;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        new HashMap();
        InterfaceC9182p[] interfaceC9182pArr = this.f32014a;
        for (InterfaceC9182p interfaceC9182p : interfaceC9182pArr) {
            interfaceC9182p.m12820a();
        }
        for (InterfaceC9182p interfaceC9182p2 : interfaceC9182pArr) {
            interfaceC9182p2.m12820a();
        }
    }
}
