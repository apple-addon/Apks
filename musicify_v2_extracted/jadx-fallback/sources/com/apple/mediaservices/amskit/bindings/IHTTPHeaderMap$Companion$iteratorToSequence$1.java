package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LFj/k;", "Lkotlin/Pair;", "", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1", f = "EncodeHttpRequestBindings.kt", l = {174}, m = "invokeSuspend")
public final class IHTTPHeaderMap$Companion$iteratorToSequence$1 extends p150gi.h implements p308oi.p<Fj.k<? super kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator $begin;
    final /* synthetic */ com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator $end;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    public IHTTPHeaderMap$Companion$iteratorToSequence$1(com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator r1, com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1> r3) {
            r0 = this;
            r0.$begin = r1
            r0.$end = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1 r0 = new com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r2.$begin
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r2 = r2.$end
            r0.<init>(r1, r2, r4)
            r0.L$0 = r3
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Fj.k<? super kotlin.Pair<java.lang.String, java.lang.String>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1 r0 = (com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Fj.k r1 = (Fj.k) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r5.L$0
            Fj.k r1 = (Fj.k) r1
            p020ai.r.b(r6)
            r6 = r1
            goto L43
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.L$0
            Fj.k r6 = (Fj.k) r6
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r5.$begin
        L23:
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r3 = r5.$end
            boolean r3 = r1.isEqual(r3)
            if (r3 != 0) goto L4a
            java.lang.String r3 = r1.first()
            java.lang.String r1 = r1.second()
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r1)
            r5.L$0 = r6
            r5.label = r2
            fi.a r1 = r6.a(r4, r5)
            if (r1 != r0) goto L43
            return r0
        L43:
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r5.$begin
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r1.increment()
            goto L23
        L4a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
