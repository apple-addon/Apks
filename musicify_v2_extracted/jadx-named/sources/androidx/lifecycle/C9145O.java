package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.lifecycle.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C9145O implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9130B f31928a;

    /* JADX INFO: renamed from: b */
    public final C9162d.a f31929b;

    public C9145O(InterfaceC9130B interfaceC9130B) {
        this.f31928a = interfaceC9130B;
        C9162d c9162d = C9162d.f32002c;
        Class<?> cls = interfaceC9130B.getClass();
        C9162d.a aVar = (C9162d.a) c9162d.f32003a.get(cls);
        this.f31929b = aVar == null ? c9162d.m12810a(cls, null) : aVar;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        HashMap map = this.f31929b.f32005a;
        List list = (List) map.get(aVar);
        InterfaceC9130B interfaceC9130B = this.f31928a;
        C9162d.a.m12811a(list, interfaceC9131C, aVar, interfaceC9130B);
        C9162d.a.m12811a((List) map.get(AbstractC9187u.a.ON_ANY), interfaceC9131C, aVar, interfaceC9130B);
    }
}
