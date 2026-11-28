package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.TopChartsResult;
import com.apple.android.music.mediaapi.models.internals.TopChartsResult$$serializer;
import fk.i0;
import fk.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B?\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010%\u0012\u0004\b*\u0010\u0003\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "results", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/TopChartsResult;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;)V", "getResults$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class MediaApiTopChartsResponse {
    private Error[] errors;
    private Meta meta;
    private TopChartsResult results;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final p044bk.c<Object>[] $childSerializers = {null, null, new i0(G.f62970a.b(Error.class), Error$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p044bk.c<MediaApiTopChartsResponse> serializer() {
            return MediaApiTopChartsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public MediaApiTopChartsResponse() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MediaApiTopChartsResponse self, ek.b output, e serialDesc) {
        p044bk.c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.results != null) {
            output.Z(serialDesc, 0, TopChartsResult$$serializer.INSTANCE, self.results);
        }
        if (output.u0(serialDesc) || self.meta != null) {
            output.Z(serialDesc, 1, Meta$$serializer.INSTANCE, self.meta);
        }
        if (!output.u0(serialDesc) && self.errors == null) {
            return;
        }
        output.Z(serialDesc, 2, cVarArr[2], self.errors);
    }

    public final Error[] getErrors() {
        return this.errors;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final TopChartsResult getResults() {
        return this.results;
    }

    public final void setErrors(Error[] errorArr) {
        this.errors = errorArr;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public final void setResults(TopChartsResult topChartsResult) {
        this.results = topChartsResult;
    }

    public /* synthetic */ MediaApiTopChartsResponse(int i10, TopChartsResult topChartsResult, Meta meta, Error[] errorArr, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.results = null;
        } else {
            this.results = topChartsResult;
        }
        if ((i10 & 2) == 0) {
            this.meta = null;
        } else {
            this.meta = meta;
        }
        if ((i10 & 4) == 0) {
            this.errors = null;
        } else {
            this.errors = errorArr;
        }
    }

    public static /* synthetic */ void getErrors$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }

    public static /* synthetic */ void getResults$annotations() {
    }
}
