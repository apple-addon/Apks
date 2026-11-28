package D8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.lyrics.LyricsDownloader$downloadLyrics$1", f = "LyricsDownloader.kt", l = {67, 73, 79, 88, 91, 93, 101, 105}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f2762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f2763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D8.b f2765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D8.c f2766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f2767f;

    public d(D8.b r1, D8.c r2, java.lang.String r3, kotlin.coroutines.Continuation<? super D8.d> r4) {
            r0 = this;
            r0.f2765d = r1
            r0.f2766e = r2
            r0.f2767f = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            D8.d r3 = new D8.d
            D8.c r0 = r2.f2766e
            java.lang.String r1 = r2.f2767f
            D8.b r2 = r2.f2765d
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            D8.d r0 = (D8.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f2764c
            r2 = 0
            D8.c r3 = r13.f2766e
            switch(r1) {
                case 0: goto L46;
                case 1: goto L3f;
                case 2: goto L3a;
                case 3: goto L35;
                case 4: goto L2b;
                case 5: goto L24;
                case 6: goto L21;
                case 7: goto L17;
                case 8: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L12:
            p020ai.r.b(r14)
            goto L1a7
        L17:
            java.lang.String r1 = r13.f2762a
        L19:
            p020ai.r.b(r14)     // Catch: java.lang.Exception -> L1e
            goto L1a7
        L1e:
            r14 = move-exception
            goto L189
        L21:
            java.lang.String r1 = r13.f2762a
            goto L19
        L24:
            java.lang.String r1 = r13.f2762a
            p020ai.r.b(r14)     // Catch: java.lang.Exception -> L1e
            goto L148
        L2b:
            java.lang.String r1 = r13.f2763b
            java.lang.String r4 = r13.f2762a
            p020ai.r.b(r14)
            r14 = r4
            goto L12e
        L35:
            p020ai.r.b(r14)
            goto Lf8
        L3a:
            p020ai.r.b(r14)
            goto L11c
        L3f:
            java.lang.String r1 = r13.f2762a
            p020ai.r.b(r14)
            goto Lc4
        L46:
            p020ai.r.b(r14)
            D8.b r14 = r13.f2765d
            com.apple.android.music.model.BaseContentItem r1 = r14.f2754a
            java.lang.String r1 = r1.getId()
            w9.a r4 = E.a.h()
            java.util.Locale r5 = java.util.Locale.getDefault()
            java.util.List r6 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsScripts()
            r7 = 0
            if (r6 == 0) goto La3
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            int r9 = p042bi.p.A(r6, r9)
            r8.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        L71:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L99
            java.lang.Object r9 = r6.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = r5.getLanguage()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = "-"
            r11.append(r10)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r8.add(r9)
            goto L71
        L99:
            java.lang.String[] r5 = new java.lang.String[r7]
            java.lang.Object[] r5 = r8.toArray(r5)
            java.lang.String[] r5 = (java.lang.String[]) r5
            if (r5 != 0) goto La5
        La3:
            java.lang.String[] r5 = new java.lang.String[r7]
        La5:
            java.lang.String r14 = r14.f2755b
            if (r14 != 0) goto Lff
            java.lang.String r14 = r1.toString()
            java.lang.String r6 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r13.f2762a = r1
            r7 = 1
            r13.f2764c = r7
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r14 = r4.D0(r14, r6, r5, r13)
            if (r14 != r0) goto Lc4
            goto L1a6
        Lc4:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            if (r14 == 0) goto L103
            com.apple.android.music.mediaapi.models.Error[] r4 = r14.getErrors()
            if (r4 == 0) goto Lcf
            goto L103
        Lcf:
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r14.getData()
            if (r14 == 0) goto Ldc
            java.lang.Object r14 = p042bi.n.S(r14)
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            goto Ldd
        Ldc:
            r14 = r2
        Ldd:
            if (r14 != 0) goto Lfb
            Qj.o0 r14 = r3.f2758b
            D8.c$a r3 = new D8.c$a
            kotlin.jvm.internal.l.d(r1)
            D8.c$b r4 = D8.c.b.FAILED
            r3.<init>(r1, r4, r2)
            r13.f2762a = r2
            r1 = 3
            r13.f2764c = r1
            java.lang.Object r13 = r14.emit(r3, r13)
            if (r13 != r0) goto Lf8
            goto L1a6
        Lf8:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lfb:
            java.lang.String r14 = p474x9.a2.d(r14)
        Lff:
            r12 = r1
            r1 = r14
            r14 = r12
            goto L11f
        L103:
            Qj.o0 r14 = r3.f2758b
            D8.c$a r3 = new D8.c$a
            kotlin.jvm.internal.l.d(r1)
            D8.c$b r4 = D8.c.b.FAILED
            r3.<init>(r1, r4, r2)
            r13.f2762a = r2
            r1 = 2
            r13.f2764c = r1
            java.lang.Object r13 = r14.emit(r3, r13)
            if (r13 != r0) goto L11c
            goto L1a6
        L11c:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L11f:
            r13.f2762a = r14
            r13.f2763b = r1
            r4 = 4
            r13.f2764c = r4
            java.lang.Object r4 = p221k8.V.f(r13)
            if (r4 != r0) goto L12e
            goto L1a6
        L12e:
            java.lang.String r4 = r13.f2767f     // Catch: java.lang.Exception -> L187
            java.lang.String r1 = p473x8.a.b(r1, r4)     // Catch: java.lang.Exception -> L187
            kotlin.jvm.internal.l.d(r14)     // Catch: java.lang.Exception -> L187
            r13.f2762a = r14     // Catch: java.lang.Exception -> L187
            r13.f2763b = r2     // Catch: java.lang.Exception -> L187
            r4 = 5
            r13.f2764c = r4     // Catch: java.lang.Exception -> L187
            java.lang.Object r1 = D8.c.a(r3, r1, r14, r13)     // Catch: java.lang.Exception -> L187
            if (r1 != r0) goto L145
            goto L1a6
        L145:
            r12 = r1
            r1 = r14
            r14 = r12
        L148:
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L1e
            if (r14 == 0) goto L16b
            int r4 = r14.length()     // Catch: java.lang.Exception -> L1e
            if (r4 != 0) goto L153
            goto L16b
        L153:
            Qj.o0 r4 = r3.f2758b     // Catch: java.lang.Exception -> L1e
            D8.c$a r5 = new D8.c$a     // Catch: java.lang.Exception -> L1e
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L1e
            D8.c$b r6 = D8.c.b.SUCCESS     // Catch: java.lang.Exception -> L1e
            r5.<init>(r1, r6, r14)     // Catch: java.lang.Exception -> L1e
            r13.f2762a = r1     // Catch: java.lang.Exception -> L1e
            r14 = 6
            r13.f2764c = r14     // Catch: java.lang.Exception -> L1e
            java.lang.Object r13 = r4.emit(r5, r13)     // Catch: java.lang.Exception -> L1e
            if (r13 != r0) goto L1a7
            goto L1a6
        L16b:
            Qj.o0 r14 = r3.f2758b     // Catch: java.lang.Exception -> L1e
            D8.c$a r4 = new D8.c$a     // Catch: java.lang.Exception -> L1e
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L1e
            D8.c$b r5 = D8.c.b.FAILED     // Catch: java.lang.Exception -> L1e
            r4.<init>(r1, r5, r2)     // Catch: java.lang.Exception -> L1e
            r13.f2762a = r1     // Catch: java.lang.Exception -> L1e
            r5 = 7
            r13.f2764c = r5     // Catch: java.lang.Exception -> L1e
            java.lang.Object r13 = r14.emit(r4, r13)     // Catch: java.lang.Exception -> L1e
            if (r13 != r0) goto L1a7
            goto L1a6
        L183:
            r12 = r1
            r1 = r14
            r14 = r12
            goto L189
        L187:
            r1 = move-exception
            goto L183
        L189:
            r14.getMessage()
            Qj.o0 r14 = r3.f2758b
            D8.c$a r3 = new D8.c$a
            kotlin.jvm.internal.l.d(r1)
            D8.c$b r4 = D8.c.b.FAILED
            r3.<init>(r1, r4, r2)
            r13.f2762a = r2
            r13.f2763b = r2
            r1 = 8
            r13.f2764c = r1
            java.lang.Object r13 = r14.emit(r3, r13)
            if (r13 != r0) goto L1a7
        L1a6:
            return r0
        L1a7:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
