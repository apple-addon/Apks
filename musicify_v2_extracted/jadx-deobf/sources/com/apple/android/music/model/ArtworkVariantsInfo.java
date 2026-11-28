package com.apple.android.music.model;

import dk.InterfaceC18177e;
import fk.C18558k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18808c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/model/ArtworkVariantsInfo;", "Ljava/io/Serializable;", "Lcom/apple/android/music/model/ArtworkVariants;", "artworkContentMap", "<init>", "(Lcom/apple/android/music/model/ArtworkVariants;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/ArtworkVariants;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/ArtworkVariantsInfo;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/model/ArtworkVariants;", "copy", "(Lcom/apple/android/music/model/ArtworkVariants;)Lcom/apple/android/music/model/ArtworkVariantsInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/model/ArtworkVariants;", "getArtworkContentMap", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ArtworkVariantsInfo implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "ArtworkVariantsInfo";
    private final ArtworkVariants artworkContentMap;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/model/ArtworkVariantsInfo$Companion;", "", "<init>", "()V", "", "json", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "fromJsonString", "(Ljava/lang/String;)Lcom/apple/android/music/model/ArtworkVariantsInfo;", "Lbk/c;", "serializer", "()Lbk/c;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ArtworkVariantsInfo fromJsonString(String json) {
            if (json == null || json.length() == 0) {
                return null;
            }
            try {
                AbstractC18808c.a aVar = AbstractC18808c.f60459d;
                aVar.getClass();
                return (ArtworkVariantsInfo) aVar.m25051b(ArtworkVariantsInfo.INSTANCE.serializer(), json);
            } catch (Exception e10) {
                String unused = ArtworkVariantsInfo.TAG;
                e10.toString();
                return null;
            }
        }

        public final InterfaceC10091c<ArtworkVariantsInfo> serializer() {
            return ArtworkVariantsInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArtworkVariantsInfo() {
        this((ArtworkVariants) null, 1, (C19976g) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ArtworkVariantsInfo copy$default(ArtworkVariantsInfo artworkVariantsInfo, ArtworkVariants artworkVariants, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            artworkVariants = artworkVariantsInfo.artworkContentMap;
        }
        return artworkVariantsInfo.copy(artworkVariants);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(ArtworkVariantsInfo self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (!output.mo24452u0(serialDesc) && self.artworkContentMap == null) {
            return;
        }
        output.mo3434Z(serialDesc, 0, ArtworkVariants$$serializer.INSTANCE, self.artworkContentMap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ArtworkVariants getArtworkContentMap() {
        return this.artworkContentMap;
    }

    public final ArtworkVariantsInfo copy(ArtworkVariants artworkContentMap) {
        return new ArtworkVariantsInfo(artworkContentMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ArtworkVariantsInfo) && C19981l.m26521c(this.artworkContentMap, ((ArtworkVariantsInfo) other).artworkContentMap);
    }

    public final ArtworkVariants getArtworkContentMap() {
        return this.artworkContentMap;
    }

    public int hashCode() {
        ArtworkVariants artworkVariants = this.artworkContentMap;
        if (artworkVariants == null) {
            return 0;
        }
        return artworkVariants.hashCode();
    }

    public String toString() {
        return "ArtworkVariantsInfo(artworkContentMap=" + this.artworkContentMap + ")";
    }

    public /* synthetic */ ArtworkVariantsInfo(int i10, ArtworkVariants artworkVariants, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.artworkContentMap = null;
        } else {
            this.artworkContentMap = artworkVariants;
        }
    }

    public ArtworkVariantsInfo(ArtworkVariants artworkVariants) {
        this.artworkContentMap = artworkVariants;
    }

    public /* synthetic */ ArtworkVariantsInfo(ArtworkVariants artworkVariants, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : artworkVariants);
    }
}
