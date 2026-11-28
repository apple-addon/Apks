package p322pc;

/* JADX INFO: renamed from: pc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5709m {
    public static final void a(p506z0.InterfaceC6988n r3, int r4) {
            r0 = -2064844981(0xffffffff84ecf74b, float:-5.5710436E-36)
            z0.q r3 = r3.i(r0)
            if (r4 != 0) goto L14
            boolean r0 = r3.j()
            if (r0 != 0) goto L10
            goto L14
        L10:
            r3.I()
            goto L32
        L14:
            android.widget.RemoteViews r0 = new android.widget.RemoteViews
            z0.E1 r1 = X2.j.f25517b
            java.lang.Object r1 = r3.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r1 = r1.getPackageName()
            r2 = 2131558493(0x7f0d005d, float:1.8742303E38)
            r0.<init>(r1, r2)
            X2.s$a r1 = X2.s.a.f25535a
            X2.s r1 = p135g3.B.h(r1)
            r2 = 0
            Z2.C2752f.a(r0, r1, r3, r2)
        L32:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L40
            com.apple.android.music.ui.modal.d r0 = new com.apple.android.music.ui.modal.d
            r1 = 1
            r0.<init>(r4, r1)
            r3.f85921d = r0
        L40:
            return
    }
}
