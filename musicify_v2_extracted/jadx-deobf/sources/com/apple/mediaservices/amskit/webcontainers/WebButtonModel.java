package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018¨\u0006\""}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;", "", "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;)V", "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", "Lkotlin/Function0;", "", "action", "Loi/a;", "getAction", "()Loi/a;", "", "isBold", "Z", "()Z", "isEnabled", "", "accessibilityLabel", "Ljava/lang/String;", "getAccessibilityLabel", "()Ljava/lang/String;", "getSystemImageName", "systemImageName", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", TtmlNode.TAG_STYLE, "getTitle", "title", "Style", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebButtonModel {
    private final String accessibilityLabel;
    private final InterfaceC21222a<Unit> action;
    private final com.apple.mediaservices.amskit.bindings.WebButtonModel internal;
    private final boolean isBold;
    private final boolean isEnabled;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue", "()B", "Default", "Destructive", "Cancel", "Dismiss", "DismissCompact", "Payment", "Help", "Primary", "Secondary", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Style {
        Default((byte) 0),
        Destructive((byte) 1),
        Cancel((byte) 2),
        Dismiss((byte) 3),
        DismissCompact((byte) 4),
        Payment((byte) 5),
        Help((byte) 6),
        Primary((byte) 7),
        Secondary((byte) 8);

        private final byte value;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "value", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Style fromByte(byte value) {
                Style next;
                Iterator<Style> it = Style.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (next.getValue() != value);
                Style style = next;
                return style == null ? Style.Default : style;
            }

            private Companion() {
            }
        }

        Style(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<Style> getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    public WebButtonModel(com.apple.mediaservices.amskit.bindings.WebButtonModel internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
        this.action = new WebButtonModel$action$1(internal.getViewAction());
        this.isBold = internal.getIsBold();
        this.isEnabled = internal.getIsEnabled();
        this.accessibilityLabel = BytePointerUtilsKt.stringOrEmpty(internal.getAccessibilityLabel());
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final InterfaceC21222a<Unit> getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebButtonModel getInternal() {
        return this.internal;
    }

    public final Style getStyle() {
        return Style.INSTANCE.fromByte(this.internal.getStyle());
    }

    public final String getSystemImageName() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getSystemImageName());
    }

    public final String getTitle() {
        String title = this.internal.getTitle();
        return title == null ? "" : title;
    }

    /* JADX INFO: renamed from: isBold, reason: from getter */
    public final boolean getIsBold() {
        return this.isBold;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }
}
