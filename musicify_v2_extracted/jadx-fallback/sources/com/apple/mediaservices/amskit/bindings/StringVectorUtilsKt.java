package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringVector;", "LFj/i;", "", "asSequence", "(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringVectorUtilsKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1", f = "StringVectorUtils.kt", l = {11}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super java.lang.String>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.StringVector $this_asSequence;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.StringVector r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.AnonymousClass1> r2) {
                r0 = this;
                r0.$this_asSequence = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1 r0 = new com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1
                com.apple.mediaservices.amskit.bindings.StringVector r1 = r1.$this_asSequence
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super java.lang.String> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1 r0 = (com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super java.lang.String> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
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
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r5.L$2
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r1 = (com.apple.mediaservices.amskit.bindings.StringVector.Iterator) r1
                java.lang.Object r3 = r5.L$1
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r3 = (com.apple.mediaservices.amskit.bindings.StringVector.Iterator) r3
                java.lang.Object r4 = r5.L$0
                Fj.k r4 = (Fj.k) r4
                p020ai.r.b(r6)
                goto L5b
            L19:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L21:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                Fj.k r6 = (Fj.k) r6
                com.apple.mediaservices.amskit.bindings.StringVector r1 = r5.$this_asSequence
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r1 = r1.begin()
                com.apple.mediaservices.amskit.bindings.StringVector r3 = r5.$this_asSequence
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r3 = r3.end()
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L38:
                boolean r6 = r3.equals(r1)
                if (r6 != 0) goto L60
                org.bytedeco.javacpp.BytePointer r6 = r3.get()
                if (r6 == 0) goto L4a
                java.lang.String r6 = r6.getString()
                if (r6 != 0) goto L4c
            L4a:
                java.lang.String r6 = ""
            L4c:
                r5.L$0 = r4
                r5.L$1 = r3
                r5.L$2 = r1
                r5.label = r2
                fi.a r6 = r4.a(r6, r5)
                if (r6 != r0) goto L5b
                return r0
            L5b:
                com.apple.mediaservices.amskit.bindings.StringVector$Iterator r3 = r3.increment()
                goto L38
            L60:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public static final Fj.i<java.lang.String> asSequence(com.apple.mediaservices.amskit.bindings.StringVector r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1 r0 = new com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt$asSequence$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }
}
