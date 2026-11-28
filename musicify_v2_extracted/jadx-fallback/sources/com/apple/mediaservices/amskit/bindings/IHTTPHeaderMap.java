package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/HTTPHeaderMap.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0083 ¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0083 ¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rH\u0086 ¢\u0006\u0004\b\u000e\u0010\u0003J$\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00150\u0012¢\u0006\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "key", "Lcom/apple/mediaservices/amskit/bindings/IteratorPair;", "equalRange", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IteratorPair;", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "begin", "()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "end", "", "allocate", "value", "emplace", "(Ljava/lang/String;Ljava/lang/String;)V", "LFj/i;", "asSequence", "(Ljava/lang/String;)LFj/i;", "Lkotlin/Pair;", "()LFj/i;", "Companion", "Iterator", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IHTTPHeaderMap extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;", "", "<init>", "()V", "LFj/i;", "Lkotlin/Pair;", "", "sequence", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "fromSequence$AMSKit_fullRelease", "(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "fromSequence", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "begin", "end", "iteratorToSequence$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)LFj/i;", "iteratorToSequence", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap fromSequence$AMSKit_fullRelease(Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r3) {
                r2 = this;
                java.lang.String r2 = "sequence"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r2 = new com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap
                r2.<init>()
                java.util.Iterator r3 = r3.iterator()
            Le:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L2a
                java.lang.Object r0 = r3.next()
                kotlin.Pair r0 = (kotlin.Pair) r0
                java.lang.Object r1 = r0.component1()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r0 = r0.component2()
                java.lang.String r0 = (java.lang.String) r0
                r2.emplace(r1, r0)
                goto Le
            L2a:
                return r2
        }

        public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> iteratorToSequence$AMSKit_fullRelease(com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator r2, com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator r3) {
                r1 = this;
                java.lang.String r1 = "begin"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "end"
                kotlin.jvm.internal.l.g(r3, r1)
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1 r1 = new com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1
                r0 = 0
                r1.<init>(r2, r3, r0)
                Fj.l r2 = new Fj.l
                r2.<init>(r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.NoOffset
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0000H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\tH\u0087 ¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "increment", "isEqual", "", "it", "first", "", "second", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"iterator"})
    public static final class Iterator extends org.bytedeco.javacpp.Pointer {
        public Iterator() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"operator*().first"})
        @org.bytedeco.javacpp.annotation.StdString
        public final native java.lang.String first();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator increment();

        @org.bytedeco.javacpp.annotation.Name({"operator =="})
        public final native boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator r1);

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"operator*().second"})
        @org.bytedeco.javacpp.annotation.StdString
        public final native java.lang.String second();
    }

    static {
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion r0 = new com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion = r0
            return
    }

    public IHTTPHeaderMap() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private static final java.lang.String asSequence$lambda$1$lambda$0(kotlin.Pair r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    @org.bytedeco.javacpp.annotation.ByVal
    private final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator begin();

    @org.bytedeco.javacpp.annotation.ByVal
    private final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator end();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"equal_range"})
    private final native com.apple.mediaservices.amskit.bindings.IteratorPair equalRange(java.lang.String r1);

    public static /* synthetic */ java.lang.String u(kotlin.Pair r0) {
            java.lang.String r0 = asSequence$lambda$1$lambda$0(r0)
            return r0
    }

    public final native void allocate();

    public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> asSequence() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion r0 = com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r2.begin()
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r2 = r2.end()
            Fj.i r2 = r0.iteratorToSequence$AMSKit_fullRelease(r1, r2)
            return r2
    }

    public final Fj.i<java.lang.String> asSequence(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.IteratorPair r2 = r2.equalRange(r3)
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion r3 = com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion     // Catch: java.lang.Throwable -> L25
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r0 = r2.first()     // Catch: java.lang.Throwable -> L25
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Iterator r1 = r2.second()     // Catch: java.lang.Throwable -> L25
            Fj.i r3 = r3.iteratorToSequence$AMSKit_fullRelease(r0, r1)     // Catch: java.lang.Throwable -> L25
            C9.d r0 = new C9.d     // Catch: java.lang.Throwable -> L25
            r1 = 3
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L25
            Fj.x r3 = Fj.t.H(r3, r0)     // Catch: java.lang.Throwable -> L25
            r2.close()
            return r3
        L25:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L27
        L27:
            r0 = move-exception
            N5.b0.b(r2, r3)
            throw r0
    }

    public final native void emplace(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);
}
