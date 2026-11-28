package com.apple.mediaservices.amskit.ratings;

import com.google.android.gms.internal.measurement.C17167h0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;", "", "native", "", "<init>", "(Ljava/lang/String;IB)V", "getNative$AMSKit_fullRelease", "()B", "Video", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum AgeGroupContentPolicyMediaType {
    Video((byte) 0);

    private final byte native;
    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType$Companion;", "", "<init>", "()V", "fromNative", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;", "value", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AgeGroupContentPolicyMediaType fromNative(byte value) {
            for (AgeGroupContentPolicyMediaType ageGroupContentPolicyMediaType : AgeGroupContentPolicyMediaType.getEntries()) {
                if (ageGroupContentPolicyMediaType.getNative() == value) {
                    return ageGroupContentPolicyMediaType;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        private Companion() {
        }
    }

    AgeGroupContentPolicyMediaType(byte b10) {
        this.native = b10;
    }

    public static InterfaceC18961a<AgeGroupContentPolicyMediaType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
    public final byte getNative() {
        return this.native;
    }
}
