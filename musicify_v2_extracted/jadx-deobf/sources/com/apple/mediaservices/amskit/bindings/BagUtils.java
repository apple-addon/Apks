package com.apple.mediaservices.amskit.bindings;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p128Fj.C1463l;
import p128Fj.InterfaceC1460i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/BagUtils.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0087 ¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils;", "", "<init>", "()V", "createChangeObserver", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;", "callback", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;", "createInvalidateObserver", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;", "StringSet", "Changes", "Callback", "ChangeObserver", "ChangeObserverToken", "InvalidateCallback", "InvalidatedObserver", "InvalidatedObserverToken", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagUtils {
    public static final BagUtils INSTANCE = new BagUtils();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0012\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "changes", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static class Callback extends FunctionPointer {
        public Callback() {
            allocate();
        }

        private final native void allocate();

        public void call(@ByVal @Cast({"", "BagService::Changes"}) Changes changes) {
            C19981l.m26525g(changes, "changes");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AMSCore::BagService::ChangedObserver"})
    public static final class ChangeObserver extends Pointer {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086 J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;", "Lorg/bytedeco/javacpp/Pointer;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "reset", "", "close", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AMSCore::BagService::ChangedObserverToken"})
    public static final class ChangeObserverToken extends Pointer implements AutoCloseable {
        @Override // org.bytedeco.javacpp.Pointer, java.lang.AutoCloseable
        public void close() {
            reset();
        }

        public final native void reset();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "changedKeys", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;", "addedKeys", "removedKeys", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AMSCore::BagService::Changes"})
    public static final class Changes extends Pointer {
        @ByRef
        @MemberGetter
        @Name({"addedKeys"})
        public final native StringSet addedKeys();

        @ByRef
        @MemberGetter
        @Name({"changedKeys"})
        public final native StringSet changedKeys();

        @ByRef
        @MemberGetter
        @Name({"removedKeys"})
        public final native StringSet removedKeys();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AMSCore::BagService::InvalidatedObserver"})
    public static final class InvalidatedObserver extends Pointer {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086 J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;", "Lorg/bytedeco/javacpp/Pointer;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "reset", "", "close", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AMSCore::BagService::InvalidatedObserverToken"})
    public static final class InvalidatedObserverToken extends Pointer implements AutoCloseable {
        @Override // org.bytedeco.javacpp.Pointer, java.lang.AutoCloseable
        public void close() {
            reset();
        }

        public final native void reset();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0006H\u0083 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0083 ¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "allocate", "Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet$Iterator;", "begin", "()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet$Iterator;", TtmlNode.END, "", "string", "insert", "(Ljava/lang/String;)V", "LFj/i;", "asSequence", "()LFj/i;", "Iterator", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"std::unordered_set<std::string>"})
    public static final class StringSet extends Pointer {

        /* JADX INFO: compiled from: MusicApp */
        @NoOffset
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u0000H\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "p", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "()V", "increment", "isEqual", "", "it", "get", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        @Name({"iterator"})
        public static final class Iterator extends Pointer {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Iterator(Pointer p8) {
                super(p8);
                C19981l.m26525g(p8, "p");
            }

            @Const
            @Name({"operator *"})
            @StdString
            public final native String get();

            @ByRef
            @Name({"operator ++"})
            public final native Iterator increment();

            @Name({"operator =="})
            public final native boolean isEqual(@ByRef Iterator it);

            public Iterator() {
            }
        }

        public StringSet() {
            allocate();
        }

        private final native void allocate();

        /* JADX INFO: Access modifiers changed from: private */
        @ByVal
        public final native Iterator begin();

        /* JADX INFO: Access modifiers changed from: private */
        @ByVal
        public final native Iterator end();

        public final InterfaceC1460i<String> asSequence() {
            return new C1463l(new BagUtils$StringSet$asSequence$1(this, null));
        }

        @ByVal
        public final native void insert(@StdString String string);
    }

    private BagUtils() {
    }

    @ByVal
    public static final native ChangeObserver createChangeObserver(Callback callback);

    @ByVal
    public static final native InvalidatedObserver createInvalidateObserver(InvalidateCallback callback);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static class InvalidateCallback extends FunctionPointer {
        public InvalidateCallback() {
            allocate();
        }

        private final native void allocate();

        public void call() {
        }
    }
}
