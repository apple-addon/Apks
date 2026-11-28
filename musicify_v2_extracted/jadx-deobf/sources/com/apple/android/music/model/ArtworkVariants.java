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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J@\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0018R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010(\u0012\u0004\b-\u0010+\u001a\u0004\b,\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b/\u0010+\u001a\u0004\b.\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010(\u0012\u0004\b1\u0010+\u001a\u0004\b0\u0010\u0018¨\u00064"}, m26487d2 = {"Lcom/apple/android/music/model/ArtworkVariants;", "Ljava/io/Serializable;", "Lcom/apple/android/music/model/ArtworkVariant;", "motionSquare", "staticSquare", "static3x4", "motion3x4", "<init>", "(Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/ArtworkVariants;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/model/ArtworkVariant;", "component2", "component3", "component4", "copy", "(Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;Lcom/apple/android/music/model/ArtworkVariant;)Lcom/apple/android/music/model/ArtworkVariants;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/model/ArtworkVariant;", "getMotionSquare", "getMotionSquare$annotations", "()V", "getStaticSquare", "getStaticSquare$annotations", "getStatic3x4", "getStatic3x4$annotations", "getMotion3x4", "getMotion3x4$annotations", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ArtworkVariants implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ArtworkVariant motion3x4;
    private final ArtworkVariant motionSquare;
    private final ArtworkVariant static3x4;
    private final ArtworkVariant staticSquare;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/ArtworkVariants$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/ArtworkVariants;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ArtworkVariants> serializer() {
            return ArtworkVariants$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ArtworkVariants() {
        this((ArtworkVariant) null, (ArtworkVariant) null, (ArtworkVariant) null, (ArtworkVariant) null, 15, (C19976g) null);
    }

    public static /* synthetic */ ArtworkVariants copy$default(ArtworkVariants artworkVariants, ArtworkVariant artworkVariant, ArtworkVariant artworkVariant2, ArtworkVariant artworkVariant3, ArtworkVariant artworkVariant4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            artworkVariant = artworkVariants.motionSquare;
        }
        if ((i10 & 2) != 0) {
            artworkVariant2 = artworkVariants.staticSquare;
        }
        if ((i10 & 4) != 0) {
            artworkVariant3 = artworkVariants.static3x4;
        }
        if ((i10 & 8) != 0) {
            artworkVariant4 = artworkVariants.motion3x4;
        }
        return artworkVariants.copy(artworkVariant, artworkVariant2, artworkVariant3, artworkVariant4);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(ArtworkVariants self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.motionSquare != null) {
            output.mo3434Z(serialDesc, 0, ArtworkVariant$$serializer.INSTANCE, self.motionSquare);
        }
        if (output.mo24452u0(serialDesc) || self.staticSquare != null) {
            output.mo3434Z(serialDesc, 1, ArtworkVariant$$serializer.INSTANCE, self.staticSquare);
        }
        if (output.mo24452u0(serialDesc) || self.static3x4 != null) {
            output.mo3434Z(serialDesc, 2, ArtworkVariant$$serializer.INSTANCE, self.static3x4);
        }
        if (!output.mo24452u0(serialDesc) && self.motion3x4 == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, ArtworkVariant$$serializer.INSTANCE, self.motion3x4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ArtworkVariant getMotionSquare() {
        return this.motionSquare;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArtworkVariant getStaticSquare() {
        return this.staticSquare;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ArtworkVariant getStatic3x4() {
        return this.static3x4;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ArtworkVariant getMotion3x4() {
        return this.motion3x4;
    }

    public final ArtworkVariants copy(ArtworkVariant motionSquare, ArtworkVariant staticSquare, ArtworkVariant static3x4, ArtworkVariant motion3x4) {
        return new ArtworkVariants(motionSquare, staticSquare, static3x4, motion3x4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtworkVariants)) {
            return false;
        }
        ArtworkVariants artworkVariants = (ArtworkVariants) other;
        return C19981l.m26521c(this.motionSquare, artworkVariants.motionSquare) && C19981l.m26521c(this.staticSquare, artworkVariants.staticSquare) && C19981l.m26521c(this.static3x4, artworkVariants.static3x4) && C19981l.m26521c(this.motion3x4, artworkVariants.motion3x4);
    }

    public final ArtworkVariant getMotion3x4() {
        return this.motion3x4;
    }

    public final ArtworkVariant getMotionSquare() {
        return this.motionSquare;
    }

    public final ArtworkVariant getStatic3x4() {
        return this.static3x4;
    }

    public final ArtworkVariant getStaticSquare() {
        return this.staticSquare;
    }

    public int hashCode() {
        ArtworkVariant artworkVariant = this.motionSquare;
        int iHashCode = (artworkVariant == null ? 0 : artworkVariant.hashCode()) * 31;
        ArtworkVariant artworkVariant2 = this.staticSquare;
        int iHashCode2 = (iHashCode + (artworkVariant2 == null ? 0 : artworkVariant2.hashCode())) * 31;
        ArtworkVariant artworkVariant3 = this.static3x4;
        int iHashCode3 = (iHashCode2 + (artworkVariant3 == null ? 0 : artworkVariant3.hashCode())) * 31;
        ArtworkVariant artworkVariant4 = this.motion3x4;
        return iHashCode3 + (artworkVariant4 != null ? artworkVariant4.hashCode() : 0);
    }

    public String toString() {
        return "ArtworkVariants(motionSquare=" + this.motionSquare + ", staticSquare=" + this.staticSquare + ", static3x4=" + this.static3x4 + ", motion3x4=" + this.motion3x4 + ")";
    }

    public /* synthetic */ ArtworkVariants(int i10, ArtworkVariant artworkVariant, ArtworkVariant artworkVariant2, ArtworkVariant artworkVariant3, ArtworkVariant artworkVariant4, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.motionSquare = null;
        } else {
            this.motionSquare = artworkVariant;
        }
        if ((i10 & 2) == 0) {
            this.staticSquare = null;
        } else {
            this.staticSquare = artworkVariant2;
        }
        if ((i10 & 4) == 0) {
            this.static3x4 = null;
        } else {
            this.static3x4 = artworkVariant3;
        }
        if ((i10 & 8) == 0) {
            this.motion3x4 = null;
        } else {
            this.motion3x4 = artworkVariant4;
        }
    }

    public ArtworkVariants(ArtworkVariant artworkVariant, ArtworkVariant artworkVariant2, ArtworkVariant artworkVariant3, ArtworkVariant artworkVariant4) {
        this.motionSquare = artworkVariant;
        this.staticSquare = artworkVariant2;
        this.static3x4 = artworkVariant3;
        this.motion3x4 = artworkVariant4;
    }

    public /* synthetic */ ArtworkVariants(ArtworkVariant artworkVariant, ArtworkVariant artworkVariant2, ArtworkVariant artworkVariant3, ArtworkVariant artworkVariant4, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : artworkVariant, (i10 & 2) != 0 ? null : artworkVariant2, (i10 & 4) != 0 ? null : artworkVariant3, (i10 & 8) != 0 ? null : artworkVariant4);
    }

    public static /* synthetic */ void getMotion3x4$annotations() {
    }

    public static /* synthetic */ void getMotionSquare$annotations() {
    }

    public static /* synthetic */ void getStatic3x4$annotations() {
    }

    public static /* synthetic */ void getStaticSquare$annotations() {
    }
}
