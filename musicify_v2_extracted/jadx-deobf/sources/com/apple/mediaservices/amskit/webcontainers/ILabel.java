package com.apple.mediaservices.amskit.webcontainers;

import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u000eR\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "Lcom/apple/mediaservices/amskit/webcontainers/IControl;", MimeTypes.BASE_TYPE_TEXT, "", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textAlignment", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "getTextAlignment", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "setTextAlignment", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V", "TextAlignment", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ILabel extends IControl {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue$AMSKit_fullRelease", "()I", "Natural", "Left", "Center", "Right", "Justified", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum TextAlignment {
        Natural(0),
        Left(1),
        Center(2),
        Right(3),
        Justified(4);

        private final int value;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment$Companion;", "", "<init>", "()V", "fromInt", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "value", "", "fromInt$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final TextAlignment fromInt$AMSKit_fullRelease(int value) {
                for (TextAlignment textAlignment : TextAlignment.getEntries()) {
                    if (textAlignment.getValue() == value) {
                        return textAlignment;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        TextAlignment(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<TextAlignment> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    String getText();

    TextAlignment getTextAlignment();

    void setText(String str);

    void setTextAlignment(TextAlignment textAlignment);
}
