package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"vector"})
@org.bytedeco.javacpp.annotation.Namespace("std")
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0006H\u0087 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0087 ¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "allocate", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;", "begin", "()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;", "end", "", "i", "reserve", "(J)V", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "event", "emplaceBack", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)V", "LFj/i;", "asSequence", "()LFj/i;", "Iterator", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"vector<std::unique_ptr<AMSCore::HTTPCookie>>"})
public final class HTTPCookieVector extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.NoOffset
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0000H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "increment", "equalTo", "", "it", "get", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"iterator"})
    public static final class Iterator extends org.bytedeco.javacpp.Pointer {
        public Iterator() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"operator =="})
        public final native boolean equalTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator r1);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"operator *"})
        @org.bytedeco.javacpp.annotation.UniquePtr("AMSCore::HTTPCookie")
        public final native com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl get();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public final native com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator increment();
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1", f = "HTTPCookieImpl.kt", l = {118}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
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
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r1 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator) r1
                java.lang.Object r3 = r5.L$1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r3 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator) r3
                java.lang.Object r4 = r5.L$0
                Fj.k r4 = (Fj.k) r4
                p020ai.r.b(r6)
                goto L51
            L19:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L21:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                Fj.k r6 = (Fj.k) r6
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r1 = r5.this$0
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r1 = r1.begin()
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r3 = r5.this$0
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r3 = r3.end()
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L38:
                boolean r6 = r3.equalTo(r1)
                if (r6 != 0) goto L56
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r6 = r3.get()
                r5.L$0 = r4
                r5.L$1 = r3
                r5.L$2 = r1
                r5.label = r2
                fi.a r6 = r4.a(r6, r5)
                if (r6 != r0) goto L51
                return r0
            L51:
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r3 = r3.increment()
                goto L38
            L56:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public HTTPCookieVector() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private final native void allocate();

    public final Fj.i<com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl> asSequence() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator begin();

    @org.bytedeco.javacpp.annotation.Name({"emplace_back"})
    public final native void emplaceBack(@org.bytedeco.javacpp.annotation.ByRef(true) @org.bytedeco.javacpp.annotation.UniquePtr @org.bytedeco.javacpp.annotation.Cast({"", "", "std::unique_ptr<AMSCore::HTTPCookie>&&"}) @org.bytedeco.javacpp.annotation.StdMove com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator end();

    public final native void reserve(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);
}
