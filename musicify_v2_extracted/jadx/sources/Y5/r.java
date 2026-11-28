package Y5;

import V0.B;
import com.google.android.exoplayer2.C;
import p252m1.InterfaceC5453k;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final void a(Object obj, O0.i iVar, Z0.c cVar, Z0.c cVar2, p308oi.l lVar, InterfaceC5453k interfaceC5453k, B b10, int i10, InterfaceC6988n interfaceC6988n, int i11, int i12, int i13) {
        interfaceC6988n.z(1693837359);
        Z0.c cVar3 = (i13 & 8) != 0 ? null : cVar;
        Z0.c cVar4 = (i13 & 16) != 0 ? null : cVar2;
        p308oi.l lVar2 = (i13 & 256) != 0 ? null : lVar;
        O0.e eVar = O0.c.a.f14343e;
        InterfaceC5453k interfaceC5453k2 = (i13 & 1024) != 0 ? InterfaceC5453k.a.f64980b : interfaceC5453k;
        B b11 = (i13 & 4096) != 0 ? null : b10;
        int i14 = (i13 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? 1 : i10;
        n.a aVar = n.f26778a;
        X5.g gVarA = p.a(q.f26780a, interfaceC6988n);
        int i15 = i11 << 3;
        int i16 = (i11 & 112) | 2392584 | (i15 & 7168) | (i15 & 29360128) | (i15 & 234881024) | (i15 & 1879048192);
        int i17 = i12 << 3;
        int i18 = (i17 & 3670016) | ((i11 >> 27) & 14) | (i17 & 112) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (i17 & 458752);
        interfaceC6988n.z(-1481548872);
        g gVar = new g(obj, aVar, gVarA);
        p198j6.d dVar = w.f26788b;
        p308oi.l vVar = (cVar3 == null && cVar4 == null && cVar4 == null) ? b.f26711W : new v(cVar3, cVar4, cVar4);
        int i19 = i18 << 15;
        a.a(gVar, null, iVar, vVar, lVar2 != null ? new u(lVar2) : null, eVar, interfaceC5453k2, 1.0f, b11, i14, true, interfaceC6988n, (i16 & 112) | ((i16 >> 3) & 896) | (i19 & 458752) | (i19 & 3670016) | (i19 & 29360128) | (i19 & 234881024) | (i19 & 1879048192), (i18 >> 15) & 14);
        interfaceC6988n.N();
        interfaceC6988n.N();
    }

    public static final void b(Object obj, String str, O0.i iVar, InterfaceC5453k interfaceC5453k, V0.r rVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        interfaceC6988n.z(1451072229);
        if ((i11 & 4) != 0) {
            iVar = O0.i.a.f14365a;
        }
        O0.i iVar2 = iVar;
        b.a aVar = b.f26711W;
        if ((i11 & 64) != 0) {
            interfaceC5453k = InterfaceC5453k.a.f64980b;
        }
        InterfaceC5453k interfaceC5453k2 = interfaceC5453k;
        int i12 = i10 << 3;
        a.b(obj, str, p.a(q.f26780a, interfaceC6988n), iVar2, aVar, null, interfaceC5453k2, (i11 & 256) != 0 ? null : rVar, interfaceC6988n, (i10 & 112) | 520 | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (29360128 & i12) | (234881024 & i12) | (i12 & 1879048192), (i10 >> 27) & 14, 0);
        interfaceC6988n.N();
    }
}
