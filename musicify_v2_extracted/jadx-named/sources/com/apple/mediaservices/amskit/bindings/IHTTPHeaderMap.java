package com.apple.mediaservices.amskit.bindings;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p053C9.C0588d;
import p128Fj.C1463l;
import p128Fj.C1471t;
import p128Fj.C1475x;
import p128Fj.InterfaceC1460i;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/HTTPHeaderMap.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0083 ¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0083 ¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rH\u0086 ¢\u0006\u0004\b\u000e\u0010\u0003J$\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00150\u0012¢\u0006\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "key", "Lcom/apple/mediaservices/amskit/bindings/IteratorPair;", "equalRange", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IteratorPair;", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "begin", "()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", TtmlNode.END, "", "allocate", "value", "emplace", "(Ljava/lang/String;Ljava/lang/String;)V", "LFj/i;", "asSequence", "(Ljava/lang/String;)LFj/i;", "Lkotlin/Pair;", "()LFj/i;", "Companion", "Iterator", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IHTTPHeaderMap extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;", "", "<init>", "()V", "LFj/i;", "Lkotlin/Pair;", "", "sequence", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "fromSequence$AMSKit_fullRelease", "(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "fromSequence", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "begin", TtmlNode.END, "iteratorToSequence$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)LFj/i;", "iteratorToSequence", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final IHTTPHeaderMap fromSequence$AMSKit_fullRelease(InterfaceC1460i<Pair<String, String>> sequence) {
            C19981l.m26525g(sequence, "sequence");
            IHTTPHeaderMap iHTTPHeaderMap = new IHTTPHeaderMap();
            for (Pair<String, String> pair : sequence) {
                iHTTPHeaderMap.emplace(pair.component1(), pair.component2());
            }
            return iHTTPHeaderMap;
        }

        public final InterfaceC1460i<Pair<String, String>> iteratorToSequence$AMSKit_fullRelease(Iterator begin, Iterator end) {
            C19981l.m26525g(begin, "begin");
            C19981l.m26525g(end, "end");
            return new C1463l(new IHTTPHeaderMap$Companion$iteratorToSequence$1(begin, end, null));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @NoOffset
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0000H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\tH\u0087 ¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "increment", "isEqual", "", "it", "first", "", "second", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"iterator"})
    public static final class Iterator extends Pointer {
        @MemberGetter
        @Name({"operator*().first"})
        @StdString
        public final native String first();

        @ByRef
        @Name({"operator ++"})
        public final native Iterator increment();

        @Name({"operator =="})
        public final native boolean isEqual(@ByRef Iterator it);

        @MemberGetter
        @Name({"operator*().second"})
        @StdString
        public final native String second();
    }

    public IHTTPHeaderMap() {
        allocate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String asSequence$lambda$1$lambda$0(Pair it) {
        C19981l.m26525g(it, "it");
        return (String) it.getSecond();
    }

    @ByVal
    private final native Iterator begin();

    @ByVal
    private final native Iterator end();

    @ByVal
    @Name({"equal_range"})
    private final native IteratorPair equalRange(String key);

    public final native void allocate();

    public final InterfaceC1460i<String> asSequence(String key) throws Exception {
        C19981l.m26525g(key, "key");
        IteratorPair iteratorPairEqualRange = equalRange(key);
        try {
            C1475x c1475xM2516H = C1471t.m2516H(INSTANCE.iteratorToSequence$AMSKit_fullRelease(iteratorPairEqualRange.first(), iteratorPairEqualRange.second()), new C0588d(3));
            iteratorPairEqualRange.close();
            return c1475xM2516H;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(iteratorPairEqualRange, th2);
                throw th3;
            }
        }
    }

    public final native void emplace(@StdString String key, @StdString String value);

    public final InterfaceC1460i<Pair<String, String>> asSequence() {
        return INSTANCE.iteratorToSequence$AMSKit_fullRelease(begin(), end());
    }
}
