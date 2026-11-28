package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse$$serializer;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "results", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;)V", "Lcom/apple/android/music/mediaapi/models/Error;", "getError", "()Lcom/apple/android/music/mediaapi/models/Error;", "setError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class MediaApiSearchHintsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Error error;
    private ResultsHintsResponse results;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MediaApiSearchHintsResponse> serializer() {
            return MediaApiSearchHintsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public MediaApiSearchHintsResponse() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MediaApiSearchHintsResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.results != null) {
            output.mo3434Z(serialDesc, 0, ResultsHintsResponse$$serializer.INSTANCE, self.results);
        }
        if (!output.mo24452u0(serialDesc) && self.error == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, Error$$serializer.INSTANCE, self.error);
    }

    public final Error getError() {
        return this.error;
    }

    public final ResultsHintsResponse getResults() {
        return this.results;
    }

    public final void setError(Error error) {
        this.error = error;
    }

    public final void setResults(ResultsHintsResponse resultsHintsResponse) {
        this.results = resultsHintsResponse;
    }

    public /* synthetic */ MediaApiSearchHintsResponse(int i10, ResultsHintsResponse resultsHintsResponse, Error error, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.results = null;
        } else {
            this.results = resultsHintsResponse;
        }
        if ((i10 & 2) == 0) {
            this.error = null;
        } else {
            this.error = error;
        }
    }
}
