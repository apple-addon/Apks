package p033b9;

/* JADX INFO: renamed from: b9.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3111z implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p033b9.AbstractC3109x f35588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.W4 f35589b;

    public C3111z(p033b9.AbstractC3109x r1, p446w0.W4 r2) {
            r0 = this;
            r0.<init>()
            r0.f35588a = r1
            r0.f35589b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r15, p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
            r14 = this;
            r0 = r15
            S.A r0 = (S.A) r0
            r11 = r16
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            r1 = r17
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r2 = "$this$PreferenceCard"
            kotlin.jvm.internal.l.g(r0, r2)
            r0 = r1 & 17
            r1 = 16
            if (r0 != r1) goto L25
            boolean r0 = r11.j()
            if (r0 != 0) goto L21
            goto L25
        L21:
            r11.I()
            goto L86
        L25:
            r0 = 2132019991(0x7f140b17, float:1.9678333E38)
            java.lang.String r2 = O1.q.s(r11, r0)
            b9.x r0 = r14.f35588a
            z0.C0 r1 = r0.f35579g
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L3b
            r1 = 1
        L39:
            r4 = r1
            goto L3d
        L3b:
            r1 = 0
            goto L39
        L3d:
            z0.C0 r1 = r0.f35579g
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r3 = 616357121(0x24bcdd01, float:8.19064E-17)
            r11.P(r3)
            if (r1 != 0) goto L50
            r14 = 0
        L4e:
            r8 = r14
            goto L76
        L50:
            r1 = -2112916168(0xffffffff820f7538, float:-1.0539621E-37)
            r11.P(r1)
            boolean r1 = r11.O(r0)
            java.lang.Object r3 = r11.A()
            if (r1 != 0) goto L64
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r1) goto L6f
        L64:
            b9.y r3 = new b9.y
            w0.W4 r14 = r14.f35589b
            r1 = 0
            r3.<init>(r0, r1, r14)
            r11.t(r3)
        L6f:
            r14 = r3
            oi.a r14 = (p308oi.a) r14
            r11.J()
            goto L4e
        L76:
            r11.J()
            r12 = 0
            r13 = 885(0x375, float:1.24E-42)
            r1 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            Sb.S4.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L86:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
