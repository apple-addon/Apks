package com.apple.android.music.model;

import com.apple.android.music.mediaapi.models.internals.Display;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ:\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001e¨\u00062"}, m26487d2 = {"Lcom/apple/android/music/model/ArtworkVariant;", "Ljava/io/Serializable;", "Lcom/apple/android/music/model/JoeColor;", "joeColor", "Lcom/apple/android/music/model/Gradient;", Display.DECORATION_GRADIENT, "", "", "textGradient", "<init>", "(Lcom/apple/android/music/model/JoeColor;Lcom/apple/android/music/model/Gradient;Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/JoeColor;Lcom/apple/android/music/model/Gradient;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/ArtworkVariant;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/model/JoeColor;", "component2", "()Lcom/apple/android/music/model/Gradient;", "component3", "()Ljava/util/List;", "copy", "(Lcom/apple/android/music/model/JoeColor;Lcom/apple/android/music/model/Gradient;Ljava/util/List;)Lcom/apple/android/music/model/ArtworkVariant;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/model/JoeColor;", "getJoeColor", "Lcom/apple/android/music/model/Gradient;", "getGradient", "Ljava/util/List;", "getTextGradient", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ArtworkVariant implements Serializable {
    private final Gradient gradient;
    private final JoeColor joeColor;
    private final List<String> textGradient;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, new C18545e(C18566o0.f59891a)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/ArtworkVariant$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/ArtworkVariant;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ArtworkVariant> serializer() {
            return ArtworkVariant$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ArtworkVariant() {
        this((JoeColor) null, (Gradient) null, (List) null, 7, (C19976g) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtworkVariant copy$default(ArtworkVariant artworkVariant, JoeColor joeColor, Gradient gradient, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            joeColor = artworkVariant.joeColor;
        }
        if ((i10 & 2) != 0) {
            gradient = artworkVariant.gradient;
        }
        if ((i10 & 4) != 0) {
            list = artworkVariant.textGradient;
        }
        return artworkVariant.copy(joeColor, gradient, list);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(ArtworkVariant self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.joeColor != null) {
            output.mo3434Z(serialDesc, 0, JoeColor$$serializer.INSTANCE, self.joeColor);
        }
        if (output.mo24452u0(serialDesc) || self.gradient != null) {
            output.mo3434Z(serialDesc, 1, Gradient$$serializer.INSTANCE, self.gradient);
        }
        if (!output.mo24452u0(serialDesc) && self.textGradient == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, interfaceC10091cArr[2], self.textGradient);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JoeColor getJoeColor() {
        return this.joeColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Gradient getGradient() {
        return this.gradient;
    }

    public final List<String> component3() {
        return this.textGradient;
    }

    public final ArtworkVariant copy(JoeColor joeColor, Gradient gradient, List<String> textGradient) {
        return new ArtworkVariant(joeColor, gradient, textGradient);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtworkVariant)) {
            return false;
        }
        ArtworkVariant artworkVariant = (ArtworkVariant) other;
        return C19981l.m26521c(this.joeColor, artworkVariant.joeColor) && C19981l.m26521c(this.gradient, artworkVariant.gradient) && C19981l.m26521c(this.textGradient, artworkVariant.textGradient);
    }

    public final Gradient getGradient() {
        return this.gradient;
    }

    public final JoeColor getJoeColor() {
        return this.joeColor;
    }

    public final List<String> getTextGradient() {
        return this.textGradient;
    }

    public int hashCode() {
        JoeColor joeColor = this.joeColor;
        int iHashCode = (joeColor == null ? 0 : joeColor.hashCode()) * 31;
        Gradient gradient = this.gradient;
        int iHashCode2 = (iHashCode + (gradient == null ? 0 : gradient.hashCode())) * 31;
        List<String> list = this.textGradient;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ArtworkVariant(joeColor=" + this.joeColor + ", gradient=" + this.gradient + ", textGradient=" + this.textGradient + ")";
    }

    public /* synthetic */ ArtworkVariant(int i10, JoeColor joeColor, Gradient gradient, List list, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.joeColor = null;
        } else {
            this.joeColor = joeColor;
        }
        if ((i10 & 2) == 0) {
            this.gradient = null;
        } else {
            this.gradient = gradient;
        }
        if ((i10 & 4) == 0) {
            this.textGradient = null;
        } else {
            this.textGradient = list;
        }
    }

    public ArtworkVariant(JoeColor joeColor, Gradient gradient, List<String> list) {
        this.joeColor = joeColor;
        this.gradient = gradient;
        this.textGradient = list;
    }

    public /* synthetic */ ArtworkVariant(JoeColor joeColor, Gradient gradient, List list, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : joeColor, (i10 & 2) != 0 ? null : gradient, (i10 & 4) != 0 ? null : list);
    }
}
