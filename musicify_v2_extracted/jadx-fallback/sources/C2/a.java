package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Ve.g, Dh.e, p488y2.d, C3.C1004w.a, Ed.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1593b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1592a = r2
            r0.f1593b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1593b
            int r2 = r2.f1592a
            switch(r2) {
                case 1: goto L24;
                default: goto L7;
            }
        L7:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE"
            r3.putBoolean(r1, r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"
            r2.<init>(r1, r3)
            J4.B r0 = (J4.B) r0
            r0.q0(r2, r3)
            return
        L24:
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            java.lang.String r2 = "mediaError"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r3.code()
            com.apple.android.medialibrary.results.SVMediaError$a r3 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            D9.c r0 = (D9.c) r0
            if (r2 == r3) goto L39
            r0.a()
            goto L3c
        L39:
            r0.c()
        L3c:
            return
    }

    @Override // Ed.g
    public java.lang.Object apply(java.lang.Object r2) {
            r1 = this;
            Zg.w r2 = (Zg.w) r2
            java.lang.Object r1 = r1.f1593b
            J4.n2 r1 = (J4.C1437n2) r1
            r1.getClass()
            Zg.x r1 = Zg.x.f28575a
            r1.getClass()
            Ck.q0 r1 = Zg.x.f28576b
            java.lang.String r1 = r1.b(r2)
            java.lang.String r0 = "SessionEvents.SESSION_EVENT_ENCODER.encode(value)"
            kotlin.jvm.internal.l.f(r1, r0)
            Zg.k r2 = r2.f28572a
            r2.name()
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            byte[] r1 = r1.getBytes(r2)
            java.lang.String r2 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1592a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 3: goto L15;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f1593b
            J4.o1 r1 = (J4.C1441o1) r1
            J4.o1$c r1 = r1.f8856p
            J4.m4 r1 = r1.f8863a
            z3.y r1 = r1.f8791B
            r2.onMediaMetadataChanged(r1)
            return
        L15:
            java.lang.Object r1 = r1.f1593b
            z3.z r1 = (p509z3.z) r1
            r2.onMetadata(r1)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f1593b
            int r1 = r1.f1592a
            switch(r1) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            V.z r0 = (V.C2534z) r0
            com.apple.android.music.concerts.ConcertHubLocationViewModel.c(r0, r2)
            return
        Ld:
            int r1 = androidx.credentials.playservices.HiddenActivity.f30545c
            C2.k r0 = (C2.k) r0
            r0.invoke(r2)
            return
    }

    @Override // p488y2.d
    public void onTouchExplorationStateChanged(boolean r2) {
            r1 = this;
            java.lang.Object r1 = r1.f1593b
            Gf.q r1 = (Gf.q) r1
            android.widget.AutoCompleteTextView r0 = r1.f5435h
            if (r0 == 0) goto L1a
            boolean r0 = com.apple.android.music.library3.X0.f(r0)
            if (r0 != 0) goto L1a
            if (r2 == 0) goto L12
            r2 = 2
            goto L13
        L12:
            r2 = 1
        L13:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            com.google.android.material.internal.CheckableImageButton r1 = r1.f5448d
            r1.setImportantForAccessibility(r2)
        L1a:
            return
    }
}
