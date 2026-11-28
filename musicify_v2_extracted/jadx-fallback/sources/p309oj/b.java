package p309oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Aj.C implements p309oj.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hi.AbstractC1220t f67425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p087dj.f f67426d;

    public b(Ei.InterfaceC1068a r2, p426uj.AbstractC6333z r3, p087dj.f r4, p309oj.f r5) {
            r1 = this;
            java.lang.String r0 = "receiverType"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r3, r5)
            Hi.t r2 = (Hi.AbstractC1220t) r2
            r1.f67425c = r2
            r1.f67426d = r4
            return
    }

    @Override // p309oj.e
    public final p087dj.f a() {
            r0 = this;
            dj.f r0 = r0.f67426d
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cxt { "
            r0.<init>(r1)
            Hi.t r2 = r2.f67425c
            r0.append(r2)
            java.lang.String r2 = " }"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
