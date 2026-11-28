package p311p0;

/* JADX INFO: renamed from: p0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5642z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.E1 f67743a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p311p0.C5641y f67744b = null;

    static {
            Q7.f r0 = new Q7.f
            r1 = 5
            r0.<init>(r1)
            z0.E1 r1 = new z0.E1
            r1.<init>(r0)
            p311p0.C5642z.f67743a = r1
            p0.y r0 = new p0.y
            r0.<init>()
            p311p0.C5642z.f67744b = r0
            return
    }

    public static final void a(p068d0.a r9, android.content.Context r10, boolean r11, java.lang.CharSequence r12, p507z1.W r13, p311p0.InterfaceC5635s r14, p308oi.l<? super p068d0.a, kotlin.Unit> r15) {
            if (r12 == 0) goto Lb2
            if (r13 == 0) goto Lb2
            if (r14 == 0) goto Lb2
            boolean r0 = r14 instanceof p311p0.C5640x
            if (r0 != 0) goto Lc
            goto Lb2
        Lc:
            p0.x r14 = (p311p0.C5640x) r14
            Zj.c r0 = r14.f67737e
            boolean r1 = r0.f()
            r2 = 0
            if (r1 != 0) goto L18
            goto L3c
        L18:
            z0.C0 r1 = r14.f67739g
            java.lang.Object r1 = r1.getValue()
            p0.e0 r1 = (p311p0.e0) r1
            if (r1 == 0) goto L37
            long r3 = r1.f67594b
            long r5 = r13.f86329a
            boolean r3 = p507z1.W.c(r5, r3)
            if (r3 == 0) goto L37
            java.lang.CharSequence r3 = r1.f67593a
            boolean r3 = kotlin.jvm.internal.l.c(r12, r3)
            if (r3 == 0) goto L37
            android.view.textclassifier.TextClassification r1 = r1.f67595c
            goto L38
        L37:
            r1 = r2
        L38:
            r0.b(r2)
            r2 = r1
        L3c:
            if (r2 != 0) goto L42
            r15.invoke(r9)
            goto La8
        L42:
            java.util.List r0 = r2.getActions()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            java.lang.Object r14 = r14.f67740h
            r1 = 0
            if (r0 != 0) goto L5c
            e0.h r0 = new e0.h
            r0.<init>(r14, r2, r1)
            F.H<e0.b> r3 = r9.f56508a
            r3.g(r0)
            goto L83
        L5c:
            android.graphics.drawable.Drawable r0 = r2.getIcon()
            if (r0 != 0) goto L6c
            java.lang.CharSequence r0 = r2.getLabel()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L83
        L6c:
            android.content.Intent r0 = r2.getIntent()
            if (r0 != 0) goto L78
            android.view.View$OnClickListener r0 = r2.getOnClickListener()
            if (r0 == 0) goto L83
        L78:
            e0.h r0 = new e0.h
            r3 = -1
            r0.<init>(r14, r2, r3)
            F.H<e0.b> r3 = r9.f56508a
            r3.g(r0)
        L83:
            r15.invoke(r9)
            java.util.List r15 = r2.getActions()
            r0 = r15
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
        L91:
            if (r1 >= r0) goto La8
            java.lang.Object r3 = r15.get(r1)
            android.app.RemoteAction r3 = (android.app.RemoteAction) r3
            if (r1 <= 0) goto La5
            e0.h r3 = new e0.h
            r3.<init>(r14, r2, r1)
            F.H<e0.b> r4 = r9.f56508a
            r4.g(r3)
        La5:
            int r1 = r1 + 1
            goto L91
        La8:
            long r7 = r13.f86329a
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            p046c0.d.a(r3, r4, r5, r6, r7)
            return
        Lb2:
            r15.invoke(r9)
            if (r12 == 0) goto Lbe
            if (r13 == 0) goto Lbe
            long r13 = r13.f86329a
            p046c0.d.a(r9, r10, r11, r12, r13)
        Lbe:
            return
    }

    public static final p311p0.InterfaceC5635s b(p311p0.C r4, G1.c r5, p506z0.InterfaceC6988n r6) {
            r0 = 430530635(0x19a9604b, float:1.7513083E-23)
            r6.P(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r6.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            z0.E1 r1 = p311p0.C5642z.f67743a
            java.lang.Object r1 = r6.y(r1)
            ei.e r1 = (p108ei.e) r1
            boolean r2 = r6.O(r1)
            boolean r3 = r6.O(r0)
            r2 = r2 | r3
            boolean r3 = r6.O(r5)
            r2 = r2 | r3
            java.lang.Object r3 = r6.A()
            if (r2 != 0) goto L2e
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L3b
        L2e:
            p0.y r2 = p311p0.C5642z.f67744b
            r2.getClass()
            p0.x r3 = new p0.x
            r3.<init>(r1, r0, r4, r5)
            r6.t(r3)
        L3b:
            p0.s r3 = (p311p0.InterfaceC5635s) r3
            r6.J()
            return r3
    }
}
