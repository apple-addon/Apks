package com.apple.android.music.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.lyrics.StaticLyricsFragment f45311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f45312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f45313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f45314d;

    public c(com.apple.android.music.lyrics.StaticLyricsFragment r1, java.lang.String r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f45311a = r1
            r0.f45312b = r2
            r0.f45313c = r3
            r0.f45314d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r13 = this;
            r5 = r14
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r14 = r14 & 3
            r15 = 2
            if (r14 != r15) goto L1a
            boolean r14 = r5.j()
            if (r14 != 0) goto L15
            goto L1a
        L15:
            r5.I()
            goto L12b
        L1a:
            Ba.C r0 = Ba.C.f988a
            z0.t0 r14 = r13.f45313c
            java.lang.Object r14 = r14.getValue()
            kotlin.Pair r14 = (kotlin.Pair) r14
            r15 = 0
            if (r14 == 0) goto L2e
            java.lang.Object r14 = r14.getFirst()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r14 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr) r14
            goto L2f
        L2e:
            r14 = r15
        L2f:
            z0.t0 r1 = r13.f45314d
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.getClass()
            r2 = -129738210(0xfffffffff8445a1e, float:-1.5929968E34)
            r5.P(r2)
            if (r14 == 0) goto L47
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r14.get()
            goto L48
        L47:
            r2 = r15
        L48:
            if (r2 == 0) goto L11d
            com.apple.android.music.lyrics.StaticLyricsFragment r2 = r13.f45311a
            z0.t0 r2 = C4.f.j(r2, r5)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r14 = r14.get()
            java.lang.String r13 = r13.f45312b
            boolean r13 = r14.setTranslation(r13)
            z0.J r14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r14 = r5.y(r14)
            android.content.res.Resources r14 = (android.content.res.Resources) r14
            r3 = 1136031688(0x43b677c8, float:364.9358)
            r5.P(r3)
            boolean r3 = r5.c(r13)
            boolean r4 = r5.O(r1)
            r3 = r3 | r4
            boolean r4 = r5.O(r14)
            r3 = r3 | r4
            java.lang.Object r4 = r5.A()
            if (r3 != 0) goto L80
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L117
        L80:
            Sa.d r3 = new Sa.d
            r4 = 3
            r3.<init>(r4)
            ai.t r3 = p020ai.l.b(r3)
            java.lang.String r4 = "getString(...)"
            if (r13 == 0) goto Le1
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            boolean r13 = r1.equals(r13)
            if (r13 == 0) goto Lbc
            java.lang.Object r13 = r3.getValue()
            java.util.List r13 = (java.util.List) r13
            Ba.C$d r6 = new Ba.C$d
            r1 = 2132018768(0x7f140650, float:1.9675852E38)
            java.lang.String r7 = r14.getString(r1)
            kotlin.jvm.internal.l.f(r7, r4)
            cb.g0 r11 = new cb.g0
            r1 = 1
            r11.<init>(r2, r1)
            r8 = 2131232239(0x7f0805ef, float:1.8080582E38)
            r12 = 12
            r9 = 0
            r10 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.add(r6)
            goto Le1
        Lbc:
            java.lang.Object r13 = r3.getValue()
            java.util.List r13 = (java.util.List) r13
            Ba.C$d r6 = new Ba.C$d
            r1 = 2132018774(0x7f140656, float:1.9675864E38)
            java.lang.String r7 = r14.getString(r1)
            kotlin.jvm.internal.l.f(r7, r4)
            Ba.z r11 = new Ba.z
            r1 = 1
            r11.<init>(r2, r1)
            r8 = 2131232238(0x7f0805ee, float:1.808058E38)
            r12 = 12
            r9 = 0
            r10 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.add(r6)
        Le1:
            java.lang.Object r13 = r3.getValue()
            java.util.List r13 = (java.util.List) r13
            Ba.C$d r6 = new Ba.C$d
            r1 = 2132019627(0x7f1409ab, float:1.9677594E38)
            java.lang.String r7 = r14.getString(r1)
            kotlin.jvm.internal.l.f(r7, r4)
            b0.u0 r11 = new b0.u0
            r14 = 2
            r11.<init>(r2, r14)
            r8 = 2131232231(0x7f0805e7, float:1.8080565E38)
            r12 = 12
            r9 = 0
            r10 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.add(r6)
            boolean r13 = r3.isInitialized()
            if (r13 == 0) goto L113
            java.lang.Object r13 = r3.getValue()
            r15 = r13
            java.util.List r15 = (java.util.List) r15
        L113:
            r5.t(r15)
            r4 = r15
        L117:
            r15 = r4
            java.util.List r15 = (java.util.List) r15
            r5.J()
        L11d:
            r1 = r15
            r5.J()
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 14
            r2 = 0
            r3 = 0
            r4 = 0
            r0.a(r1, r2, r3, r4, r5, r6, r7)
        L12b:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
