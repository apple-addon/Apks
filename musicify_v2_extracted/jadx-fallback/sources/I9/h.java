package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$executeAnthemQuery$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1631}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super G9.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I9.d f7469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K9.a f7470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.util.List<K9.g> f7475h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p298o8.h<K9.g> f7476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p298o8.h<K9.g>> f7477k;

    public h(I9.d r1, K9.a r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.List<K9.g> r7, p298o8.h<K9.g> r8, java.util.List<p298o8.h<K9.g>> r9, kotlin.coroutines.Continuation<? super I9.h> r10) {
            r0 = this;
            r0.f7469b = r1
            r0.f7470c = r2
            r0.f7471d = r3
            r0.f7472e = r4
            r0.f7473f = r5
            r0.f7474g = r6
            r0.f7475h = r7
            r0.f7476j = r8
            r0.f7477k = r9
            r1 = 2
            r0.<init>(r1, r10)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
            r11 = this;
            I9.h r0 = new I9.h
            o8.h<K9.g> r8 = r11.f7476j
            java.util.List<o8.h<K9.g>> r9 = r11.f7477k
            I9.d r1 = r11.f7469b
            K9.a r2 = r11.f7470c
            java.lang.String r3 = r11.f7471d
            java.lang.String r4 = r11.f7472e
            java.lang.String r5 = r11.f7473f
            java.lang.String r6 = r11.f7474g
            java.util.List<K9.g> r7 = r11.f7475h
            r10 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super G9.a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.h r0 = (I9.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f7468a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r15)
            return r15
        Ld:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L15:
            p020ai.r.b(r15)
            I9.d r15 = r14.f7469b
            G9.g r3 = r15.f7417x
            o8.h<K9.g> r15 = r14.f7476j
            if (r15 == 0) goto L24
            java.lang.String r15 = r15.f67093a
        L22:
            r11 = r15
            goto L26
        L24:
            r15 = 0
            goto L22
        L26:
            r14.f7468a = r2
            java.util.List<K9.g> r10 = r14.f7475h
            java.util.List<o8.h<K9.g>> r12 = r14.f7477k
            K9.a r4 = r14.f7470c
            java.lang.String r5 = r14.f7471d
            java.lang.String r6 = "playlist-idea"
            java.lang.String r7 = r14.f7472e
            java.lang.String r8 = r14.f7473f
            java.lang.String r9 = r14.f7474g
            r13 = r14
            java.lang.Object r14 = r3.f(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r14 != r0) goto L40
            return r0
        L40:
            return r14
    }
}
