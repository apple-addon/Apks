package E1;

/* JADX INFO: renamed from: E1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1052k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3134c;

    public /* synthetic */ C1052k(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f3132a = r2
            r0.f3133b = r1
            r0.f3134c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            java.lang.Object r0 = r4.f3133b
            java.lang.Object r1 = r4.f3134c
            int r4 = r4.f3132a
            switch(r4) {
                case 0: goto L41;
                case 1: goto L14;
                default: goto L9;
            }
        L9:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r1
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            kotlin.Unit r4 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d(r0, r1, r5)
            return r4
        L14:
            androidx.work.b r0 = (androidx.work.b) r0
            java.lang.String r1 = (java.lang.String) r1
            o5.a r5 = (p295o5.a) r5
            java.lang.String r4 = "_connection"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "UPDATE workspec SET output=? WHERE id=?"
            o5.c r4 = r5.J0(r4)
            androidx.work.b r5 = androidx.work.b.f34062b     // Catch: java.lang.Throwable -> L3c
            byte[] r5 = androidx.work.b.C0407b.c(r0)     // Catch: java.lang.Throwable -> L3c
            r0 = 1
            r4.A(r0, r5)     // Catch: java.lang.Throwable -> L3c
            r5 = 2
            r4.J(r5, r1)     // Catch: java.lang.Throwable -> L3c
            r4.H0()     // Catch: java.lang.Throwable -> L3c
            r4.close()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3c:
            r5 = move-exception
            r4.close()
            throw r5
        L41:
            E1.j r5 = (E1.InterfaceC1051j) r5
            E1.j r0 = (E1.InterfaceC1051j) r0
            if (r0 != r5) goto L4a
            java.lang.String r4 = " > "
            goto L4c
        L4a:
            java.lang.String r4 = "   "
        L4c:
            java.lang.StringBuilder r4 = G3.f.c(r4)
            E1.l r1 = (E1.C1053l) r1
            r1.getClass()
            boolean r0 = r5 instanceof E1.C1043b
            r1 = 41
            java.lang.String r2 = ", newCursorPosition="
            if (r0 == 0) goto L7c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "CommitTextCommand(text.length="
            r0.<init>(r3)
            E1.b r5 = (E1.C1043b) r5
            z1.c r3 = r5.f3107a
            java.lang.String r3 = r3.f86347b
            int r3 = r3.length()
            r0.append(r3)
            r0.append(r2)
            int r5 = r5.f3108b
        L76:
            java.lang.String r5 = J3.C1366x.d(r0, r5, r1)
            goto L10f
        L7c:
            boolean r0 = r5 instanceof E1.H
            if (r0 == 0) goto L9a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "SetComposingTextCommand(text.length="
            r0.<init>(r3)
            E1.H r5 = (E1.H) r5
            z1.c r3 = r5.f3065a
            java.lang.String r3 = r3.f86347b
            int r3 = r3.length()
            r0.append(r3)
            r0.append(r2)
            int r5 = r5.f3066b
            goto L76
        L9a:
            boolean r0 = r5 instanceof E1.G
            if (r0 == 0) goto La6
            E1.G r5 = (E1.G) r5
            java.lang.String r5 = r5.toString()
            goto L10f
        La6:
            boolean r0 = r5 instanceof E1.C1049h
            if (r0 == 0) goto Lb1
            E1.h r5 = (E1.C1049h) r5
            java.lang.String r5 = r5.toString()
            goto L10f
        Lb1:
            boolean r0 = r5 instanceof E1.C1050i
            if (r0 == 0) goto Lbc
            E1.i r5 = (E1.C1050i) r5
            java.lang.String r5 = r5.toString()
            goto L10f
        Lbc:
            boolean r0 = r5 instanceof E1.I
            if (r0 == 0) goto Lc7
            E1.I r5 = (E1.I) r5
            java.lang.String r5 = r5.toString()
            goto L10f
        Lc7:
            boolean r0 = r5 instanceof E1.C1055n
            if (r0 == 0) goto Ld3
            E1.n r5 = (E1.C1055n) r5
            r5.getClass()
            java.lang.String r5 = "FinishComposingTextCommand()"
            goto L10f
        Ld3:
            boolean r0 = r5 instanceof E1.C1042a
            if (r0 == 0) goto Ldf
            E1.a r5 = (E1.C1042a) r5
            r5.getClass()
            java.lang.String r5 = "BackspaceCommand()"
            goto L10f
        Ldf:
            boolean r0 = r5 instanceof E1.C1062v
            if (r0 == 0) goto Leb
            E1.v r5 = (E1.C1062v) r5
            r5.getClass()
            java.lang.String r5 = "MoveCursorCommand(amount=0)"
            goto L10f
        Leb:
            boolean r0 = r5 instanceof E1.C1048g
            if (r0 == 0) goto Lf7
            E1.g r5 = (E1.C1048g) r5
            r5.getClass()
            java.lang.String r5 = "DeleteAllCommand()"
            goto L10f
        Lf7:
            java.lang.Class r5 = r5.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.d r5 = r0.b(r5)
            java.lang.String r5 = r5.i()
            if (r5 != 0) goto L109
            java.lang.String r5 = "{anonymous EditCommand}"
        L109:
            java.lang.String r0 = "Unknown EditCommand: "
            java.lang.String r5 = r0.concat(r5)
        L10f:
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            return r4
    }
}
