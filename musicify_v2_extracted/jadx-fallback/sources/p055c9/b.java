package p055c9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36633c;

    public /* synthetic */ b(Nj.G r2, p308oi.l r3) {
            r1 = this;
            r0 = 3
            r1.f36631a = r0
            r1.<init>()
            r1.f36632b = r2
            gi.i r3 = (p150gi.i) r3
            r1.f36633c = r3
            return
    }

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f36631a = r2
            r0.f36632b = r1
            r0.f36633c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r12 = this;
            int r0 = r12.f36631a
            switch(r0) {
                case 0: goto L70;
                case 1: goto L62;
                case 2: goto L42;
                case 3: goto L2b;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r12.f36633c
            w0.F1 r0 = (p446w0.F1) r0
            java.lang.Object r1 = r0.f78157a
            java.lang.Object r12 = r12.f36632b
            w0.N4 r12 = (p446w0.N4) r12
            boolean r1 = kotlin.jvm.internal.l.c(r12, r1)
            if (r1 != 0) goto L28
            java.util.ArrayList r1 = r0.f78158b
            Ck.v r2 = new Ck.v
            r3 = 8
            r2.<init>(r12, r3)
            p042bi.s.K(r1, r2)
            z0.Q0 r12 = r0.f78159c
            if (r12 == 0) goto L28
            r12.invalidate()
        L28:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L2b:
            Nj.I r0 = Nj.I.UNDISPATCHED
            m0.J r1 = new m0.J
            java.lang.Object r2 = r12.f36633c
            gi.i r2 = (p150gi.i) r2
            r3 = 0
            r1.<init>(r2, r3)
            r2 = 1
            java.lang.Object r12 = r12.f36632b
            Nj.G r12 = (Nj.G) r12
            Nj.C1699g.c(r12, r3, r0, r1, r2)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L42:
            java.lang.Object r0 = r12.f36632b
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r0 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d) r0
            r0.invoke()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE
            r9 = 0
            r10 = 0
            java.lang.Object r12 = r12.f36633c
            r1 = r12
            N8.q r1 = (N8.q) r1
            java.lang.String r4 = "Clear"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L62:
            java.lang.Object r0 = r12.f36632b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r12 = r12.f36633c
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            r0.invoke(r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L70:
            java.lang.Object r0 = r12.f36632b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r12 = r12.f36633c
            com.apple.android.music.icloud2.model.a$b r12 = (com.apple.android.music.icloud2.model.a.b) r12
            kotlin.Unit r12 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.a(r0, r12)
            return r12
    }
}
