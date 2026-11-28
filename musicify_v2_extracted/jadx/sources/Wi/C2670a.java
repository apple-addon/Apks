package Wi;

import java.util.HashMap;

/* JADX INFO: renamed from: Wi.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2670a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f25082a;

    public C2670a(e eVar) {
        this.f25082a = eVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        u kotlinClass = (u) obj;
        kotlin.jvm.internal.l.g(kotlinClass, "kotlinClass");
        e eVar = this.f25082a;
        eVar.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        kotlinClass.c(new C2673d(eVar, map, kotlinClass, map2));
        return new i(map, map2, map3);
    }
}
