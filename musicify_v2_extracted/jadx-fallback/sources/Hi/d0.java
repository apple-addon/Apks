package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6488b;

    public /* synthetic */ d0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6487a = r2
            r0.f6488b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f6487a
            switch(r0) {
                case 0: goto L52;
                case 1: goto L46;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f6488b
            yi.y$a r3 = (p503yi.C6951y.a) r3
            Ei.e r3 = r3.b()
            java.util.Collection r3 = r3.z()
            java.lang.String r0 = "getSealedSubclasses(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L21:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L45
            java.lang.Object r1 = r3.next()
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Class r1 = p503yi.p0.k(r1)
            if (r1 == 0) goto L3e
            yi.y r2 = new yi.y
            r2.<init>(r1)
            goto L3f
        L3e:
            r2 = 0
        L3f:
            if (r2 == 0) goto L21
            r0.add(r2)
            goto L21
        L45:
            return r0
        L46:
            nj.d r0 = p288nj.d.f66111o
            r1 = 0
            java.lang.Object r3 = r3.f6488b
            Ri.L r3 = (Ri.L) r3
            java.util.Set r3 = r3.h(r0, r1)
            return r3
        L52:
            java.lang.Object r3 = r3.f6488b
            Hi.e0$a r3 = (Hi.e0.a) r3
            ai.t r3 = r3.f6494x
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            return r3
    }
}
