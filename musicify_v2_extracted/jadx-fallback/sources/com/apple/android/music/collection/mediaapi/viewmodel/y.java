package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SuggestedSongRepo$getSuggestedSongsForPlaylist$1", f = "SuggestedSongsRepo.kt", l = {61, 101}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList f39652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayList f39653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f39654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.z f39655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.z f39657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashMap f39658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ jk.B f39659h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f39660j;

    public y(com.apple.android.music.collection.mediaapi.viewmodel.z r1, java.util.LinkedHashMap r2, jk.B r3, boolean r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f39657f = r1
            r0.f39658g = r2
            r0.f39659h = r3
            r0.f39660j = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.y r0 = new com.apple.android.music.collection.mediaapi.viewmodel.y
            jk.B r3 = r6.f39659h
            java.util.LinkedHashMap r2 = r6.f39658g
            com.apple.android.music.collection.mediaapi.viewmodel.z r1 = r6.f39657f
            boolean r4 = r6.f39660j
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.y r0 = (com.apple.android.music.collection.mediaapi.viewmodel.y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f39656e
            r2 = 2
            r3 = 1
            com.apple.android.music.collection.mediaapi.viewmodel.z r4 = r6.f39657f
            r5 = 0
            if (r1 == 0) goto L28
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            com.apple.android.music.collection.mediaapi.viewmodel.z r4 = r6.f39655d
            Zj.c r0 = r6.f39654c
            java.util.ArrayList r1 = r6.f39653b
            java.util.ArrayList r6 = r6.f39652a
            p020ai.r.b(r7)
            goto L98
        L1c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L24:
            p020ai.r.b(r7)
            goto L3a
        L28:
            p020ai.r.b(r7)
            w9.a r7 = r4.f39667f
            r6.f39656e = r3
            java.util.LinkedHashMap r1 = r6.f39658g
            jk.B r3 = r6.f39659h
            java.lang.Object r7 = r7.p(r1, r3, r6)
            if (r7 != r0) goto L3a
            goto L95
        L3a:
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r7
            if (r7 == 0) goto Lb3
            int r1 = com.apple.android.music.collection.mediaapi.viewmodel.z.f39661h
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r7.getSuggestedEntities()
            if (r1 == 0) goto Lb3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r7.getSuggestedEntities()
            if (r7 == 0) goto L57
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
            if (r7 == 0) goto L57
            java.util.ArrayList r7 = p042bi.n.p0(r7)
            goto L58
        L57:
            r7 = r5
        L58:
            boolean r1 = r6.f39660j
            if (r1 == 0) goto L6b
            androidx.lifecycle.MutableLiveData r6 = r4.a()
            r6.postValue(r7)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r6 = r4.f39666e
            if (r6 == 0) goto Lb3
            r6.clearSuggestionsData()
            goto Lb3
        L6b:
            androidx.lifecycle.MutableLiveData r1 = r4.a()
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L7e
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r1 = p042bi.v.O0(r1)
            goto L83
        L7e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L83:
            r6.f39652a = r7
            r6.f39653b = r1
            Zj.c r3 = r4.f39665d
            r6.f39654c = r3
            r6.f39655d = r4
            r6.f39656e = r2
            java.lang.Object r6 = r3.a(r6)
            if (r6 != r0) goto L96
        L95:
            return r0
        L96:
            r6 = r7
            r0 = r3
        L98:
            if (r6 == 0) goto La0
            r1.addAll(r6)     // Catch: java.lang.Throwable -> L9e
            goto La0
        L9e:
            r6 = move-exception
            goto Laf
        La0:
            int r6 = com.apple.android.music.collection.mediaapi.viewmodel.z.f39661h     // Catch: java.lang.Throwable -> L9e
            androidx.lifecycle.MutableLiveData r6 = r4.a()     // Catch: java.lang.Throwable -> L9e
            r6.postValue(r1)     // Catch: java.lang.Throwable -> L9e
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L9e
            r0.b(r5)
            goto Lb3
        Laf:
            r0.b(r5)
            throw r6
        Lb3:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
