package com.apple.android.music.model;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p174I3.C2212d;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000265B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J@\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010&\u0012\u0004\b*\u0010+\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010)R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010&\u0012\u0004\b.\u0010+\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010)R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010&\u0012\u0004\b1\u0010+\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010)R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010&\u0012\u0004\b4\u0010+\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u0010)¨\u00067"}, m26487d2 = {"Lcom/apple/android/music/model/ColorInfo;", "Ljava/io/Serializable;", "", "color1", "color2", "color3", "color4", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/ColorInfo;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/ColorInfo;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getColor1", "setColor1", "(Ljava/lang/String;)V", "getColor1$annotations", "()V", "getColor2", "setColor2", "getColor2$annotations", "getColor3", "setColor3", "getColor3$annotations", "getColor4", "setColor4", "getColor4$annotations", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ColorInfo implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String color1;
    private String color2;
    private String color3;
    private String color4;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/ColorInfo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/ColorInfo;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ColorInfo> serializer() {
            return ColorInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ColorInfo() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C19976g) null);
    }

    public static /* synthetic */ ColorInfo copy$default(ColorInfo colorInfo, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = colorInfo.color1;
        }
        if ((i10 & 2) != 0) {
            str2 = colorInfo.color2;
        }
        if ((i10 & 4) != 0) {
            str3 = colorInfo.color3;
        }
        if ((i10 & 8) != 0) {
            str4 = colorInfo.color4;
        }
        return colorInfo.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(ColorInfo self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.color1 != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.color1);
        }
        if (output.mo24452u0(serialDesc) || self.color2 != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.color2);
        }
        if (output.mo24452u0(serialDesc) || self.color3 != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.color3);
        }
        if (!output.mo24452u0(serialDesc) && self.color4 == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.color4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor1() {
        return this.color1;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor2() {
        return this.color2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor3() {
        return this.color3;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColor4() {
        return this.color4;
    }

    public final ColorInfo copy(String color1, String color2, String color3, String color4) {
        return new ColorInfo(color1, color2, color3, color4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorInfo)) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) other;
        return C19981l.m26521c(this.color1, colorInfo.color1) && C19981l.m26521c(this.color2, colorInfo.color2) && C19981l.m26521c(this.color3, colorInfo.color3) && C19981l.m26521c(this.color4, colorInfo.color4);
    }

    public final String getColor1() {
        return this.color1;
    }

    public final String getColor2() {
        return this.color2;
    }

    public final String getColor3() {
        return this.color3;
    }

    public final String getColor4() {
        return this.color4;
    }

    public int hashCode() {
        String str = this.color1;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color3;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.color4;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setColor1(String str) {
        this.color1 = str;
    }

    public final void setColor2(String str) {
        this.color2 = str;
    }

    public final void setColor3(String str) {
        this.color3 = str;
    }

    public final void setColor4(String str) {
        this.color4 = str;
    }

    public String toString() {
        String str = this.color1;
        String str2 = this.color2;
        return C2212d.m3578e(C0087m.m226b("ColorInfo(color1=", str, ", color2=", str2, ", color3="), this.color3, ", color4=", this.color4, ")");
    }

    public /* synthetic */ ColorInfo(int i10, String str, String str2, String str3, String str4, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.color1 = null;
        } else {
            this.color1 = str;
        }
        if ((i10 & 2) == 0) {
            this.color2 = null;
        } else {
            this.color2 = str2;
        }
        if ((i10 & 4) == 0) {
            this.color3 = null;
        } else {
            this.color3 = str3;
        }
        if ((i10 & 8) == 0) {
            this.color4 = null;
        } else {
            this.color4 = str4;
        }
    }

    public ColorInfo(String str, String str2, String str3, String str4) {
        this.color1 = str;
        this.color2 = str2;
        this.color3 = str3;
        this.color4 = str4;
    }

    public /* synthetic */ ColorInfo(String str, String str2, String str3, String str4, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ void getColor1$annotations() {
    }

    public static /* synthetic */ void getColor2$annotations() {
    }

    public static /* synthetic */ void getColor3$annotations() {
    }

    public static /* synthetic */ void getColor4$annotations() {
    }
}
