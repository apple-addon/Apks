package com.apple.android.music.mediaapi.models.anthem;

import Ji.e;
import K6.b;
import fk.C4962e;
import fk.k0;
import fk.o0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p044bk.a;
import p044bk.c;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002>=B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013Bm\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0018J'\u0010!\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010*R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b.\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b/\u0010$R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u00100\u0012\u0004\b3\u00104\u001a\u0004\b1\u00102R(\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u00105\u0012\u0004\b:\u00104\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010\u0011\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u00105\u0012\u0004\b<\u00104\u001a\u0004\b\u0011\u00107\"\u0004\b;\u00109¨\u0006?"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "", "", "id", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "Lkotlin/collections/ArrayList;", "operations", "rationale", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "suggestedEdits", "playlistName", "query", "LK6/b;", "safetyMessage", "", "synced", "isAnthemQuery", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;LK6/b;ZZ)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;LK6/b;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/Revision;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "getOperations", "()Ljava/util/ArrayList;", "getRationale", "setRationale", "(Ljava/lang/String;)V", "getSuggestedEdits", "setSuggestedEdits", "(Ljava/util/ArrayList;)V", "getPlaylistName", "getQuery", "LK6/b;", "getSafetyMessage", "()LK6/b;", "getSafetyMessage$annotations", "()V", "Z", "getSynced", "()Z", "setSynced", "(Z)V", "getSynced$annotations", "setAnthemQuery", "isAnthemQuery$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class Revision {
    private final String id;
    private boolean isAnthemQuery;
    private final ArrayList<Operation> operations;
    private final String playlistName;
    private final String query;
    private String rationale;
    private final b safetyMessage;
    private ArrayList<Edits> suggestedEdits;
    private boolean synced;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {null, new C4962e(OperationTypeSerializer.INSTANCE), null, new C4962e(Edits$$serializer.INSTANCE), null, null, new a(G.f62970a.b(b.class), new c[0])};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Revision$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<Revision> serializer() {
            return Revision$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public /* synthetic */ Revision(int i10, String str, ArrayList arrayList, String str2, ArrayList arrayList2, String str3, String str4, b bVar, k0 k0Var) {
        if (3 != (i10 & 3)) {
            e.h(i10, 3, Revision$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.operations = arrayList;
        if ((i10 & 4) == 0) {
            this.rationale = null;
        } else {
            this.rationale = str2;
        }
        if ((i10 & 8) == 0) {
            this.suggestedEdits = null;
        } else {
            this.suggestedEdits = arrayList2;
        }
        if ((i10 & 16) == 0) {
            this.playlistName = null;
        } else {
            this.playlistName = str3;
        }
        if ((i10 & 32) == 0) {
            this.query = null;
        } else {
            this.query = str4;
        }
        if ((i10 & 64) == 0) {
            this.safetyMessage = null;
        } else {
            this.safetyMessage = bVar;
        }
        this.synced = true;
        this.isAnthemQuery = true;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Revision self, ek.b output, p088dk.e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        output.w0(serialDesc, 0, self.id);
        output.v(serialDesc, 1, cVarArr[1], self.operations);
        if (output.u0(serialDesc) || self.rationale != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.rationale);
        }
        if (output.u0(serialDesc) || self.suggestedEdits != null) {
            output.Z(serialDesc, 3, cVarArr[3], self.suggestedEdits);
        }
        if (output.u0(serialDesc) || self.playlistName != null) {
            output.Z(serialDesc, 4, o0.f58340a, self.playlistName);
        }
        if (output.u0(serialDesc) || self.query != null) {
            output.Z(serialDesc, 5, o0.f58340a, self.query);
        }
        if (!output.u0(serialDesc) && self.safetyMessage == null) {
            return;
        }
        output.Z(serialDesc, 6, cVarArr[6], self.safetyMessage);
    }

    public final String getId() {
        return this.id;
    }

    public final ArrayList<Operation> getOperations() {
        return this.operations;
    }

    public final String getPlaylistName() {
        return this.playlistName;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getRationale() {
        return this.rationale;
    }

    public final b getSafetyMessage() {
        return this.safetyMessage;
    }

    public final ArrayList<Edits> getSuggestedEdits() {
        return this.suggestedEdits;
    }

    public final boolean getSynced() {
        return this.synced;
    }

    /* JADX INFO: renamed from: isAnthemQuery, reason: from getter */
    public final boolean getIsAnthemQuery() {
        return this.isAnthemQuery;
    }

    public final void setAnthemQuery(boolean z10) {
        this.isAnthemQuery = z10;
    }

    public final void setRationale(String str) {
        this.rationale = str;
    }

    public final void setSuggestedEdits(ArrayList<Edits> arrayList) {
        this.suggestedEdits = arrayList;
    }

    public final void setSynced(boolean z10) {
        this.synced = z10;
    }

    public Revision(String id2, ArrayList<Operation> operations, String str, ArrayList<Edits> arrayList, String str2, String str3, b bVar, boolean z10, boolean z11) {
        l.g(id2, "id");
        l.g(operations, "operations");
        this.id = id2;
        this.operations = operations;
        this.rationale = str;
        this.suggestedEdits = arrayList;
        this.playlistName = str2;
        this.query = str3;
        this.safetyMessage = bVar;
        this.synced = z10;
        this.isAnthemQuery = z11;
    }

    public /* synthetic */ Revision(String str, ArrayList arrayList, String str2, ArrayList arrayList2, String str3, String str4, b bVar, boolean z10, boolean z11, int i10, C5263g c5263g) {
        this(str, (ArrayList<Operation>) arrayList, (i10 & 4) != 0 ? null : str2, (ArrayList<Edits>) ((i10 & 8) != 0 ? null : arrayList2), (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : bVar, (i10 & 128) != 0 ? true : z10, (i10 & 256) != 0 ? true : z11);
    }

    public static /* synthetic */ void getSafetyMessage$annotations() {
    }

    public static /* synthetic */ void getSynced$annotations() {
    }

    public static /* synthetic */ void isAnthemQuery$annotations() {
    }
}
