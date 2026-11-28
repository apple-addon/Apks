package Re;

import java.util.EnumMap;

/* JADX INFO: renamed from: Re.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1936k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap<C2007y1.a, EnumC1951n> f17913a;

    public C1936k() {
        this.f17913a = new EnumMap<>(C2007y1.a.class);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public final void a(C2007y1.a aVar, int i10) {
        EnumC1951n enumC1951n = EnumC1951n.UNSET;
        if (i10 == -30) {
            enumC1951n = EnumC1951n.TCF;
        } else if (i10 == -20) {
            enumC1951n = EnumC1951n.API;
        } else if (i10 == -10) {
            enumC1951n = EnumC1951n.MANIFEST;
        } else if (i10 == 0) {
            enumC1951n = EnumC1951n.API;
        } else if (i10 == 30) {
            enumC1951n = EnumC1951n.INITIALIZATION;
        }
        this.f17913a.put(aVar, enumC1951n);
    }

    public final void b(C2007y1.a aVar, EnumC1951n enumC1951n) {
        this.f17913a.put(aVar, enumC1951n);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (C2007y1.a aVar : C2007y1.a.values()) {
            EnumC1951n enumC1951n = this.f17913a.get(aVar);
            if (enumC1951n == null) {
                enumC1951n = EnumC1951n.UNSET;
            }
            sb2.append(enumC1951n.zzl);
        }
        return sb2.toString();
    }

    public C1936k(EnumMap<C2007y1.a, EnumC1951n> enumMap) {
        EnumMap<C2007y1.a, EnumC1951n> enumMap2 = new EnumMap<>(C2007y1.a.class);
        this.f17913a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
