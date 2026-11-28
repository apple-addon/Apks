package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.protobuf.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17960P0 extends AbstractC17952L0<C17954M0, C17954M0.a> {
    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: a */
    public final void mo23292a(int i10, int i11, Object obj) {
        C17954M0.a aVar = (C17954M0.a) obj;
        int i12 = C17954M0.b.f57260f;
        C17954M0.b.a aVar2 = new C17954M0.b.a();
        C17954M0.b bVar = aVar2.f57266a;
        if (bVar.f57262b == null) {
            bVar.f57262b = new ArrayList();
        }
        aVar2.f57266a.f57262b.add(Integer.valueOf(i11));
        aVar.m23317c(i10, aVar2.m23326c());
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: b */
    public final void mo23293b(int i10, long j10, Object obj) {
        C17954M0.a aVar = (C17954M0.a) obj;
        int i11 = C17954M0.b.f57260f;
        C17954M0.b.a aVar2 = new C17954M0.b.a();
        C17954M0.b bVar = aVar2.f57266a;
        if (bVar.f57263c == null) {
            bVar.f57263c = new ArrayList();
        }
        aVar2.f57266a.f57263c.add(Long.valueOf(j10));
        aVar.m23317c(i10, aVar2.m23326c());
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: c */
    public final void mo23294c(C17954M0.a aVar, int i10, C17954M0 c17954m0) {
        C17954M0.a aVar2 = aVar;
        C17954M0 c17954m1 = c17954m0;
        int i11 = C17954M0.b.f57260f;
        C17954M0.b.a aVar3 = new C17954M0.b.a();
        C17954M0.b bVar = aVar3.f57266a;
        if (bVar.f57265e == null) {
            bVar.f57265e = new ArrayList();
        }
        aVar3.f57266a.f57265e.add(c17954m1);
        aVar2.m23317c(i10, aVar3.m23326c());
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: d */
    public final void mo23295d(C17954M0.a aVar, int i10, AbstractC17989h abstractC17989h) {
        int i11 = C17954M0.b.f57260f;
        C17954M0.b.a aVar2 = new C17954M0.b.a();
        aVar2.m23324a(abstractC17989h);
        aVar.m23317c(i10, aVar2.m23326c());
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: e */
    public final void mo23296e(int i10, long j10, Object obj) {
        int i11 = C17954M0.b.f57260f;
        C17954M0.b.a aVar = new C17954M0.b.a();
        aVar.m23325b(j10);
        ((C17954M0.a) obj).m23317c(i10, aVar.m23326c());
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: f */
    public final C17954M0.a mo23297f(Object obj) {
        C17954M0 c17954m0 = ((AbstractC17945I) obj).unknownFields;
        c17954m0.getClass();
        C17954M0.a aVar = new C17954M0.a();
        aVar.m23320g(c17954m0);
        return aVar;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: g */
    public final C17954M0 mo23298g(Object obj) {
        return ((AbstractC17945I) obj).unknownFields;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: h */
    public final int mo23299h(C17954M0 c17954m0) {
        return c17954m0.getSerializedSize();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: i */
    public final int mo23300i(C17954M0 c17954m0) {
        return c17954m0.m23312a();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: k */
    public final C17954M0 mo23302k(C17954M0 c17954m0, C17954M0 c17954m1) {
        C17954M0 c17954m2 = c17954m0;
        c17954m2.getClass();
        C17954M0.a aVar = new C17954M0.a();
        aVar.m23320g(c17954m2);
        aVar.m23320g(c17954m1);
        return aVar.build();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: m */
    public final C17954M0.a mo23304m() {
        C17954M0 c17954m0 = C17954M0.f57256b;
        return new C17954M0.a();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: n */
    public final void mo23305n(Object obj, C17954M0.a aVar) {
        ((AbstractC17945I) obj).unknownFields = aVar.build();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: o */
    public final void mo23306o(Object obj, C17954M0 c17954m0) {
        ((AbstractC17945I) obj).unknownFields = c17954m0;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: p */
    public final boolean mo23307p(InterfaceC18024y0 interfaceC18024y0) {
        interfaceC18024y0.mo23527N();
        return false;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: q */
    public final C17954M0 mo23308q(C17954M0.a aVar) {
        return aVar.build();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: r */
    public final void mo23309r(C17954M0 c17954m0, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        C17954M0 c17954m1 = c17954m0;
        c17954m1.getClass();
        ((C17997l) interfaceC17969U0).getClass();
        InterfaceC17969U0.a aVar = InterfaceC17969U0.a.ASCENDING;
        InterfaceC17969U0.a aVar2 = InterfaceC17969U0.a.DESCENDING;
        TreeMap<Integer, C17954M0.b> treeMap = c17954m1.f57258a;
        if (aVar == aVar2) {
            for (Map.Entry<Integer, C17954M0.b> entry : treeMap.descendingMap().entrySet()) {
                C17954M0.b.m23322a(entry.getValue(), entry.getKey().intValue(), interfaceC17969U0);
            }
            return;
        }
        for (Map.Entry<Integer, C17954M0.b> entry2 : treeMap.entrySet()) {
            C17954M0.b.m23322a(entry2.getValue(), entry2.getKey().intValue(), interfaceC17969U0);
        }
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: s */
    public final void mo23310s(C17954M0 c17954m0, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        c17954m0.m23314c(interfaceC17969U0);
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: j */
    public final void mo23301j(Object obj) {
    }
}
