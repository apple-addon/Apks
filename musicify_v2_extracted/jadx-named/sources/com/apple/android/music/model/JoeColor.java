package com.apple.android.music.model;

import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;
import p195J3.C2446B;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019JL\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b+\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b,\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b-\u0010\u0019¨\u00060"}, m26487d2 = {"Lcom/apple/android/music/model/JoeColor;", "Ljava/io/Serializable;", "", ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR, "textColor1", "textColor2", "textColor3", "textColor4", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/JoeColor;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/JoeColor;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBgColor", "getTextColor1", "getTextColor2", "getTextColor3", "getTextColor4", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class JoeColor implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String bgColor;
    private final String textColor1;
    private final String textColor2;
    private final String textColor3;
    private final String textColor4;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/JoeColor$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/JoeColor;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<JoeColor> serializer() {
            return JoeColor$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public JoeColor() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C19976g) null);
    }

    public static /* synthetic */ JoeColor copy$default(JoeColor joeColor, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = joeColor.bgColor;
        }
        if ((i10 & 2) != 0) {
            str2 = joeColor.textColor1;
        }
        if ((i10 & 4) != 0) {
            str3 = joeColor.textColor2;
        }
        if ((i10 & 8) != 0) {
            str4 = joeColor.textColor3;
        }
        if ((i10 & 16) != 0) {
            str5 = joeColor.textColor4;
        }
        String str6 = str5;
        String str7 = str3;
        return joeColor.copy(str, str2, str7, str4, str6);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(JoeColor self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.bgColor != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.bgColor);
        }
        if (output.mo24452u0(serialDesc) || self.textColor1 != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.textColor1);
        }
        if (output.mo24452u0(serialDesc) || self.textColor2 != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.textColor2);
        }
        if (output.mo24452u0(serialDesc) || self.textColor3 != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.textColor3);
        }
        if (!output.mo24452u0(serialDesc) && self.textColor4 == null) {
            return;
        }
        output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.textColor4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColor1() {
        return this.textColor1;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor2() {
        return this.textColor2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor3() {
        return this.textColor3;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColor4() {
        return this.textColor4;
    }

    public final JoeColor copy(String bgColor, String textColor1, String textColor2, String textColor3, String textColor4) {
        return new JoeColor(bgColor, textColor1, textColor2, textColor3, textColor4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoeColor)) {
            return false;
        }
        JoeColor joeColor = (JoeColor) other;
        return C19981l.m26521c(this.bgColor, joeColor.bgColor) && C19981l.m26521c(this.textColor1, joeColor.textColor1) && C19981l.m26521c(this.textColor2, joeColor.textColor2) && C19981l.m26521c(this.textColor3, joeColor.textColor3) && C19981l.m26521c(this.textColor4, joeColor.textColor4);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getTextColor1() {
        return this.textColor1;
    }

    public final String getTextColor2() {
        return this.textColor2;
    }

    public final String getTextColor3() {
        return this.textColor3;
    }

    public final String getTextColor4() {
        return this.textColor4;
    }

    public int hashCode() {
        String str = this.bgColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor1;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor2;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor3;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textColor4;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.bgColor;
        String str2 = this.textColor1;
        String str3 = this.textColor2;
        String str4 = this.textColor3;
        String str5 = this.textColor4;
        StringBuilder sbM226b = C0087m.m226b("JoeColor(bgColor=", str, ", textColor1=", str2, ", textColor2=");
        C1505A.m2596c(sbM226b, str3, ", textColor3=", str4, ", textColor4=");
        return C2446B.m3847a(sbM226b, str5, ")");
    }

    public /* synthetic */ JoeColor(int i10, String str, String str2, String str3, String str4, String str5, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.bgColor = null;
        } else {
            this.bgColor = str;
        }
        if ((i10 & 2) == 0) {
            this.textColor1 = null;
        } else {
            this.textColor1 = str2;
        }
        if ((i10 & 4) == 0) {
            this.textColor2 = null;
        } else {
            this.textColor2 = str3;
        }
        if ((i10 & 8) == 0) {
            this.textColor3 = null;
        } else {
            this.textColor3 = str4;
        }
        if ((i10 & 16) == 0) {
            this.textColor4 = null;
        } else {
            this.textColor4 = str5;
        }
    }

    public JoeColor(String str, String str2, String str3, String str4, String str5) {
        this.bgColor = str;
        this.textColor1 = str2;
        this.textColor2 = str3;
        this.textColor3 = str4;
        this.textColor4 = str5;
    }

    public /* synthetic */ JoeColor(String str, String str2, String str3, String str4, String str5, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }
}
