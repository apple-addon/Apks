package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p348qj.InterfaceC6246i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p021aj.d f74388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zi.a f74389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vi.C2621s f74390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f74391d;

    public G(Yi.l r2, p021aj.d r3, Zi.a r4, Vi.C2621s r5) {
            r1 = this;
            java.lang.String r0 = "metadataVersion"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f74388a = r3
            r1.f74389b = r4
            r1.f74390c = r5
            java.util.List<Yi.b> r2 = r2.f27216g
            java.lang.String r3 = "getClass_List(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 10
            int r3 = p042bi.p.A(r2, r3)
            int r3 = p042bi.G.n(r3)
            r4 = 16
            if (r3 >= r4) goto L26
            r3 = r4
        L26:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L2f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r2.next()
            r5 = r3
            Yi.b r5 = (Yi.b) r5
            aj.d r0 = r1.f74388a
            int r5 = r5.f27056e
            dj.b r5 = p348qj.F.a(r0, r5)
            r4.put(r5, r3)
            goto L2f
        L48:
            r1.f74391d = r4
            return
    }

    @Override // p348qj.InterfaceC6246i
    public final p348qj.C6245h a(p087dj.b r4) {
            r3 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.LinkedHashMap r0 = r3.f74391d
            java.lang.Object r0 = r0.get(r4)
            Yi.b r0 = (Yi.b) r0
            if (r0 != 0) goto L11
            r3 = 0
            return r3
        L11:
            qj.h r1 = new qj.h
            Vi.s r2 = r3.f74390c
            r2.invoke(r4)
            Ei.b0$a r4 = Ei.b0.f3431a
            aj.d r2 = r3.f74388a
            Zi.a r3 = r3.f74389b
            r1.<init>(r2, r0, r3, r4)
            return r1
    }
}
