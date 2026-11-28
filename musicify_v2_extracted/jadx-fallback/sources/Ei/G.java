package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3404b;

    public /* synthetic */ G(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3403a = r2
            r0.f3404b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            int r0 = r8.f3403a
            switch(r0) {
                case 0: goto L8e;
                case 1: goto L5f;
                case 2: goto L43;
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r9 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r9
            java.lang.String r0 = "receivedMsg"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.Object r8 = r8.f3404b
            Nj.l r8 = (Nj.C1709l) r8
            r8.resumeWith(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L16:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Object r8 = r8.f3404b
            qj.N r8 = (p348qj.N) r8
            qj.n r8 = r8.f74411a
            aj.c r0 = r8.f74462b
            dj.b r9 = p348qj.F.a(r0, r9)
            boolean r0 = r9.f56895c
            if (r0 == 0) goto L2d
            goto L41
        L2d:
            qj.l r8 = r8.f74461a
            Ei.D r8 = r8.f74442b
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            Ei.h r8 = Ei.C1087u.b(r8, r9)
            boolean r9 = r8 instanceof Ei.f0
            if (r9 == 0) goto L41
            Ei.f0 r8 = (Ei.f0) r8
            goto L42
        L41:
            r8 = 0
        L42:
            return r8
        L43:
            Vi.Z$a$a r9 = (Vi.Z.a.C0253a) r9
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r9, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0, r0}
            java.lang.Object r8 = r8.f3404b
            java.lang.String r8 = (java.lang.String) r8
            r9.a(r8, r0)
            lj.c r8 = p249lj.c.BOOLEAN
            r9.c(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L5f:
            uj.o0 r9 = (p426uj.o0) r9
            kotlin.jvm.internal.l.d(r9)
            boolean r0 = p133g1.c.l(r9)
            if (r0 != 0) goto L88
            uj.Y r9 = r9.n0()
            Ei.h r9 = r9.d()
            boolean r0 = r9 instanceof Ei.g0
            if (r0 == 0) goto L88
            Ei.g0 r9 = (Ei.g0) r9
            Ei.k r9 = r9.d()
            java.lang.Object r8 = r8.f3404b
            Hi.j r8 = (Hi.AbstractC1211j) r8
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 != 0) goto L88
            r8 = 1
            goto L89
        L88:
            r8 = 0
        L89:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L8e:
            Ei.H$a r9 = (Ei.H.a) r9
            java.lang.String r0 = "<destruct>"
            kotlin.jvm.internal.l.g(r9, r0)
            dj.b r0 = r9.f3409a
            boolean r1 = r0.f56895c
            if (r1 != 0) goto Le2
            dj.b r1 = r0.e()
            java.util.List<java.lang.Integer> r9 = r9.f3410b
            java.lang.Object r8 = r8.f3404b
            Ei.H r8 = (Ei.H) r8
            if (r1 == 0) goto Lb5
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 1
            java.util.List r2 = p042bi.v.V(r2, r3)
            Ei.e r1 = r8.a(r1, r2)
        Lb3:
            r4 = r1
            goto Lc2
        Lb5:
            tj.g<dj.c, Ei.I> r1 = r8.f3407c
            tj.c$k r1 = (tj.c.k) r1
            dj.c r2 = r0.f56893a
            java.lang.Object r1 = r1.invoke(r2)
            Ei.g r1 = (Ei.InterfaceC1074g) r1
            goto Lb3
        Lc2:
            boolean r6 = r0.g()
            Ei.H$b r2 = new Ei.H$b
            tj.c r3 = r8.f3405a
            dj.f r5 = r0.f()
            java.lang.Object r8 = p042bi.v.d0(r9)
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 == 0) goto Ldc
            int r8 = r8.intValue()
        Lda:
            r7 = r8
            goto Lde
        Ldc:
            r8 = 0
            goto Lda
        Lde:
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        Le2:
            java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "Unresolved local class: "
            r9.<init>(r1)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
    }
}
