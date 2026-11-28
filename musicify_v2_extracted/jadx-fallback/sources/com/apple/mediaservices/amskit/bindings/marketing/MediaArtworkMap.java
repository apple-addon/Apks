package com.apple.mediaservices.amskit.bindings.marketing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Marketing/MarketingItem.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::MarketingItem")
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002:\u0001\rB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\tH\u0087 J\u001b\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\fH\u0096\u0002¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap;", "Lorg/bytedeco/javacpp/Pointer;", "", "Lkotlin/Pair;", "", "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;", "<init>", "()V", "begin", "Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;", "end", "iterator", "", "Iterator", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaArtworkMap extends org.bytedeco.javacpp.Pointer implements java.lang.Iterable<kotlin.Pair<? extends java.lang.String, ? extends com.apple.mediaservices.amskit.bindings.MediaArtwork>>, p328pi.a {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.NoOffset
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0000H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "increment", "equalTo", "", "it", "first", "", "second", "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"iterator"})
    public static final class Iterator extends org.bytedeco.javacpp.Pointer {
        public Iterator() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"operator =="})
        public final native boolean equalTo(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"operator*().first"})
        @org.bytedeco.javacpp.annotation.StdString
        public final native java.lang.String first();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public final native com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator increment();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"operator*().second"})
        public final native com.apple.mediaservices.amskit.bindings.MediaArtwork second();
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LFj/k;", "Lkotlin/Pair;", "", "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$iterator$1", f = "MediaArtworkMap.kt", l = {40}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super kotlin.Pair<? extends java.lang.String, ? extends com.apple.mediaservices.amskit.bindings.MediaArtwork>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator $end;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator $it;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator r1, com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.AnonymousClass1> r3) {
                r0 = this;
                r0.$it = r1
                r0.$end = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$iterator$1 r0 = new com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$iterator$1
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r1 = r2.$it
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r2 = r2.$end
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super kotlin.Pair<java.lang.String, ? extends com.apple.mediaservices.amskit.bindings.MediaArtwork>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$iterator$1 r0 = (com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super kotlin.Pair<? extends java.lang.String, ? extends com.apple.mediaservices.amskit.bindings.MediaArtwork>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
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
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r5.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r6)
                goto L47
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                Fj.k r6 = (Fj.k) r6
                r1 = r6
            L21:
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r6 = r5.$it
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r3 = r5.$end
                boolean r6 = r6.equalTo(r3)
                if (r6 != 0) goto L4d
                kotlin.Pair r6 = new kotlin.Pair
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r3 = r5.$it
                java.lang.String r3 = r3.first()
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r4 = r5.$it
                com.apple.mediaservices.amskit.bindings.MediaArtwork r4 = r4.second()
                r6.<init>(r3, r4)
                r5.L$0 = r1
                r5.label = r2
                fi.a r6 = r1.a(r6, r5)
                if (r6 != r0) goto L47
                return r0
            L47:
                com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r6 = r5.$it
                r6.increment()
                goto L21
            L4d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public MediaArtworkMap() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator begin();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap.Iterator end();

    @Override // java.lang.Iterable
    public java.util.Iterator<kotlin.Pair<? extends java.lang.String, ? extends com.apple.mediaservices.amskit.bindings.MediaArtwork>> iterator() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r0 = r3.begin()
            com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$Iterator r3 = r3.end()
            com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$iterator$1 r1 = new com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap$iterator$1
            r2 = 0
            r1.<init>(r0, r3, r2)
            Fj.j r3 = com.apple.android.music.library3.librarypin.q.l(r1)
            return r3
    }
}
