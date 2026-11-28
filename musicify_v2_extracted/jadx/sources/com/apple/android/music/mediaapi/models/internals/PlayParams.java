package com.apple.android.music.mediaapi.models.internals;

import ek.b;
import fk.C4965h;
import fk.J;
import fk.k0;
import fk.o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002*)Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBk\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b\t\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlayParams;", "Ljava/io/Serializable;", "", "id", "kind", "format", "versionHash", "stationHash", "", "isLibrary", "catalogId", "", "displayType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/PlayParams;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getKind", "getFormat", "getVersionHash", "getStationHash", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getCatalogId", "Ljava/lang/Integer;", "getDisplayType", "()Ljava/lang/Integer;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class PlayParams implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String catalogId;
    private final Integer displayType;
    private final String format;
    private final String id;
    private final Boolean isLibrary;
    private final String kind;
    private final String stationHash;
    private final String versionHash;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlayParams$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/PlayParams;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<PlayParams> serializer() {
            return PlayParams$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public PlayParams() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (Integer) null, 255, (C5263g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(PlayParams self, b output, e serialDesc) {
        if (output.u0(serialDesc) || self.id != null) {
            output.Z(serialDesc, 0, o0.f58340a, self.id);
        }
        if (output.u0(serialDesc) || self.kind != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.kind);
        }
        if (output.u0(serialDesc) || self.format != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.format);
        }
        if (output.u0(serialDesc) || self.versionHash != null) {
            output.Z(serialDesc, 3, o0.f58340a, self.versionHash);
        }
        if (output.u0(serialDesc) || self.stationHash != null) {
            output.Z(serialDesc, 4, o0.f58340a, self.stationHash);
        }
        if (output.u0(serialDesc) || self.isLibrary != null) {
            output.Z(serialDesc, 5, C4965h.f58317a, self.isLibrary);
        }
        if (output.u0(serialDesc) || self.catalogId != null) {
            output.Z(serialDesc, 6, o0.f58340a, self.catalogId);
        }
        if (!output.u0(serialDesc) && self.displayType == null) {
            return;
        }
        output.Z(serialDesc, 7, J.f58272a, self.displayType);
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final Integer getDisplayType() {
        return this.displayType;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getId() {
        return this.id;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getStationHash() {
        return this.stationHash;
    }

    public final String getVersionHash() {
        return this.versionHash;
    }

    /* JADX INFO: renamed from: isLibrary, reason: from getter */
    public final Boolean getIsLibrary() {
        return this.isLibrary;
    }

    public /* synthetic */ PlayParams(int i10, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Integer num, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i10 & 2) == 0) {
            this.kind = null;
        } else {
            this.kind = str2;
        }
        if ((i10 & 4) == 0) {
            this.format = null;
        } else {
            this.format = str3;
        }
        if ((i10 & 8) == 0) {
            this.versionHash = null;
        } else {
            this.versionHash = str4;
        }
        if ((i10 & 16) == 0) {
            this.stationHash = null;
        } else {
            this.stationHash = str5;
        }
        if ((i10 & 32) == 0) {
            this.isLibrary = null;
        } else {
            this.isLibrary = bool;
        }
        if ((i10 & 64) == 0) {
            this.catalogId = null;
        } else {
            this.catalogId = str6;
        }
        if ((i10 & 128) == 0) {
            this.displayType = null;
        } else {
            this.displayType = num;
        }
    }

    public PlayParams(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Integer num) {
        this.id = str;
        this.kind = str2;
        this.format = str3;
        this.versionHash = str4;
        this.stationHash = str5;
        this.isLibrary = bool;
        this.catalogId = str6;
        this.displayType = num;
    }

    public /* synthetic */ PlayParams(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Integer num, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : num);
    }
}
