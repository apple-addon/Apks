package com.apple.android.music.mediaapi.models.internals;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import dk.InterfaceC18177e;
import fk.C18511B;
import fk.C18558k0;
import fk.C18566o0;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18831z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0002;:B+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001b\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b\u001b\u0010 J\u001d\u0010$\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\n¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010\u001cJ4\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b.\u0010\u001cJ\u0010\u0010/\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b/\u0010'J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b7\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001c¨\u0006<"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "y1", "y2", "", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lek/b;Ldk/e;)V", "write$Self", "Lgk/l;", "toJsonElement", "()Lgk/l;", "toJSON", "()Ljava/lang/String;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "writer", "(Ljava/lang/Appendable;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Float;", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Float;", "getY1", "getY2", "Ljava/lang/String;", "getColor", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class Gradient implements Parcelable, Serializable {
    private final String color;
    private final Float y1;
    private final Float y2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<Gradient> CREATOR = new Creator();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Gradient> serializer() {
            return Gradient$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Creator implements Parcelable.Creator<Gradient> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Gradient createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new Gradient(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Gradient[] newArray(int i10) {
            return new Gradient[i10];
        }
    }

    public Gradient() {
        this((Float) null, (Float) null, (String) null, 7, (C19976g) null);
    }

    public static /* synthetic */ Gradient copy$default(Gradient gradient, Float f10, Float f11, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = gradient.y1;
        }
        if ((i10 & 2) != 0) {
            f11 = gradient.y2;
        }
        if ((i10 & 4) != 0) {
            str = gradient.color;
        }
        return gradient.copy(f10, f11, str);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Gradient self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.y1, Float.valueOf(0.0f))) {
            output.mo3434Z(serialDesc, 0, C18511B.f59810a, self.y1);
        }
        if (output.mo24452u0(serialDesc) || self.y2 != null) {
            output.mo3434Z(serialDesc, 1, C18511B.f59810a, self.y2);
        }
        if (!output.mo24452u0(serialDesc) && self.color == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.color);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getY1() {
        return this.y1;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getY2() {
        return this.y2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final Gradient copy(Float y10, Float y11, String color) {
        return new Gradient(y10, y11, color);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gradient)) {
            return false;
        }
        Gradient gradient = (Gradient) other;
        return C19981l.m26521c(this.y1, gradient.y1) && C19981l.m26521c(this.y2, gradient.y2) && C19981l.m26521c(this.color, gradient.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final Float getY1() {
        return this.y1;
    }

    public final Float getY2() {
        return this.y2;
    }

    public int hashCode() {
        Float f10 = this.y1;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        Float f11 = this.y2;
        int iHashCode2 = (iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31;
        String str = this.color;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toJSON() {
        return toJsonElement().toString();
    }

    public final AbstractC18817l toJsonElement() {
        AbstractC18817l abstractC18817lM25060b;
        AbstractC18817l abstractC18817lM25060b2;
        AbstractC18817l abstractC18817lM25061c;
        C18831z c18831z = new C18831z();
        Float f10 = this.y1;
        if (f10 == null || (abstractC18817lM25060b = C18818m.m25060b(Float.valueOf(f10.floatValue()))) == null) {
            abstractC18817lM25060b = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25060b, "y1");
        Float f11 = this.y2;
        if (f11 == null || (abstractC18817lM25060b2 = C18818m.m25060b(Float.valueOf(f11.floatValue()))) == null) {
            abstractC18817lM25060b2 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25060b2, "y2");
        String str = this.color;
        if (str == null || (abstractC18817lM25061c = C18818m.m25061c(str)) == null) {
            abstractC18817lM25061c = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c, TtmlNode.ATTR_TTS_COLOR);
        return c18831z.m25079a();
    }

    public String toString() {
        Float f10 = this.y1;
        Float f11 = this.y2;
        String str = this.color;
        StringBuilder sb2 = new StringBuilder("Gradient(y1=");
        sb2.append(f10);
        sb2.append(", y2=");
        sb2.append(f11);
        sb2.append(", color=");
        return C2446B.m3847a(sb2, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        Float f10 = this.y1;
        if (f10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f10.floatValue());
        }
        Float f11 = this.y2;
        if (f11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f11.floatValue());
        }
        dest.writeString(this.color);
    }

    public /* synthetic */ Gradient(int i10, Float f10, Float f11, String str, C18558k0 c18558k0) {
        this.y1 = (i10 & 1) == 0 ? Float.valueOf(0.0f) : f10;
        if ((i10 & 2) == 0) {
            this.y2 = null;
        } else {
            this.y2 = f11;
        }
        if ((i10 & 4) == 0) {
            this.color = null;
        } else {
            this.color = str;
        }
    }

    public final void toJSON(Appendable writer) throws IOException {
        if (writer == null) {
            return;
        }
        writer.append(toJSON());
    }

    public Gradient(Float f10, Float f11, String str) {
        this.y1 = f10;
        this.y2 = f11;
        this.color = str;
    }

    public /* synthetic */ Gradient(Float f10, Float f11, String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? Float.valueOf(0.0f) : f10, (i10 & 2) != 0 ? null : f11, (i10 & 4) != 0 ? null : str);
    }
}
