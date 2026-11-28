package com.apple.android.music.model;

import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p477X.C7540c;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18808c;
import p660gk.C18812g;
import p660gk.C18824s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002=>B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J>\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010*\u0012\u0004\b.\u0010/\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010-R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u00100\u0012\u0004\b4\u0010/\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u00103R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u00105\u0012\u0004\b9\u0010/\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u00108R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010*\u0012\u0004\b<\u0010/\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010-¨\u0006?"}, m26487d2 = {"Lcom/apple/android/music/model/CoverArtworkRecipe;", "Ljava/io/Serializable;", "", "version", "", "id", "Lcom/apple/android/music/model/ColorInfo;", "colorInfo", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/CoverArtworkRecipe;Lek/b;Ldk/e;)V", "write$Self", "pack", "()Ljava/lang/String;", "component1", "component2", "()Ljava/lang/Integer;", "component3", "()Lcom/apple/android/music/model/ColorInfo;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVersion", "setVersion", "(Ljava/lang/String;)V", "getVersion$annotations", "()V", "Ljava/lang/Integer;", "getId", "setId", "(Ljava/lang/Integer;)V", "getId$annotations", "Lcom/apple/android/music/model/ColorInfo;", "getColorInfo", "setColorInfo", "(Lcom/apple/android/music/model/ColorInfo;)V", "getColorInfo$annotations", "getTextColor", "setTextColor", "getTextColor$annotations", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class CoverArtworkRecipe implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "CoverArtworkRecipe";
    private ColorInfo colorInfo;
    private Integer id;
    private String textColor;
    private String version;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;", "", "<init>", "()V", "", "recipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "createCoverArtworkRecipe", "(Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;", "Lbk/c;", "serializer", "()Lbk/c;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CoverArtworkRecipe createCoverArtworkRecipe(String recipe) {
            if (recipe == null) {
                return null;
            }
            try {
                AbstractC18808c.a aVar = AbstractC18808c.f60459d;
                aVar.getClass();
                return (CoverArtworkRecipe) aVar.m25051b(CoverArtworkRecipe.INSTANCE.serializer(), recipe);
            } catch (Exception e10) {
                String unused = CoverArtworkRecipe.TAG;
                e10.getMessage();
                return null;
            }
        }

        public final InterfaceC10091c<CoverArtworkRecipe> serializer() {
            return CoverArtworkRecipe$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public CoverArtworkRecipe() {
        this((String) null, (Integer) null, (ColorInfo) null, (String) null, 15, (C19976g) null);
    }

    public static /* synthetic */ CoverArtworkRecipe copy$default(CoverArtworkRecipe coverArtworkRecipe, String str, Integer num, ColorInfo colorInfo, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = coverArtworkRecipe.version;
        }
        if ((i10 & 2) != 0) {
            num = coverArtworkRecipe.id;
        }
        if ((i10 & 4) != 0) {
            colorInfo = coverArtworkRecipe.colorInfo;
        }
        if ((i10 & 8) != 0) {
            str2 = coverArtworkRecipe.textColor;
        }
        return coverArtworkRecipe.copy(str, num, colorInfo, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pack$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60471b = false;
        Json.f60470a = true;
        return Unit.f64582a;
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(CoverArtworkRecipe self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        Integer num;
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.version, "1.0")) {
            output.mo3460w0(serialDesc, 0, self.version);
        }
        if (output.mo24452u0(serialDesc) || (num = self.id) == null || num.intValue() != 0) {
            output.mo3434Z(serialDesc, 1, C18521J.f59822a, self.id);
        }
        if (output.mo24452u0(serialDesc) || self.colorInfo != null) {
            output.mo3434Z(serialDesc, 2, ColorInfo$$serializer.INSTANCE, self.colorInfo);
        }
        if (!output.mo24452u0(serialDesc) && self.textColor == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.textColor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ColorInfo getColorInfo() {
        return this.colorInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final CoverArtworkRecipe copy(String version, Integer id2, ColorInfo colorInfo, String textColor) {
        C19981l.m26525g(version, "version");
        return new CoverArtworkRecipe(version, id2, colorInfo, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoverArtworkRecipe)) {
            return false;
        }
        CoverArtworkRecipe coverArtworkRecipe = (CoverArtworkRecipe) other;
        return C19981l.m26521c(this.version, coverArtworkRecipe.version) && C19981l.m26521c(this.id, coverArtworkRecipe.id) && C19981l.m26521c(this.colorInfo, coverArtworkRecipe.colorInfo) && C19981l.m26521c(this.textColor, coverArtworkRecipe.textColor);
    }

    public final ColorInfo getColorInfo() {
        return this.colorInfo;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = this.version.hashCode() * 31;
        Integer num = this.id;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ColorInfo colorInfo = this.colorInfo;
        int iHashCode3 = (iHashCode2 + (colorInfo == null ? 0 : colorInfo.hashCode())) * 31;
        String str = this.textColor;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String pack() {
        return C18824s.m25077a(new C7540c(2)).m25053d(INSTANCE.serializer(), this);
    }

    public final void setColorInfo(ColorInfo colorInfo) {
        this.colorInfo = colorInfo;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public final void setVersion(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.version = str;
    }

    public String toString() {
        return "CoverArtworkRecipe(version=" + this.version + ", id=" + this.id + ", colorInfo=" + this.colorInfo + ", textColor=" + this.textColor + ")";
    }

    public /* synthetic */ CoverArtworkRecipe(int i10, String str, Integer num, ColorInfo colorInfo, String str2, C18558k0 c18558k0) {
        this.version = (i10 & 1) == 0 ? "1.0" : str;
        if ((i10 & 2) == 0) {
            this.id = 0;
        } else {
            this.id = num;
        }
        if ((i10 & 4) == 0) {
            this.colorInfo = null;
        } else {
            this.colorInfo = colorInfo;
        }
        if ((i10 & 8) == 0) {
            this.textColor = null;
        } else {
            this.textColor = str2;
        }
    }

    public CoverArtworkRecipe(String version, Integer num, ColorInfo colorInfo, String str) {
        C19981l.m26525g(version, "version");
        this.version = version;
        this.id = num;
        this.colorInfo = colorInfo;
        this.textColor = str;
    }

    public /* synthetic */ CoverArtworkRecipe(String str, Integer num, ColorInfo colorInfo, String str2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? "1.0" : str, (i10 & 2) != 0 ? 0 : num, (i10 & 4) != 0 ? null : colorInfo, (i10 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ void getColorInfo$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getTextColor$annotations() {
    }

    public static /* synthetic */ void getVersion$annotations() {
    }
}
