package com.apple.mediaservices.amskit.urlhandling;

import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.google.android.gms.internal.measurement.C17167h0;
import java.net.URL;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p100Ec.C1058a;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;", "", "<init>", "()V", "match", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;", "url", "Ljava/net/URL;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "Type", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class URLPatternMatcher {
    public static final URLPatternMatcher INSTANCE = new URLPatternMatcher();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Dynamic", "Web", "WebLegacy", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        Dynamic(AppleMediaServicesCore.Type.dynamic.value),
        Web(AppleMediaServicesCore.Type.web.value),
        WebLegacy(AppleMediaServicesCore.Type.webLegacy.value);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final byte value;

        Type(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    private URLPatternMatcher() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type match$lambda$1(Byte b10) {
        for (Type type : Type.getEntries()) {
            if (type.getValue() == b10.byteValue()) {
                return type;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final Expected<Type> match(URL url, Bag bag) {
        C19981l.m26525g(url, "url");
        C19981l.m26525g(bag, "bag");
        return ExpectedKt.map(AppleMediaServicesCore.match(AMSURLKt.toAMSURL(url), ((BagImpl) bag).getBag()).toExpected(), new C1058a(0));
    }
}
