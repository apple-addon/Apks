package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f35005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b3.g.b f35006e;

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f35005d
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f35005d = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableLazyVerticalGridList(modifier="
            r0.<init>(r1)
            X2.s r1 = r2.f35005d
            r0.append(r1)
            java.lang.String r1 = ", horizontalAlignment="
            r0.append(r1)
            r1 = 0
            java.lang.String r1 = p135g3.C4987a.C0691a.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", numColumn="
            r0.append(r1)
            b3.g$b r1 = r2.f35006e
            r0.append(r1)
            java.lang.String r1 = ", activityOptions=null, children=[\n"
            r0.append(r1)
            java.lang.String r2 = r2.d()
            r0.append(r2)
            java.lang.String r2 = "\n])"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
