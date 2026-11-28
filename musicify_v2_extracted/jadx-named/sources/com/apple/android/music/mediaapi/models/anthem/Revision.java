package com.apple.android.music.mediaapi.models.anthem;

import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p219K6.C3241b;
import p569bk.C10089a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002>=B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013Bm\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0018J'\u0010!\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010*R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b.\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b/\u0010$R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u00100\u0012\u0004\b3\u00104\u001a\u0004\b1\u00102R(\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u00105\u0012\u0004\b:\u00104\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010\u0011\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u00105\u0012\u0004\b<\u00104\u001a\u0004\b\u0011\u00107\"\u0004\b;\u00109¨\u0006?"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "", "", "id", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "Lkotlin/collections/ArrayList;", "operations", "rationale", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "suggestedEdits", "playlistName", "query", "LK6/b;", "safetyMessage", "", "synced", "isAnthemQuery", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;LK6/b;ZZ)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;LK6/b;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/Revision;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "getOperations", "()Ljava/util/ArrayList;", "getRationale", "setRationale", "(Ljava/lang/String;)V", "getSuggestedEdits", "setSuggestedEdits", "(Ljava/util/ArrayList;)V", "getPlaylistName", "getQuery", "LK6/b;", "getSafetyMessage", "()LK6/b;", "getSafetyMessage$annotations", "()V", "Z", "getSynced", "()Z", "setSynced", "(Z)V", "getSynced$annotations", "setAnthemQuery", "isAnthemQuery$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Revision {
    private final String id;
    private boolean isAnthemQuery;
    private final ArrayList<Operation> operations;
    private final String playlistName;
    private final String query;
    private String rationale;
    private final C3241b safetyMessage;
    private ArrayList<Edits> suggestedEdits;
    private boolean synced;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C18545e(OperationTypeSerializer.INSTANCE), null, new C18545e(Edits$$serializer.INSTANCE), null, null, new C10089a(C19965G.f64588a.mo26494b(C3241b.class), new InterfaceC10091c[0])};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Revision$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Revision> serializer() {
            return Revision$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Revision(int i10, String str, ArrayList arrayList, String str2, ArrayList arrayList2, String str3, String str4, C3241b c3241b, C18558k0 c18558k0) {
        if (3 != (i10 & 3)) {
            C2933e.m4762h(i10, 3, Revision$$serializer.INSTANCE.getDescriptor());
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
            this.safetyMessage = c3241b;
        }
        this.synced = true;
        this.isAnthemQuery = true;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Revision self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        output.mo3460w0(serialDesc, 0, self.id);
        output.mo3458v(serialDesc, 1, interfaceC10091cArr[1], self.operations);
        if (output.mo24452u0(serialDesc) || self.rationale != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.rationale);
        }
        if (output.mo24452u0(serialDesc) || self.suggestedEdits != null) {
            output.mo3434Z(serialDesc, 3, interfaceC10091cArr[3], self.suggestedEdits);
        }
        if (output.mo24452u0(serialDesc) || self.playlistName != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.playlistName);
        }
        if (output.mo24452u0(serialDesc) || self.query != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.query);
        }
        if (!output.mo24452u0(serialDesc) && self.safetyMessage == null) {
            return;
        }
        output.mo3434Z(serialDesc, 6, interfaceC10091cArr[6], self.safetyMessage);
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

    public final C3241b getSafetyMessage() {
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

    public Revision(String id2, ArrayList<Operation> operations, String str, ArrayList<Edits> arrayList, String str2, String str3, C3241b c3241b, boolean z10, boolean z11) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(operations, "operations");
        this.id = id2;
        this.operations = operations;
        this.rationale = str;
        this.suggestedEdits = arrayList;
        this.playlistName = str2;
        this.query = str3;
        this.safetyMessage = c3241b;
        this.synced = z10;
        this.isAnthemQuery = z11;
    }

    public /* synthetic */ Revision(String str, ArrayList arrayList, String str2, ArrayList arrayList2, String str3, String str4, C3241b c3241b, boolean z10, boolean z11, int i10, C19976g c19976g) {
        this(str, (ArrayList<Operation>) arrayList, (i10 & 4) != 0 ? null : str2, (ArrayList<Edits>) ((i10 & 8) != 0 ? null : arrayList2), (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : c3241b, (i10 & 128) != 0 ? true : z10, (i10 & 256) != 0 ? true : z11);
    }

    public static /* synthetic */ void getSafetyMessage$annotations() {
    }

    public static /* synthetic */ void getSynced$annotations() {
    }

    public static /* synthetic */ void isAnthemQuery$annotations() {
    }
}
