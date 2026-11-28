package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18334b;

    public /* synthetic */ J(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18333a = r2
            r0.f18334b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f18334b
            int r2 = r2.f18333a
            switch(r2) {
                case 0: goto L1c;
                default: goto L7;
            }
        L7:
            Vi.Z$a$a r3 = (Vi.Z.a.C0253a) r3
            java.lang.String r2 = "$this$function"
            kotlin.jvm.internal.l.g(r3, r2)
            Vi.h r2 = Vi.Q.f24269b
            Vi.h[] r2 = new Vi.C2611h[]{r2}
            java.lang.String r0 = (java.lang.String) r0
            r3.b(r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1c:
            dj.f r3 = (p087dj.f) r3
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r3, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            Ri.L r0 = (Ri.L) r0
            tj.h<dj.f, Ei.U> r1 = r0.f18342g
            java.lang.Object r1 = r1.invoke(r3)
            B3.h.e(r2, r1)
            r0.n(r3, r2)
            Ei.k r3 = r0.q()
            int r1 = p151gj.h.f58874a
            Ei.f r1 = Ei.EnumC1073f.ANNOTATION_CLASS
            boolean r3 = p151gj.h.n(r3, r1)
            if (r3 == 0) goto L49
            java.util.List r2 = p042bi.v.M0(r2)
            goto L57
        L49:
            Qi.i r3 = r0.f18337b
            Qi.c r0 = r3.f15907a
            Vi.Y r0 = r0.f15890r
            java.util.ArrayList r2 = r0.c(r3, r2)
            java.util.List r2 = p042bi.v.M0(r2)
        L57:
            return r2
    }
}
