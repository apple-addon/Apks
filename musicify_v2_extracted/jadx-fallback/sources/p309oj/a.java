package p309oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Aj.C implements p309oj.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.InterfaceC1072e f67423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p087dj.f f67424d;

    public a(Ei.InterfaceC1072e r2, p426uj.AbstractC6333z r3, p087dj.f r4) {
            r1 = this;
            java.lang.String r0 = "receiverType"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1.<init>(r3, r0)
            r1.f67423c = r2
            r1.f67424d = r4
            return
    }

    @Override // p309oj.e
    public final p087dj.f a() {
            r0 = this;
            dj.f r0 = r0.f67424d
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            uj.z r1 = r2.getType()
            r0.append(r1)
            java.lang.String r1 = ": Ctx { "
            r0.append(r1)
            Ei.e r2 = r2.f67423c
            r0.append(r2)
            java.lang.String r2 = " }"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
