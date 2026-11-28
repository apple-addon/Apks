package p371Re;

import java.util.EnumMap;

/* JADX INFO: renamed from: Re.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5302k {

    /* JADX INFO: renamed from: a */
    public final EnumMap<C5387y1.a, EnumC5320n> f18145a;

    public C5302k() {
        this.f18145a = new EnumMap<>(C5387y1.a.class);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    /* JADX INFO: renamed from: a */
    public final void m7785a(C5387y1.a aVar, int i10) {
        EnumC5320n enumC5320n = EnumC5320n.UNSET;
        if (i10 == -30) {
            enumC5320n = EnumC5320n.TCF;
        } else if (i10 == -20) {
            enumC5320n = EnumC5320n.API;
        } else if (i10 == -10) {
            enumC5320n = EnumC5320n.MANIFEST;
        } else if (i10 == 0) {
            enumC5320n = EnumC5320n.API;
        } else if (i10 == 30) {
            enumC5320n = EnumC5320n.INITIALIZATION;
        }
        this.f18145a.put(aVar, enumC5320n);
    }

    /* JADX INFO: renamed from: b */
    public final void m7786b(C5387y1.a aVar, EnumC5320n enumC5320n) {
        this.f18145a.put(aVar, enumC5320n);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (C5387y1.a aVar : C5387y1.a.values()) {
            EnumC5320n enumC5320n = this.f18145a.get(aVar);
            if (enumC5320n == null) {
                enumC5320n = EnumC5320n.UNSET;
            }
            sb2.append(enumC5320n.zzl);
        }
        return sb2.toString();
    }

    public C5302k(EnumMap<C5387y1.a, EnumC5320n> enumMap) {
        EnumMap<C5387y1.a, EnumC5320n> enumMap2 = new EnumMap<>(C5387y1.a.class);
        this.f18145a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
