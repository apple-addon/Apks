package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/BagUtils.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0087 ¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils;", "", "<init>", "()V", "createChangeObserver", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;", "callback", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;", "createInvalidateObserver", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;", "StringSet", "Changes", "Callback", "ChangeObserver", "ChangeObserverToken", "InvalidateCallback", "InvalidatedObserver", "InvalidatedObserverToken", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BagUtils {
    public static final com.apple.mediaservices.amskit.bindings.BagUtils INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0012\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "changes", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class Callback extends org.bytedeco.javacpp.FunctionPointer {
        public Callback() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();

        public void call(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "BagService::Changes"}) com.apple.mediaservices.amskit.bindings.BagUtils.Changes r1) {
                r0 = this;
                java.lang.String r0 = "changes"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::BagService::ChangedObserver"})
    public static final class ChangeObserver extends org.bytedeco.javacpp.Pointer {
        public ChangeObserver() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086 J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;", "Lorg/bytedeco/javacpp/Pointer;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "reset", "", "close", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::BagService::ChangedObserverToken"})
    public static final class ChangeObserverToken extends org.bytedeco.javacpp.Pointer implements java.lang.AutoCloseable {
        public ChangeObserverToken() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // org.bytedeco.javacpp.Pointer, java.lang.AutoCloseable
        public void close() {
                r0 = this;
                r0.reset()
                return
        }

        public final native void reset();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "changedKeys", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;", "addedKeys", "removedKeys", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::BagService::Changes"})
    public static final class Changes extends org.bytedeco.javacpp.Pointer {
        public Changes() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"addedKeys"})
        public final native com.apple.mediaservices.amskit.bindings.BagUtils.StringSet addedKeys();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"changedKeys"})
        public final native com.apple.mediaservices.amskit.bindings.BagUtils.StringSet changedKeys();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"removedKeys"})
        public final native com.apple.mediaservices.amskit.bindings.BagUtils.StringSet removedKeys();
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class InvalidateCallback extends org.bytedeco.javacpp.FunctionPointer {
        public InvalidateCallback() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();

        public void call() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::BagService::InvalidatedObserver"})
    public static final class InvalidatedObserver extends org.bytedeco.javacpp.Pointer {
        public InvalidatedObserver() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086 J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;", "Lorg/bytedeco/javacpp/Pointer;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "reset", "", "close", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::BagService::InvalidatedObserverToken"})
    public static final class InvalidatedObserverToken extends org.bytedeco.javacpp.Pointer implements java.lang.AutoCloseable {
        public InvalidatedObserverToken() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // org.bytedeco.javacpp.Pointer, java.lang.AutoCloseable
        public void close() {
                r0 = this;
                r0.reset()
                return
        }

        public final native void reset();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0006H\u0083 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0083 ¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "allocate", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet$Iterator;", "begin", "()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet$Iterator;", "end", "", "string", "insert", "(Ljava/lang/String;)V", "LFj/i;", "asSequence", "()LFj/i;", "Iterator", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"std::unordered_set<std::string>"})
    public static final class StringSet extends org.bytedeco.javacpp.Pointer {

        /* JADX INFO: compiled from: MusicApp */
        @org.bytedeco.javacpp.annotation.NoOffset
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u0000H\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "p", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "()V", "increment", "isEqual", "", "it", "get", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @org.bytedeco.javacpp.annotation.Name({"iterator"})
        public static final class Iterator extends org.bytedeco.javacpp.Pointer {
            public Iterator() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public Iterator(org.bytedeco.javacpp.Pointer r2) {
                    r1 = this;
                    java.lang.String r0 = "p"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>(r2)
                    return
            }

            @org.bytedeco.javacpp.annotation.Const
            @org.bytedeco.javacpp.annotation.Name({"operator *"})
            @org.bytedeco.javacpp.annotation.StdString
            public final native java.lang.String get();

            @org.bytedeco.javacpp.annotation.ByRef
            @org.bytedeco.javacpp.annotation.Name({"operator ++"})
            public final native com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator increment();

            @org.bytedeco.javacpp.annotation.Name({"operator =="})
            public final native boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator r1);
        }

        public StringSet() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator access$begin(com.apple.mediaservices.amskit.bindings.BagUtils.StringSet r0) {
                com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$Iterator r0 = r0.begin()
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator access$end(com.apple.mediaservices.amskit.bindings.BagUtils.StringSet r0) {
                com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$Iterator r0 = r0.end()
                return r0
        }

        private final native void allocate();

        @org.bytedeco.javacpp.annotation.ByVal
        private final native com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator begin();

        @org.bytedeco.javacpp.annotation.ByVal
        private final native com.apple.mediaservices.amskit.bindings.BagUtils.StringSet.Iterator end();

        public final Fj.i<java.lang.String> asSequence() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$asSequence$1 r0 = new com.apple.mediaservices.amskit.bindings.BagUtils$StringSet$asSequence$1
                r1 = 0
                r0.<init>(r2, r1)
                Fj.l r2 = new Fj.l
                r2.<init>(r0)
                return r2
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public final native void insert(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
    }

    static {
            com.apple.mediaservices.amskit.bindings.BagUtils r0 = new com.apple.mediaservices.amskit.bindings.BagUtils
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.BagUtils.INSTANCE = r0
            return
    }

    private BagUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.BagUtils.ChangeObserver createChangeObserver(com.apple.mediaservices.amskit.bindings.BagUtils.Callback r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.BagUtils.InvalidatedObserver createInvalidateObserver(com.apple.mediaservices.amskit.bindings.BagUtils.InvalidateCallback r0);
}
