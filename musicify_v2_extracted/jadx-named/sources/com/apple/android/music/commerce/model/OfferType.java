package com.apple.android.music.commerce.model;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/OfferType;", "", "offerType", "", "<init>", "(Ljava/lang/String;II)V", "getOfferType", "()I", "NO_OFFER", "FREE_TRIAL", "INTRO_OFFER", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum OfferType {
    NO_OFFER(0),
    FREE_TRIAL(1),
    INTRO_OFFER(2);

    private final int offerType;
    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/OfferType$Companion;", "", "<init>", "()V", "getOffer", "Lcom/apple/android/music/commerce/model/OfferType;", "offerId", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final OfferType getOffer(int offerId) {
            OfferType offerType = OfferType.NO_OFFER;
            for (OfferType offerType2 : OfferType.values()) {
                if (offerType2.getOfferType() == offerId) {
                    offerType = offerType2;
                }
            }
            return offerType;
        }

        private Companion() {
        }
    }

    OfferType(int i10) {
        this.offerType = i10;
    }

    public static InterfaceC18961a<OfferType> getEntries() {
        return $ENTRIES;
    }

    public final int getOfferType() {
        return this.offerType;
    }
}
