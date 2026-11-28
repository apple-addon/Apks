package p057cb;

/* JADX INFO: renamed from: cb.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3182q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f37107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37109d;

    public /* synthetic */ C3182q(p308oi.l r2, p308oi.p r3, java.lang.String r4) {
            r1 = this;
            r0 = 0
            r1.f37106a = r0
            r1.<init>()
            r1.f37107b = r2
            r1.f37108c = r3
            r1.f37109d = r4
            return
    }

    public /* synthetic */ C3182q(p308oi.l r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r1 = this;
            r0 = 1
            r1.f37106a = r0
            r1.<init>()
            r1.f37108c = r3
            r1.f37109d = r4
            r1.f37107b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f37106a
            java.lang.String r7 = (java.lang.String) r7
            switch(r0) {
                case 0: goto L22;
                default: goto L7;
            }
        L7:
            java.lang.String r0 = "newVal"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r0 = r6.f37108c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r7)
            java.lang.Object r0 = r6.f37109d
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r7)
            oi.l r6 = r6.f37107b
            r6.invoke(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L22:
            java.lang.String r0 = "newValue"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r7.length()
            r2 = 0
            r3 = r2
        L3d:
            if (r3 >= r1) goto L53
            char r4 = r7.charAt(r3)
            boolean r5 = java.lang.Character.isLetterOrDigit(r4)
            if (r5 != 0) goto L4d
            r5 = 95
            if (r4 != r5) goto L50
        L4d:
            r0.append(r4)
        L50:
            int r3 = r3 + 1
            goto L3d
        L53:
            java.lang.String r7 = r0.toString()
            r0 = 32
            java.lang.String r7 = Gj.B.q0(r0, r7)
            oi.l r0 = r6.f37107b
            r0.invoke(r7)
            java.lang.Object r0 = r6.f37109d
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            r1 = 1
            if (r0 <= 0) goto L6f
            r0 = r1
            goto L70
        L6f:
            r0 = r2
        L70:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            int r7 = r7.length()
            if (r7 <= 0) goto L7b
            r2 = r1
        L7b:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            java.lang.Object r6 = r6.f37108c
            oi.p r6 = (p308oi.p) r6
            r6.invoke(r0, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
