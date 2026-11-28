package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19645b;

    public /* synthetic */ N2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19644a = r2
            r0.f19645b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            java.lang.Object r1 = r7.f19645b
            int r7 = r7.f19644a
            switch(r7) {
                case 0: goto Lcc;
                case 1: goto Lbd;
                case 2: goto Lad;
                case 3: goto L96;
                case 4: goto L8d;
                case 5: goto L84;
                case 6: goto L6b;
                case 7: goto L55;
                default: goto L8;
            }
        L8:
            z8.f$d r8 = (z8.f.d) r8
            java.lang.String r7 = "event"
            kotlin.jvm.internal.l.g(r8, r7)
            H8.b r7 = r8.f87272b
            z8.h r1 = (p514z8.h) r1
            H8.b r2 = r1.f87278a
            long r3 = r2.f6179a
            long r5 = r7.f6179a
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L52
            java.util.ArrayList r7 = r1.f87279b
            java.util.Iterator r7 = r7.iterator()
        L23:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r7.next()
            r3 = r1
            z8.f r3 = (p514z8.f) r3
            java.lang.String r3 = r3.id()
            java.lang.String r4 = r8.f87273c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L23
            r0 = r1
        L3d:
            z8.f r0 = (p514z8.f) r0
            if (r0 == 0) goto L52
            long r1 = r2.f6179a
            z8.f$c r7 = r0.state()
            java.util.Objects.toString(r7)
            z8.f$c r7 = r8.f87277d
            java.util.Objects.toString(r7)
            r0.a(r7)
        L52:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L55:
            java.lang.Float r8 = (java.lang.Float) r8
            r8.floatValue()
            q0.M r1 = (p331q0.M) r1
            O1.c r7 = r1.a()
            float r8 = p331q0.L.f68976a
            float r7 = r7.A1(r8)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            return r7
        L6b:
            V0.M r8 = (V0.M) r8
            java.lang.String r7 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r8, r7)
            z0.D1 r1 = (p506z0.D1) r1
            java.lang.Object r7 = r1.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            r8.r(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L84:
            com.apple.android.music.common.views.VocalAttenuationControl r1 = (com.apple.android.music.common.views.VocalAttenuationControl) r1
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.Unit r7 = com.apple.android.music.common.views.VocalAttenuationControl.a(r1, r8)
            return r7
        L8d:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel) r1
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            androidx.lifecycle.H r7 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.e(r1, r8)
            return r7
        L96:
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = r8.intValue()
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r8 = r1.A1()
            boolean r7 = r8.isTrackSelectedForDeletion(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        Lad:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            java.lang.String r7 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            boolean r7 = r8.booleanValue()
            q8.q4 r1 = (p338q8.AbstractC6074q4) r1
            r1.q0(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lbd:
            b0.R0 r8 = (p024b0.R0) r8
            java.lang.String r7 = "$this$KeyboardActions"
            kotlin.jvm.internal.l.g(r8, r7)
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lcc:
            U.E r8 = (U.E) r8
            java.lang.String r7 = "$this$LazyRow"
            kotlin.jvm.internal.l.g(r8, r7)
            java.util.List r1 = (java.util.List) r1
            int r7 = r1.size()
            Sb.P2$b r2 = new Sb.P2$b
            r2.<init>(r1)
            Sb.P2$c r3 = new Sb.P2$c
            r3.<init>(r1)
            H0.h r1 = new H0.h
            r4 = 802480018(0x2fd4df92, float:3.8721432E-10)
            r5 = 1
            r1.<init>(r4, r3, r5)
            r8.b(r7, r0, r2, r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
