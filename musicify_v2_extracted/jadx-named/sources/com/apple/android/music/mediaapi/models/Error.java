package com.apple.android.music.mediaapi.models;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000278BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"JX\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b0\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u00103R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b4\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\"¨\u00069"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Error;", "", "", "id", "", EmojiClass.COLUMN_EMOJI_STATUS, "code", "title", "detail", "Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Error;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "()Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;)Lcom/apple/android/music/mediaapi/models/Error;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/lang/Integer;", "getStatus", "getCode", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getDetail", "Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "getMeta", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class Error {
    public static final String CODE_NO_RELATED_RESOURCES = "40403";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String code;
    private final String detail;
    private final String id;
    private final ErrorMeta meta;
    private final Integer status;
    private String title;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Error$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Error;", "serializer", "()Lbk/c;", "", "CODE_NO_RELATED_RESOURCES", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Error> serializer() {
            return Error$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Error() {
        this((String) null, (Integer) null, (String) null, (String) null, (String) null, (ErrorMeta) null, 63, (C19976g) null);
    }

    public static /* synthetic */ Error copy$default(Error error, String str, Integer num, String str2, String str3, String str4, ErrorMeta errorMeta, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = error.id;
        }
        if ((i10 & 2) != 0) {
            num = error.status;
        }
        if ((i10 & 4) != 0) {
            str2 = error.code;
        }
        if ((i10 & 8) != 0) {
            str3 = error.title;
        }
        if ((i10 & 16) != 0) {
            str4 = error.detail;
        }
        if ((i10 & 32) != 0) {
            errorMeta = error.meta;
        }
        String str5 = str4;
        ErrorMeta errorMeta2 = errorMeta;
        return error.copy(str, num, str2, str3, str5, errorMeta2);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Error self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.id != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.id);
        }
        if (output.mo24452u0(serialDesc) || self.status != null) {
            output.mo3434Z(serialDesc, 1, C18521J.f59822a, self.status);
        }
        if (output.mo24452u0(serialDesc) || self.code != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.code);
        }
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.detail != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.detail);
        }
        if (!output.mo24452u0(serialDesc) && self.meta == null) {
            return;
        }
        output.mo3434Z(serialDesc, 5, ErrorMeta$$serializer.INSTANCE, self.meta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ErrorMeta getMeta() {
        return this.meta;
    }

    public final Error copy(String id2, Integer status, String code, String title, String detail, ErrorMeta meta) {
        return new Error(id2, status, code, title, detail, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Error)) {
            return false;
        }
        Error error = (Error) other;
        return C19981l.m26521c(this.id, error.id) && C19981l.m26521c(this.status, error.status) && C19981l.m26521c(this.code, error.code) && C19981l.m26521c(this.title, error.title) && C19981l.m26521c(this.detail, error.detail) && C19981l.m26521c(this.meta, error.meta);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getId() {
        return this.id;
    }

    public final ErrorMeta getMeta() {
        return this.meta;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.status;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.code;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.detail;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ErrorMeta errorMeta = this.meta;
        return iHashCode5 + (errorMeta != null ? errorMeta.hashCode() : 0);
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.id;
        Integer num = this.status;
        String str2 = this.code;
        String str3 = this.title;
        String str4 = this.detail;
        ErrorMeta errorMeta = this.meta;
        StringBuilder sb2 = new StringBuilder("Error(id=");
        sb2.append(str);
        sb2.append(", status=");
        sb2.append(num);
        sb2.append(", code=");
        C1505A.m2596c(sb2, str2, ", title=", str3, ", detail=");
        sb2.append(str4);
        sb2.append(", meta=");
        sb2.append(errorMeta);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ Error(int i10, String str, Integer num, String str2, String str3, String str4, ErrorMeta errorMeta, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i10 & 2) == 0) {
            this.status = null;
        } else {
            this.status = num;
        }
        if ((i10 & 4) == 0) {
            this.code = null;
        } else {
            this.code = str2;
        }
        if ((i10 & 8) == 0) {
            this.title = null;
        } else {
            this.title = str3;
        }
        if ((i10 & 16) == 0) {
            this.detail = null;
        } else {
            this.detail = str4;
        }
        if ((i10 & 32) == 0) {
            this.meta = null;
        } else {
            this.meta = errorMeta;
        }
    }

    public Error(String str, Integer num, String str2, String str3, String str4, ErrorMeta errorMeta) {
        this.id = str;
        this.status = num;
        this.code = str2;
        this.title = str3;
        this.detail = str4;
        this.meta = errorMeta;
    }

    public /* synthetic */ Error(String str, Integer num, String str2, String str3, String str4, ErrorMeta errorMeta, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : errorMeta);
    }
}
