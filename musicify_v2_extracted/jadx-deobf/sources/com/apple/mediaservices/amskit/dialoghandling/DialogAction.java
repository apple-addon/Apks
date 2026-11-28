package com.apple.mediaservices.amskit.dialoghandling;

import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.DeepLinkOptional;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import java.net.URL;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p279N5.C3874b0;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\nB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\rJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\bJ\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001a\u001a\u00020\bR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogAction;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogActionBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V", "title", "", "targetIdForMetrics", "(Ljava/lang/String;Ljava/lang/String;)V", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;Ljava/lang/String;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogAction;", "getDeepLink", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;", "getIdentifier", "getStyle", "getTitle", "getUserInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setDeepLink", "", "deepLink", "getTargetId", "Style", "DeepLink", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogAction {
    private final com.apple.mediaservices.amskit.bindings.DialogAction internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR$\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;", "Lcom/apple/mediaservices/amskit/dialoghandling/DeepLinkBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V", "url", "Ljava/net/URL;", "behavior", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;", "inferDestination", "", "value", "getUrl", "()Ljava/net/URL;", "setUrl", "(Ljava/net/URL;)V", "getBehavior", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;", "setBehavior", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V", "Behavior", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DeepLink {
        private final com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "None", "InferDestination", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public enum Behavior {
            None((byte) 0),
            InferDestination((byte) 1);

            private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
            private final byte value;

            Behavior(byte b10) {
                this.value = b10;
            }

            public static InterfaceC18961a<Behavior> getEntries() {
                return $ENTRIES;
            }

            /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
            public final byte getValue() {
                return this.value;
            }
        }

        public DeepLink(com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink internal) {
            C19981l.m26525g(internal, "internal");
            this.internal = internal;
        }

        public final Behavior getBehavior() {
            for (Behavior behavior : Behavior.getEntries()) {
                if (this.internal.behavior() == behavior.getValue()) {
                    return behavior;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink getInternal() {
            return this.internal;
        }

        public final URL getUrl() {
            return new URL(this.internal.url().getStringRepresentation());
        }

        public final boolean inferDestination() {
            return this.internal.inferDestination();
        }

        public final void setBehavior(Behavior value) {
            C19981l.m26525g(value, "value");
            this.internal.behavior(value.getValue());
        }

        public final void setUrl(URL value) {
            C19981l.m26525g(value, "value");
            this.internal.url(AMSURLKt.toAMSURL(value));
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public DeepLink(URL url, Behavior behavior) {
            this(new com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink(AMSURLKt.toAMSURL(url), behavior.getValue()));
            C19981l.m26525g(url, "url");
            C19981l.m26525g(behavior, "behavior");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Cancel", "Destructive", "Normal", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Style {
        Cancel((byte) 0),
        Destructive((byte) 1),
        Normal((byte) 2);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final byte value;

        Style(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<Style> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    public DialogAction(com.apple.mediaservices.amskit.bindings.DialogAction internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final DeepLink getDeepLink() {
        DeepLinkOptional deepLink = this.internal.getDeepLink();
        if (!deepLink.has_value()) {
            return null;
        }
        com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink deepLink2 = deepLink.get();
        C19981l.m26524f(deepLink2, "get(...)");
        return new DeepLink(deepLink2);
    }

    public final String getIdentifier() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getIdentifier());
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.DialogAction getInternal() {
        return this.internal;
    }

    public final Style getStyle() {
        for (Style style : Style.getEntries()) {
            if (style.getValue() == this.internal.getStyle()) {
                return style;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final String getTargetId() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getTargetId());
    }

    public final String getTitle() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getTitle());
    }

    public final AMSAnyMap getUserInfo() {
        return this.internal.getUserInfo().wrap();
    }

    public final void setDeepLink(DeepLink deepLink) {
        this.internal.setDeepLink(deepLink != null ? new DeepLinkOptional(deepLink.getInternal()) : new DeepLinkOptional());
    }

    public DialogAction(String title, String targetIdForMetrics) throws Exception {
        C19981l.m26525g(title, "title");
        C19981l.m26525g(targetIdForMetrics, "targetIdForMetrics");
        StringView.Companion companion = StringView.INSTANCE;
        BytePointer bytePointer = new BytePointer(title);
        try {
            StringView stringView = new StringView(bytePointer, title.length(), null);
            try {
                com.apple.mediaservices.amskit.bindings.DialogAction dialogAction = new com.apple.mediaservices.amskit.bindings.DialogAction(stringView, targetIdForMetrics);
                stringView.close();
                bytePointer.close();
                this(dialogAction);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(stringView, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C3874b0.m5957b(bytePointer, th4);
                throw th5;
            }
        }
    }

    public DialogAction(String title, Style style, String targetIdForMetrics) throws Exception {
        C19981l.m26525g(title, "title");
        C19981l.m26525g(style, "style");
        C19981l.m26525g(targetIdForMetrics, "targetIdForMetrics");
        StringView.Companion companion = StringView.INSTANCE;
        BytePointer bytePointer = new BytePointer(title);
        try {
            StringView stringView = new StringView(bytePointer, title.length(), null);
            try {
                com.apple.mediaservices.amskit.bindings.DialogAction dialogAction = new com.apple.mediaservices.amskit.bindings.DialogAction(stringView, style.getValue(), targetIdForMetrics);
                stringView.close();
                bytePointer.close();
                this(dialogAction);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(stringView, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C3874b0.m5957b(bytePointer, th4);
                throw th5;
            }
        }
    }
}
