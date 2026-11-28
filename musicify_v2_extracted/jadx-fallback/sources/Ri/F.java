package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18328b;

    public F(Ei.InterfaceC1072e r1, Si.g r2, p426uj.H r3, Si.a r4) {
            r0 = this;
            r2 = 1
            r0.f18327a = r2
            r0.<init>()
            r0.f18328b = r1
            return
    }

    public /* synthetic */ F(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18327a = r2
            r0.f18328b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            java.lang.Object r1 = r4.f18328b
            int r4 = r4.f18327a
            switch(r4) {
                case 0: goto L52;
                case 1: goto L3e;
                case 2: goto L1d;
                default: goto L8;
            }
        L8:
            com.apple.android.music.ui.modal.O0 r5 = (com.apple.android.music.ui.modal.O0) r5
            java.lang.String r4 = "submenuActions"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            r4 = 1
            Yb.f.dismissModalBottomSheet$default(r1, r0, r4, r0)
            int r4 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            r1.showModalBottomSheet(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1d:
            Vi.Z$a$a r5 = (Vi.Z.a.C0253a) r5
            java.lang.String r4 = "$this$function"
            kotlin.jvm.internal.l.g(r5, r4)
            Vi.h r4 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r4}
            java.lang.String r1 = (java.lang.String) r1
            r5.a(r1, r0)
            Vi.h[] r4 = new Vi.C2611h[]{r4}
            r5.a(r1, r4)
            lj.c r4 = p249lj.c.BOOLEAN
            r5.c(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3e:
            vj.g r5 = (vj.g) r5
            java.lang.String r4 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r5, r4)
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            dj.b r4 = p232kj.d.f(r1)
            if (r4 != 0) goto L4e
            goto L51
        L4e:
            r5.d(r4)
        L51:
            return r0
        L52:
            dj.f r5 = (p087dj.f) r5
            java.lang.String r4 = "name"
            kotlin.jvm.internal.l.g(r5, r4)
            Ri.L r1 = (Ri.L) r1
            Ri.v r4 = r1.f18338c
            if (r4 == 0) goto L6a
            tj.g<dj.f, java.util.Collection<Ei.a0>> r4 = r4.f18341f
            tj.c$k r4 = (tj.c.k) r4
            java.lang.Object r4 = r4.invoke(r5)
            java.util.Collection r4 = (java.util.Collection) r4
            goto La5
        L6a:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            tj.i<Ri.c> r0 = r1.f18340e
            java.lang.Object r0 = r0.invoke()
            Ri.c r0 = (Ri.InterfaceC2024c) r0
            java.util.Collection r0 = r0.e(r5)
            java.util.Iterator r0 = r0.iterator()
        L7f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto La2
            java.lang.Object r2 = r0.next()
            Ui.q r2 = (Ui.q) r2
            Pi.e r2 = r1.t(r2)
            boolean r3 = r1.r(r2)
            if (r3 == 0) goto L7f
            Qi.i r3 = r1.f18337b
            Qi.c r3 = r3.f15907a
            Oi.j$a r3 = r3.f15880g
            r3.getClass()
            r4.add(r2)
            goto L7f
        La2:
            r1.j(r5, r4)
        La5:
            return r4
    }
}
