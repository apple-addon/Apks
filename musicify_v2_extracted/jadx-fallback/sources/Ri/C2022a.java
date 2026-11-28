package Ri;

/* JADX INFO: renamed from: Ri.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2022a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ri.C2023b f18366a;

    public C2022a(Ri.C2023b r1) {
            r0 = this;
            r0.<init>()
            r0.f18366a = r1
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            Ui.q r5 = (Ui.q) r5
            java.lang.String r0 = "m"
            kotlin.jvm.internal.l.g(r5, r0)
            Ri.b r4 = r4.f18366a
            oi.l<Ui.p, java.lang.Boolean> r4 = r4.f18368b
            java.lang.Object r4 = r4.invoke(r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r0 = 0
            if (r4 == 0) goto Laa
            Ki.t r4 = r5.i()
            java.lang.Class<?> r4 = r4.f11260a
            boolean r4 = r4.isInterface()
            r1 = 1
            if (r4 == 0) goto La6
            dj.f r4 = r5.getName()
            java.lang.String r4 = r4.e()
            int r2 = r4.hashCode()
            r3 = -1776922004(0xffffffff9616526c, float:-1.2142911E-25)
            if (r2 == r3) goto L90
            r3 = -1295482945(0xffffffffb2c87fbf, float:-2.3341157E-8)
            if (r2 == r3) goto L4a
            r3 = 147696667(0x8cdac1b, float:1.23784505E-33)
            if (r2 == r3) goto L41
            goto L8e
        L41:
            java.lang.String r2 = "hashCode"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L98
            goto L8e
        L4a:
            java.lang.String r2 = "equals"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L53
            goto L8e
        L53:
            java.util.List r4 = r5.g()
            java.lang.Object r4 = p042bi.v.B0(r4)
            Ui.z r4 = (Ui.z) r4
            r5 = 0
            if (r4 == 0) goto L65
            Ui.w r4 = r4.getType()
            goto L66
        L65:
            r4 = r5
        L66:
            boolean r2 = r4 instanceof Ui.j
            if (r2 == 0) goto L6d
            r5 = r4
            Ui.j r5 = (Ui.j) r5
        L6d:
            if (r5 != 0) goto L70
            goto L8e
        L70:
            Ui.i r4 = r5.a()
            boolean r5 = r4 instanceof Ui.g
            if (r5 == 0) goto L8e
            Ui.g r4 = (Ui.g) r4
            dj.c r4 = r4.c()
            if (r4 == 0) goto L8e
            dj.d r4 = r4.f56897a
            java.lang.String r4 = r4.f56900a
            java.lang.String r5 = "java.lang.Object"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L8e
            r4 = r1
            goto La2
        L8e:
            r4 = r0
            goto La2
        L90:
            java.lang.String r2 = "toString"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L8e
        L98:
            java.util.List r4 = r5.g()
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            boolean r4 = r4.isEmpty()
        La2:
            if (r4 == 0) goto La6
            r4 = r1
            goto La7
        La6:
            r4 = r0
        La7:
            if (r4 != 0) goto Laa
            r0 = r1
        Laa:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
    }
}
