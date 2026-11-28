package com.apple.android.music.playback.drm.model;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0019¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/model/PersistentKeyData;", "", "Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", TtmlNode.TAG_METADATA, "", "persistentKey", "<init>", "(Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/model/PersistentKeyData;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/model/PersistentKeyData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", "getMetadata", "Ljava/lang/String;", "getPersistentKey", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class PersistentKeyData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PersistentKeyMetadata metadata;
    private final String persistentKey;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/model/PersistentKeyData$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/model/PersistentKeyData;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<PersistentKeyData> serializer() {
            return PersistentKeyData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PersistentKeyData() {
        this((PersistentKeyMetadata) null, (String) (0 == true ? 1 : 0), 3, (C19976g) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ PersistentKeyData copy$default(PersistentKeyData persistentKeyData, PersistentKeyMetadata persistentKeyMetadata, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            persistentKeyMetadata = persistentKeyData.metadata;
        }
        if ((i10 & 2) != 0) {
            str = persistentKeyData.persistentKey;
        }
        return persistentKeyData.copy(persistentKeyMetadata, str);
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(PersistentKeyData self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.metadata != null) {
            output.mo3434Z(serialDesc, 0, PersistentKeyMetadata$$serializer.INSTANCE, self.metadata);
        }
        if (!output.mo24452u0(serialDesc) && self.persistentKey == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.persistentKey);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PersistentKeyMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPersistentKey() {
        return this.persistentKey;
    }

    public final PersistentKeyData copy(PersistentKeyMetadata metadata, String persistentKey) {
        return new PersistentKeyData(metadata, persistentKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentKeyData)) {
            return false;
        }
        PersistentKeyData persistentKeyData = (PersistentKeyData) other;
        return C19981l.m26521c(this.metadata, persistentKeyData.metadata) && C19981l.m26521c(this.persistentKey, persistentKeyData.persistentKey);
    }

    public final PersistentKeyMetadata getMetadata() {
        return this.metadata;
    }

    public final String getPersistentKey() {
        return this.persistentKey;
    }

    public int hashCode() {
        PersistentKeyMetadata persistentKeyMetadata = this.metadata;
        int iHashCode = (persistentKeyMetadata == null ? 0 : persistentKeyMetadata.hashCode()) * 31;
        String str = this.persistentKey;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PersistentKeyData(metadata=" + this.metadata + ", persistentKey=" + this.persistentKey + ")";
    }

    public /* synthetic */ PersistentKeyData(int i10, PersistentKeyMetadata persistentKeyMetadata, String str, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.metadata = null;
        } else {
            this.metadata = persistentKeyMetadata;
        }
        if ((i10 & 2) == 0) {
            this.persistentKey = null;
        } else {
            this.persistentKey = str;
        }
    }

    public PersistentKeyData(PersistentKeyMetadata persistentKeyMetadata, String str) {
        this.metadata = persistentKeyMetadata;
        this.persistentKey = str;
    }

    public /* synthetic */ PersistentKeyData(PersistentKeyMetadata persistentKeyMetadata, String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : persistentKeyMetadata, (i10 & 2) != 0 ? null : str);
    }
}
