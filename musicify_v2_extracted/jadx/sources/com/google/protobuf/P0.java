package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class P0 extends L0<M0, M0.a> {
    @Override // com.google.protobuf.L0
    public final void a(int i10, int i11, Object obj) {
        M0.a aVar = (M0.a) obj;
        int i12 = M0.b.f55782f;
        M0.b.a aVar2 = new M0.b.a();
        M0.b bVar = aVar2.f55788a;
        if (bVar.f55784b == null) {
            bVar.f55784b = new ArrayList();
        }
        aVar2.f55788a.f55784b.add(Integer.valueOf(i11));
        aVar.c(i10, aVar2.c());
    }

    @Override // com.google.protobuf.L0
    public final void b(int i10, long j10, Object obj) {
        M0.a aVar = (M0.a) obj;
        int i11 = M0.b.f55782f;
        M0.b.a aVar2 = new M0.b.a();
        M0.b bVar = aVar2.f55788a;
        if (bVar.f55785c == null) {
            bVar.f55785c = new ArrayList();
        }
        aVar2.f55788a.f55785c.add(Long.valueOf(j10));
        aVar.c(i10, aVar2.c());
    }

    @Override // com.google.protobuf.L0
    public final void c(M0.a aVar, int i10, M0 m10) {
        M0.a aVar2 = aVar;
        M0 m11 = m10;
        int i11 = M0.b.f55782f;
        M0.b.a aVar3 = new M0.b.a();
        M0.b bVar = aVar3.f55788a;
        if (bVar.f55787e == null) {
            bVar.f55787e = new ArrayList();
        }
        aVar3.f55788a.f55787e.add(m11);
        aVar2.c(i10, aVar3.c());
    }

    @Override // com.google.protobuf.L0
    public final void d(M0.a aVar, int i10, AbstractC4890h abstractC4890h) {
        int i11 = M0.b.f55782f;
        M0.b.a aVar2 = new M0.b.a();
        aVar2.a(abstractC4890h);
        aVar.c(i10, aVar2.c());
    }

    @Override // com.google.protobuf.L0
    public final void e(int i10, long j10, Object obj) {
        int i11 = M0.b.f55782f;
        M0.b.a aVar = new M0.b.a();
        aVar.b(j10);
        ((M0.a) obj).c(i10, aVar.c());
    }

    @Override // com.google.protobuf.L0
    public final M0.a f(Object obj) {
        M0 m10 = ((I) obj).unknownFields;
        m10.getClass();
        M0.a aVar = new M0.a();
        aVar.g(m10);
        return aVar;
    }

    @Override // com.google.protobuf.L0
    public final M0 g(Object obj) {
        return ((I) obj).unknownFields;
    }

    @Override // com.google.protobuf.L0
    public final int h(M0 m10) {
        return m10.getSerializedSize();
    }

    @Override // com.google.protobuf.L0
    public final int i(M0 m10) {
        return m10.a();
    }

    @Override // com.google.protobuf.L0
    public final M0 k(M0 m10, M0 m11) {
        M0 m12 = m10;
        m12.getClass();
        M0.a aVar = new M0.a();
        aVar.g(m12);
        aVar.g(m11);
        return aVar.build();
    }

    @Override // com.google.protobuf.L0
    public final M0.a m() {
        M0 m10 = M0.f55778b;
        return new M0.a();
    }

    @Override // com.google.protobuf.L0
    public final void n(Object obj, M0.a aVar) {
        ((I) obj).unknownFields = aVar.build();
    }

    @Override // com.google.protobuf.L0
    public final void o(Object obj, M0 m10) {
        ((I) obj).unknownFields = m10;
    }

    @Override // com.google.protobuf.L0
    public final boolean p(y0 y0Var) {
        y0Var.N();
        return false;
    }

    @Override // com.google.protobuf.L0
    public final M0 q(M0.a aVar) {
        return aVar.build();
    }

    @Override // com.google.protobuf.L0
    public final void r(M0 m10, U0 u9) throws IOException {
        M0 m11 = m10;
        m11.getClass();
        ((C4898l) u9).getClass();
        U0.a aVar = U0.a.ASCENDING;
        U0.a aVar2 = U0.a.DESCENDING;
        TreeMap<Integer, M0.b> treeMap = m11.f55780a;
        if (aVar == aVar2) {
            for (Map.Entry<Integer, M0.b> entry : treeMap.descendingMap().entrySet()) {
                M0.b.a(entry.getValue(), entry.getKey().intValue(), u9);
            }
            return;
        }
        for (Map.Entry<Integer, M0.b> entry2 : treeMap.entrySet()) {
            M0.b.a(entry2.getValue(), entry2.getKey().intValue(), u9);
        }
    }

    @Override // com.google.protobuf.L0
    public final void s(M0 m10, U0 u9) throws IOException {
        m10.c(u9);
    }

    @Override // com.google.protobuf.L0
    public final void j(Object obj) {
    }
}
