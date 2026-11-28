package p807p0;

import p089E1.C0953M;
import p294O0.InterfaceC4274c;
import p295O1.C4296j;
import p295O1.C4297k;
import p295O1.EnumC4300n;
import p379S1.InterfaceC5694S;

/* JADX INFO: renamed from: p0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21352p implements InterfaceC5694S {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4274c f69333a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21356r f69334b;

    /* JADX INFO: renamed from: c */
    public long f69335c = 0;

    public C21352p(InterfaceC4274c interfaceC4274c, InterfaceC21356r interfaceC21356r) {
        this.f69333a = interfaceC4274c;
        this.f69334b = interfaceC21356r;
    }

    @Override // p379S1.InterfaceC5694S
    /* JADX INFO: renamed from: a */
    public final long mo1292a(C4297k c4297k, long j10, EnumC4300n enumC4300n, long j11) {
        long jMo13967a = this.f69334b.mo13967a();
        if ((9223372034707292159L & jMo13967a) == 9205357640488583168L) {
            jMo13967a = this.f69335c;
        }
        this.f69335c = jMo13967a;
        return C4296j.m6484d(C4296j.m6484d(c4297k.m6488c(), C0953M.m1678s(jMo13967a)), this.f69333a.mo6428a(j11, 0L, enumC4300n));
    }
}
