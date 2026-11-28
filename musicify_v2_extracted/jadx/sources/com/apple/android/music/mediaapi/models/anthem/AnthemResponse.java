package com.apple.android.music.mediaapi.models.anthem;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import ek.b;
import fk.C4962e;
import fk.i0;
import fk.k0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 82\u00020\u0001:\u000298B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BE\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0002\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u001b¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u0016\u0012\u0004\u0012\u00020#\u0018\u00010\bj\n\u0012\u0004\u0012\u00020#\u0018\u0001`\u001b¢\u0006\u0004\b$\u0010\u001dJ\u000f\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010(\u0012\u0004\b-\u0010\u0003\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R<\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010.\u0012\u0004\b2\u0010\u0003\u001a\u0004\b/\u0010\u001d\"\u0004\b0\u00101R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/anthem/Results;", "results", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;", "songs", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/anthem/Results;Ljava/util/ArrayList;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "Lkotlin/collections/ArrayList;", "getOperations", "()Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "getSuggestionsEdits", "", "getRationale", "()Ljava/lang/String;", "Lcom/apple/android/music/mediaapi/models/anthem/Idea;", "getPlaylistIdeas", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "getRevision", "()Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "Lcom/apple/android/music/mediaapi/models/anthem/Results;", "getResults", "()Lcom/apple/android/music/mediaapi/models/anthem/Results;", "setResults", "(Lcom/apple/android/music/mediaapi/models/anthem/Results;)V", "getResults$annotations", "Ljava/util/ArrayList;", "getSongs", "setSongs", "(Ljava/util/ArrayList;)V", "getSongs$annotations", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class AnthemResponse {
    private Error[] errors;
    private Results results;
    private ArrayList<AnthemTrack> songs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {null, new C4962e(AnthemTrack$$serializer.INSTANCE), new i0(G.f62970a.b(Error.class), Error$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<AnthemResponse> serializer() {
            return AnthemResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public AnthemResponse() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(AnthemResponse self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.results != null) {
            output.Z(serialDesc, 0, Results$$serializer.INSTANCE, self.results);
        }
        if (output.u0(serialDesc) || self.songs != null) {
            output.Z(serialDesc, 1, cVarArr[1], self.songs);
        }
        if (!output.u0(serialDesc) && self.errors == null) {
            return;
        }
        output.Z(serialDesc, 2, cVarArr[2], self.errors);
    }

    public final Error[] getErrors() {
        return this.errors;
    }

    public final ArrayList<Operation> getOperations() {
        Edit edit;
        Revision revision;
        Results results = this.results;
        if (results == null || (edit = results.getEdit()) == null || (revision = edit.getRevision()) == null) {
            return null;
        }
        return revision.getOperations();
    }

    public final ArrayList<Idea> getPlaylistIdeas() {
        Results results = this.results;
        if (results != null) {
            return results.getIdeas();
        }
        return null;
    }

    public final String getRationale() {
        Edit edit;
        Results results = this.results;
        if (results == null || (edit = results.getEdit()) == null) {
            return null;
        }
        return edit.getRationale();
    }

    public final Results getResults() {
        return this.results;
    }

    public final Revision getRevision() {
        ArrayList<Edits> suggestedEdits;
        Edit edit;
        Results results = this.results;
        Revision revision = (results == null || (edit = results.getEdit()) == null) ? null : edit.getRevision();
        ArrayList<Edits> suggestionsEdits = getSuggestionsEdits();
        if (suggestionsEdits != null && (!suggestionsEdits.isEmpty()) && revision != null && (suggestedEdits = revision.getSuggestedEdits()) != null && (!suggestedEdits.isEmpty())) {
            revision.setSuggestedEdits(getSuggestionsEdits());
        }
        String rationale = getRationale();
        if (rationale != null && rationale.length() > 0 && revision != null) {
            String rationale2 = getRationale();
            l.d(rationale2);
            revision.setRationale(rationale2);
        }
        if (revision != null) {
            revision.getRationale();
        }
        return revision;
    }

    public final ArrayList<AnthemTrack> getSongs() {
        return this.songs;
    }

    public final ArrayList<Edits> getSuggestionsEdits() {
        With with;
        SuggestedEdits suggestedEdits;
        Results results = this.results;
        if (results == null || (with = results.getWith()) == null || (suggestedEdits = with.getSuggestedEdits()) == null) {
            return null;
        }
        return suggestedEdits.getEdits();
    }

    public final void setErrors(Error[] errorArr) {
        this.errors = errorArr;
    }

    public final void setResults(Results results) {
        this.results = results;
    }

    public final void setSongs(ArrayList<AnthemTrack> arrayList) {
        this.songs = arrayList;
    }

    public /* synthetic */ AnthemResponse(int i10, Results results, ArrayList arrayList, Error[] errorArr, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.results = null;
        } else {
            this.results = results;
        }
        if ((i10 & 2) == 0) {
            this.songs = null;
        } else {
            this.songs = arrayList;
        }
        if ((i10 & 4) == 0) {
            this.errors = null;
        } else {
            this.errors = errorArr;
        }
    }

    public static /* synthetic */ void getResults$annotations() {
    }

    public static /* synthetic */ void getSongs$annotations() {
    }
}
