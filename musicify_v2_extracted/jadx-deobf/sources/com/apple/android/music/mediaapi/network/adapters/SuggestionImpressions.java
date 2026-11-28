package com.apple.android.music.mediaapi.network.adapters;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0083\b\u0018\u0000 42\u00020\u0001:\u000254B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ2\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010&\u0012\u0004\b*\u0010+\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010)R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010&\u0012\u0004\b.\u0010+\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010)R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010/\u0012\u0004\b3\u0010+\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u00102¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "Ljava/io/Serializable;", "", "id", "type", "Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getId$annotations", "()V", "getType", "setType", "getType$annotations", "Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "getMeta", "setMeta", "(Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V", "getMeta$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
final /* data */ class SuggestionImpressions implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String id;
    private Meta meta;
    private String type;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<SuggestionImpressions> serializer() {
            return SuggestionImpressions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ SuggestionImpressions(int i10, String str, String str2, Meta meta, C18558k0 c18558k0) {
        if (7 != (i10 & 7)) {
            C2933e.m4762h(i10, 7, SuggestionImpressions$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.type = str2;
        this.meta = meta;
    }

    public static /* synthetic */ SuggestionImpressions copy$default(SuggestionImpressions suggestionImpressions, String str, String str2, Meta meta, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = suggestionImpressions.id;
        }
        if ((i10 & 2) != 0) {
            str2 = suggestionImpressions.type;
        }
        if ((i10 & 4) != 0) {
            meta = suggestionImpressions.meta;
        }
        return suggestionImpressions.copy(str, str2, meta);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(SuggestionImpressions self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        C18566o0 c18566o0 = C18566o0.f59891a;
        output.mo3434Z(serialDesc, 0, c18566o0, self.id);
        output.mo3434Z(serialDesc, 1, c18566o0, self.type);
        output.mo3458v(serialDesc, 2, Meta$$serializer.INSTANCE, self.meta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    public final SuggestionImpressions copy(String id2, String type, Meta meta) {
        C19981l.m26525g(meta, "meta");
        return new SuggestionImpressions(id2, type, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionImpressions)) {
            return false;
        }
        SuggestionImpressions suggestionImpressions = (SuggestionImpressions) other;
        return C19981l.m26521c(this.id, suggestionImpressions.id) && C19981l.m26521c(this.type, suggestionImpressions.type) && C19981l.m26521c(this.meta, suggestionImpressions.meta);
    }

    public final String getId() {
        return this.id;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.meta.hashCode();
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMeta(Meta meta) {
        C19981l.m26525g(meta, "<set-?>");
        this.meta = meta;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.type;
        Meta meta = this.meta;
        StringBuilder sbM226b = C0087m.m226b("SuggestionImpressions(id=", str, ", type=", str2, ", meta=");
        sbM226b.append(meta);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public SuggestionImpressions(String str, String str2, Meta meta) {
        C19981l.m26525g(meta, "meta");
        this.id = str;
        this.type = str2;
        this.meta = meta;
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }
}
