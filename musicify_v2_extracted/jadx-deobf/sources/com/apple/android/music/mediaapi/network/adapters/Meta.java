package com.apple.android.music.mediaapi.network.adapters;

import dk.InterfaceC18177e;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0083\b\u0018\u0000 32\u00020\u0001:\u000243B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ4\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010%\u0012\u0004\b)\u0010*\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010(R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010%\u0012\u0004\b-\u0010*\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010(R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010.\u0012\u0004\b2\u0010*\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u00101¨\u00065"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "Ljava/io/Serializable;", "", "impressed", "previewed", "", "source", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/network/adapters/Meta;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "()Ljava/lang/String;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getImpressed", "setImpressed", "(Ljava/lang/Boolean;)V", "getImpressed$annotations", "()V", "getPreviewed", "setPreviewed", "getPreviewed$annotations", "Ljava/lang/String;", "getSource", "setSource", "(Ljava/lang/String;)V", "getSource$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
final /* data */ class Meta implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Boolean impressed;
    private Boolean previewed;
    private String source;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/Meta$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Meta> serializer() {
            return Meta$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Meta(int i10, Boolean bool, Boolean bool2, String str, C18558k0 c18558k0) {
        if (7 != (i10 & 7)) {
            C2933e.m4762h(i10, 7, Meta$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.impressed = bool;
        this.previewed = bool2;
        this.source = str;
    }

    public static /* synthetic */ Meta copy$default(Meta meta, Boolean bool, Boolean bool2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = meta.impressed;
        }
        if ((i10 & 2) != 0) {
            bool2 = meta.previewed;
        }
        if ((i10 & 4) != 0) {
            str = meta.source;
        }
        return meta.copy(bool, bool2, str);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Meta self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        C18551h c18551h = C18551h.f59868a;
        output.mo3434Z(serialDesc, 0, c18551h, self.impressed);
        output.mo3434Z(serialDesc, 1, c18551h, self.previewed);
        output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.source);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getImpressed() {
        return this.impressed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getPreviewed() {
        return this.previewed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final Meta copy(Boolean impressed, Boolean previewed, String source) {
        return new Meta(impressed, previewed, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Meta)) {
            return false;
        }
        Meta meta = (Meta) other;
        return C19981l.m26521c(this.impressed, meta.impressed) && C19981l.m26521c(this.previewed, meta.previewed) && C19981l.m26521c(this.source, meta.source);
    }

    public final Boolean getImpressed() {
        return this.impressed;
    }

    public final Boolean getPreviewed() {
        return this.previewed;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        Boolean bool = this.impressed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.previewed;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.source;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setImpressed(Boolean bool) {
        this.impressed = bool;
    }

    public final void setPreviewed(Boolean bool) {
        this.previewed = bool;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public String toString() {
        Boolean bool = this.impressed;
        Boolean bool2 = this.previewed;
        String str = this.source;
        StringBuilder sb2 = new StringBuilder("Meta(impressed=");
        sb2.append(bool);
        sb2.append(", previewed=");
        sb2.append(bool2);
        sb2.append(", source=");
        return C2446B.m3847a(sb2, str, ")");
    }

    public Meta(Boolean bool, Boolean bool2, String str) {
        this.impressed = bool;
        this.previewed = bool2;
        this.source = str;
    }

    public static /* synthetic */ void getImpressed$annotations() {
    }

    public static /* synthetic */ void getPreviewed$annotations() {
    }

    public static /* synthetic */ void getSource$annotations() {
    }
}
