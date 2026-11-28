package p475xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadInternal$2", f = "PathRoomPositionalDataSource.kt", l = {189}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f83713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f83714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p475xa.b f83715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f83716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f83717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f83718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> f83719h;

    public d(java.lang.String r1, boolean r2, p475xa.b r3, java.lang.Integer r4, java.lang.Integer r5, boolean r6, kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r7, kotlin.coroutines.Continuation<? super p475xa.d> r8) {
            r0 = this;
            r0.f83713b = r1
            r0.f83714c = r2
            r0.f83715d = r3
            r0.f83716e = r4
            r0.f83717f = r5
            r0.f83718g = r6
            r0.f83719h = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            xa.d r0 = new xa.d
            kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r7 = r9.f83719h
            java.lang.String r1 = r9.f83713b
            java.lang.Integer r5 = r9.f83717f
            boolean r2 = r9.f83714c
            xa.b r3 = r9.f83715d
            java.lang.Integer r4 = r9.f83716e
            boolean r6 = r9.f83718g
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xa.d r0 = (p475xa.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f83712a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L78
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r8.<init>()
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.FROM_PATH
            java.lang.String r3 = r7.f83713b
            r8.withGroup(r1, r3)
            boolean r1 = r7.f83714c
            if (r1 == 0) goto L31
            java.lang.String r1 = "platform"
            java.lang.String r3 = "android"
            java.util.Map r1 = F9.d.a(r1, r3)
            goto L65
        L31:
            xa.b r1 = r7.f83715d
            java.util.Map<java.lang.String, java.lang.String> r3 = r1.f83693d
            java.lang.Integer r4 = r7.f83716e
            java.lang.Integer r5 = r7.f83717f
            java.util.LinkedHashMap r3 = p042bi.H.B(r3)
            if (r4 == 0) goto L48
            java.lang.String r6 = "offset"
            java.lang.String r4 = r4.toString()
            r3.put(r6, r4)
        L48:
            boolean r4 = r1.f83696g
            if (r4 == 0) goto L56
            java.lang.String r4 = "limit[contents]"
            java.lang.String r5 = r5.toString()
            r3.put(r4, r5)
            goto L5f
        L56:
            java.lang.String r4 = "limit"
            java.lang.String r5 = r5.toString()
            r3.put(r4, r5)
        L5f:
            r1.f83693d = r3
            xa.b r1 = r7.f83715d
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.f83693d
        L65:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r3 = r3.getInstance()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r8.build()
            r7.f83712a = r2
            java.lang.Object r8 = r3.getGroupResponse(r8, r1, r7)
            if (r8 != r0) goto L78
            return r0
        L78:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            xa.b r0 = r7.f83715d
            boolean r1 = r7.f83714c
            java.lang.String r3 = "contents"
            r4 = 0
            if (r1 != 0) goto Lac
            boolean r1 = r0.f83696g
            if (r1 == 0) goto Lac
            if (r8 == 0) goto Laa
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r8.getData()
            if (r1 == 0) goto Laa
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 == 0) goto Laa
            java.util.Map r1 = r1.getRelationships()
            if (r1 == 0) goto Laa
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto Laa
            java.lang.String r1 = r1.getNext()
            goto Lb2
        Laa:
            r1 = r4
            goto Lb2
        Lac:
            if (r8 == 0) goto Laa
            java.lang.String r1 = r8.getNext()
        Lb2:
            r0.f83698i = r1
            kotlin.jvm.internal.B r0 = new kotlin.jvm.internal.B
            r0.<init>()
            boolean r1 = r7.f83714c
            if (r1 != 0) goto Lfe
            xa.b r1 = r7.f83715d
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.f83693d
            java.lang.String r5 = "omit[resource]"
            boolean r1 = r1.containsKey(r5)
            if (r1 == 0) goto Lcf
            xa.b r1 = r7.f83715d
            boolean r1 = r1.f83696g
            if (r1 == 0) goto Lfe
        Lcf:
            if (r8 == 0) goto L110
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r8.getData()
            if (r1 == 0) goto L110
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 == 0) goto L110
            java.util.Map r1 = r1.getRelationships()
            if (r1 == 0) goto L110
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L110
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L110
            kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r3 = r7.f83719h
            r0.f62965a = r2
            java.util.ArrayList r1 = p042bi.n.p0(r1)
            r3.f62969a = r1
            goto L110
        Lfe:
            if (r8 == 0) goto L110
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r8.getData()
            if (r1 == 0) goto L110
            kotlin.jvm.internal.F<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r3 = r7.f83719h
            r0.f62965a = r2
            java.util.ArrayList r1 = p042bi.n.p0(r1)
            r3.f62969a = r1
        L110:
            boolean r0 = r0.f62965a
            if (r0 == 0) goto L125
            xa.b r7 = r7.f83715d
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r7 = r7.f83694e
            com.apple.android.music.common.T0 r8 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
            r8.<init>(r0, r4, r4)
            r7.postValue(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L125:
            if (r8 == 0) goto L134
            com.apple.android.music.mediaapi.models.Error[] r8 = r8.getErrors()
            if (r8 == 0) goto L134
            java.lang.Object r8 = p042bi.n.S(r8)
            com.apple.android.music.mediaapi.models.Error r8 = (com.apple.android.music.mediaapi.models.Error) r8
            goto L135
        L134:
            r8 = r4
        L135:
            if (r8 == 0) goto L13b
            java.lang.String r4 = r8.getCode()
        L13b:
            java.lang.String r0 = "40403"
            boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
            if (r0 == 0) goto L157
            java.lang.String r7 = r7.f83713b
            java.lang.String r8 = "loadInternal(): End of data pagination reached for "
            java.lang.String r7 = r8.concat(r7)
            java.lang.String r8 = "b"
            int r7 = android.util.Log.i(r8, r7)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r7)
            return r8
        L157:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to find array of entities in the response. Error: "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            r0.getMessage()
            boolean r8 = r7.f83718g
            if (r8 == 0) goto L182
            xa.b r7 = r7.f83715d
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r7 = r7.f83694e
            com.apple.android.music.common.T0 r8 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r8.<init>(r1, r2, r0)
            r7.postValue(r8)
            return r2
        L182:
            throw r0
    }
}
