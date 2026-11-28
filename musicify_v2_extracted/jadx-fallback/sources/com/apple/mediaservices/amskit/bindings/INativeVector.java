package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\u0015\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0002\u0010\u0007J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0002\u0082\u0001\u0002\n\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/INativeVector;", "T", "", "size", "", "at", "i", "(J)Ljava/lang/Object;", "iterator", "", "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "Lcom/apple/mediaservices/amskit/bindings/StringSpan;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface INativeVector<T> extends java.lang.Iterable<T>, p328pi.a {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LFj/k;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1", f = "IMutableNativeVector.kt", l = {25}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        long J$0;
        long J$1;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.INativeVector<T> this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.INativeVector<T> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.INativeVector.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1 r0 = new com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1
                com.apple.mediaservices.amskit.bindings.INativeVector<T> r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        public final java.lang.Object invoke(Fj.k<? super T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1 r0 = (com.apple.mediaservices.amskit.bindings.INativeVector.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                long r3 = r9.J$1
                long r5 = r9.J$0
                java.lang.Object r1 = r9.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r10)
                goto L46
            L15:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1d:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.L$0
                Fj.k r10 = (Fj.k) r10
                com.apple.mediaservices.amskit.bindings.INativeVector<T> r1 = r9.this$0
                long r3 = r1.size()
                r5 = 0
                r1 = r10
            L2d:
                int r10 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r10 >= 0) goto L4a
                com.apple.mediaservices.amskit.bindings.INativeVector<T> r10 = r9.this$0
                java.lang.Object r10 = r10.at(r5)
                r9.L$0 = r1
                r9.J$0 = r5
                r9.J$1 = r3
                r9.label = r2
                fi.a r10 = r1.a(r10, r9)
                if (r10 != r0) goto L46
                return r0
            L46:
                r7 = 1
                long r5 = r5 + r7
                goto L2d
            L4a:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    T at(long r1);

    @Override // java.lang.Iterable
    default java.util.Iterator<T> iterator() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1 r0 = new com.apple.mediaservices.amskit.bindings.INativeVector$iterator$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.j r2 = com.apple.android.music.library3.librarypin.q.l(r0)
            return r2
    }

    long size();
}
