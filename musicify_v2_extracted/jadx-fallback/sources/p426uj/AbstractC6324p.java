package p426uj;

/* JADX INFO: renamed from: uj.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6324p extends p426uj.AbstractC6323o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.H f77072b;

    public AbstractC6324p(p426uj.H r1) {
            r0 = this;
            r0.<init>()
            r0.f77072b = r1
            return
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r2) {
            r1 = this;
            boolean r0 = r1.I0()
            if (r2 != r0) goto L7
            return r1
        L7:
            uj.H r0 = r1.f77072b
            uj.H r2 = r0.O0(r2)
            uj.W r1 = r1.U()
            uj.H r1 = r2.P0(r1)
            return r1
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.W r0 = r1.U()
            if (r2 == r0) goto L11
            uj.J r0 = new uj.J
            r0.<init>(r1, r2)
            return r0
        L11:
            return r1
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.H Q0() {
            r0 = this;
            uj.H r0 = r0.f77072b
            return r0
    }
}
