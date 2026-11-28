package com.apple.android.music.model;

import A6.m;
import G4.A;
import J3.B;
import ek.b;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019JL\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0019¨\u0006/"}, d2 = {"Lcom/apple/android/music/model/AssetUrls;", "", "", "enhancedHls", "lightweight", "lightweightPlus", "plus", "superLightweight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/AssetUrls;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/AssetUrls;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEnhancedHls", "getLightweight", "getLightweightPlus", "getPlus", "getSuperLightweight", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class AssetUrls {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String enhancedHls;
    private final String lightweight;
    private final String lightweightPlus;
    private final String plus;
    private final String superLightweight;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/AssetUrls$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/AssetUrls;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<AssetUrls> serializer() {
            return AssetUrls$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public AssetUrls() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C5263g) null);
    }

    public static /* synthetic */ AssetUrls copy$default(AssetUrls assetUrls, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = assetUrls.enhancedHls;
        }
        if ((i10 & 2) != 0) {
            str2 = assetUrls.lightweight;
        }
        if ((i10 & 4) != 0) {
            str3 = assetUrls.lightweightPlus;
        }
        if ((i10 & 8) != 0) {
            str4 = assetUrls.plus;
        }
        if ((i10 & 16) != 0) {
            str5 = assetUrls.superLightweight;
        }
        String str6 = str5;
        String str7 = str3;
        return assetUrls.copy(str, str2, str7, str4, str6);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(AssetUrls self, b output, e serialDesc) {
        if (output.u0(serialDesc) || self.enhancedHls != null) {
            output.Z(serialDesc, 0, o0.f58340a, self.enhancedHls);
        }
        if (output.u0(serialDesc) || self.lightweight != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.lightweight);
        }
        if (output.u0(serialDesc) || self.lightweightPlus != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.lightweightPlus);
        }
        if (output.u0(serialDesc) || self.plus != null) {
            output.Z(serialDesc, 3, o0.f58340a, self.plus);
        }
        if (!output.u0(serialDesc) && self.superLightweight == null) {
            return;
        }
        output.Z(serialDesc, 4, o0.f58340a, self.superLightweight);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnhancedHls() {
        return this.enhancedHls;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLightweight() {
        return this.lightweight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLightweightPlus() {
        return this.lightweightPlus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlus() {
        return this.plus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSuperLightweight() {
        return this.superLightweight;
    }

    public final AssetUrls copy(String enhancedHls, String lightweight, String lightweightPlus, String plus, String superLightweight) {
        return new AssetUrls(enhancedHls, lightweight, lightweightPlus, plus, superLightweight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetUrls)) {
            return false;
        }
        AssetUrls assetUrls = (AssetUrls) other;
        return l.c(this.enhancedHls, assetUrls.enhancedHls) && l.c(this.lightweight, assetUrls.lightweight) && l.c(this.lightweightPlus, assetUrls.lightweightPlus) && l.c(this.plus, assetUrls.plus) && l.c(this.superLightweight, assetUrls.superLightweight);
    }

    public final String getEnhancedHls() {
        return this.enhancedHls;
    }

    public final String getLightweight() {
        return this.lightweight;
    }

    public final String getLightweightPlus() {
        return this.lightweightPlus;
    }

    public final String getPlus() {
        return this.plus;
    }

    public final String getSuperLightweight() {
        return this.superLightweight;
    }

    public int hashCode() {
        String str = this.enhancedHls;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lightweight;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lightweightPlus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.plus;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.superLightweight;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.enhancedHls;
        String str2 = this.lightweight;
        String str3 = this.lightweightPlus;
        String str4 = this.plus;
        String str5 = this.superLightweight;
        StringBuilder sbB = m.b("AssetUrls(enhancedHls=", str, ", lightweight=", str2, ", lightweightPlus=");
        A.c(sbB, str3, ", plus=", str4, ", superLightweight=");
        return B.a(sbB, str5, ")");
    }

    public /* synthetic */ AssetUrls(int i10, String str, String str2, String str3, String str4, String str5, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.enhancedHls = null;
        } else {
            this.enhancedHls = str;
        }
        if ((i10 & 2) == 0) {
            this.lightweight = null;
        } else {
            this.lightweight = str2;
        }
        if ((i10 & 4) == 0) {
            this.lightweightPlus = null;
        } else {
            this.lightweightPlus = str3;
        }
        if ((i10 & 8) == 0) {
            this.plus = null;
        } else {
            this.plus = str4;
        }
        if ((i10 & 16) == 0) {
            this.superLightweight = null;
        } else {
            this.superLightweight = str5;
        }
    }

    public AssetUrls(String str, String str2, String str3, String str4, String str5) {
        this.enhancedHls = str;
        this.lightweight = str2;
        this.lightweightPlus = str3;
        this.plus = str4;
        this.superLightweight = str5;
    }

    public /* synthetic */ AssetUrls(String str, String str2, String str3, String str4, String str5, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }
}
