package p322pc;

/* JADX INFO: renamed from: pc.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5711o {
    public static final void a(float r3, p506z0.InterfaceC6988n r4, int r5) {
            r0 = -99857849(0xfffffffffa0c4a47, float:-1.8210702E35)
            z0.q r4 = r4.i(r0)
            r0 = r5 & 1
            if (r0 != 0) goto L16
            boolean r0 = r4.j()
            if (r0 != 0) goto L12
            goto L16
        L12:
            r4.I()
            goto L3b
        L16:
            float r3 = p302oc.b.f67353x
            android.widget.RemoteViews r0 = new android.widget.RemoteViews
            z0.E1 r1 = X2.j.f25517b
            java.lang.Object r1 = r4.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r1 = r1.getPackageName()
            r2 = 2131558494(0x7f0d005e, float:1.8742305E38)
            r0.<init>(r1, r2)
            g3.E r1 = new g3.E
            m3.b$e r2 = m3.b.e.f65081a
            r1.<init>(r2)
            X2.s r1 = p135g3.B.g(r1)
            r2 = 0
            Z2.C2752f.a(r0, r1, r4, r2)
        L3b:
            z0.S0 r4 = r4.a0()
            if (r4 == 0) goto L48
            pc.n r0 = new pc.n
            r0.<init>(r3, r5)
            r4.f85921d = r0
        L48:
            return
    }
}
