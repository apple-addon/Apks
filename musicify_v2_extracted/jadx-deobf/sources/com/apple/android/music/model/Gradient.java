package com.apple.android.music.model;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import dk.InterfaceC18177e;
import fk.C18511B;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0019¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/model/Gradient;", "Ljava/io/Serializable;", "", "y2", "", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/Float;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Float;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/Gradient;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/Float;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Float;Ljava/lang/String;)Lcom/apple/android/music/model/Gradient;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Float;", "getY2", "Ljava/lang/String;", "getColor", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class Gradient implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String color;
    private final Float y2;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/Gradient$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/Gradient;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    /* JADX WARN: Multi-variable type inference failed */
    public Gradient() {
        this((Float) null, (String) (0 == true ? 1 : 0), 3, (C19976g) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Gradient copy$default(Gradient gradient, Float f10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = gradient.y2;
        }
        if ((i10 & 2) != 0) {
            str = gradient.color;
        }
        return gradient.copy(f10, str);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(Gradient self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.y2 != null) {
            output.mo3434Z(serialDesc, 0, C18511B.f59810a, self.y2);
        }
        if (!output.mo24452u0(serialDesc) && self.color == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.color);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getY2() {
        return this.y2;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final Gradient copy(Float y10, String color) {
        return new Gradient(y10, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gradient)) {
            return false;
        }
        Gradient gradient = (Gradient) other;
        return C19981l.m26521c(this.y2, gradient.y2) && C19981l.m26521c(this.color, gradient.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final Float getY2() {
        return this.y2;
    }

    public int hashCode() {
        Float f10 = this.y2;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        String str = this.color;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "Gradient(y2=" + this.y2 + ", color=" + this.color + ")";
    }

    public /* synthetic */ Gradient(int i10, Float f10, String str, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.y2 = null;
        } else {
            this.y2 = f10;
        }
        if ((i10 & 2) == 0) {
            this.color = null;
        } else {
            this.color = str;
        }
    }

    public Gradient(Float f10, String str) {
        this.y2 = f10;
        this.color = str;
    }

    public /* synthetic */ Gradient(Float f10, String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : f10, (i10 & 2) != 0 ? null : str);
    }
}
