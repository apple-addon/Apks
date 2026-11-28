package com.apple.mediaservices.amskit.dialoghandling;

import com.apple.mediaservices.amskit.bindings.ToStringAdaptor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B5\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u000fJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006!"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V", "keyboardType", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "isSecure", "", "placeholder", "", MimeTypes.BASE_TYPE_TEXT, "tag", "", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "()Z", "getPlaceholder", "()Ljava/lang/String;", "initialText", "getInitialText", "getTag", "()J", "getKeyboardType", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "equals", "other", "toString", "hashCode", "", "KeyboardType", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogTextField {
    private final String initialText;
    private final com.apple.mediaservices.amskit.bindings.DialogTextField internal;
    private final boolean isSecure;
    private final KeyboardType keyboardType;
    private final String placeholder;
    private final long tag;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Alphanumeric", "Email", "Numeric", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum KeyboardType {
        Alphanumeric((byte) 0),
        Email((byte) 1),
        Numeric((byte) 2);

        private final byte value;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "byte", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final KeyboardType fromByte(byte b10) {
                for (KeyboardType keyboardType : KeyboardType.getEntries()) {
                    if (keyboardType.getValue() == b10) {
                        return keyboardType;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        KeyboardType(byte b10) {
            this.value = b10;
        }

        public static final KeyboardType fromByte(byte b10) {
            return INSTANCE.fromByte(b10);
        }

        public static InterfaceC18961a<KeyboardType> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    public DialogTextField(com.apple.mediaservices.amskit.bindings.DialogTextField internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
        this.isSecure = internal.getIsSecure();
        this.placeholder = internal.getPlaceholder();
        this.initialText = internal.getInitialText();
        this.tag = internal.getTag();
        this.keyboardType = KeyboardType.INSTANCE.fromByte(internal.getKeyboardType());
    }

    public boolean equals(Object other) {
        if (other instanceof DialogTextField) {
            return this.internal.equals(((DialogTextField) other).internal);
        }
        return false;
    }

    public final String getInitialText() {
        return this.initialText;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.DialogTextField getInternal() {
        return this.internal;
    }

    public final KeyboardType getKeyboardType() {
        return this.keyboardType;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final long getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iM2292b = C1362h.m2292b(Boolean.hashCode(this.isSecure) * 31, 31, this.tag);
        String str = this.placeholder;
        int iHashCode = (iM2292b + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.initialText;
        return this.keyboardType.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    /* JADX INFO: renamed from: isSecure, reason: from getter */
    public final boolean getIsSecure() {
        return this.isSecure;
    }

    public String toString() {
        return ToStringAdaptor.toString(this.internal);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogTextField(KeyboardType keyboardType, boolean z10, String str, String str2, long j10) {
        this(new com.apple.mediaservices.amskit.bindings.DialogTextField(keyboardType.getValue(), z10, str, str2, j10));
        C19981l.m26525g(keyboardType, "keyboardType");
    }
}
