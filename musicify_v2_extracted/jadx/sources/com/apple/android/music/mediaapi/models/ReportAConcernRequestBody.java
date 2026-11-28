package com.apple.android.music.mediaapi.models;

import Ji.e;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import ek.b;
import fk.C4962e;
import fk.L;
import fk.k0;
import fk.o0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.H;
import p044bk.c;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002&%B5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\b\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR,\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR2\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010!\u0012\u0004\b$\u0010 \u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;", "", "", "kind", "reason", "comments", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "", "concern", "", "contents", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Map;", "getConcern", "()Ljava/util/Map;", "getConcern$annotations", "()V", "Ljava/util/List;", "getContents", "()Ljava/util/List;", "getContents$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class ReportAConcernRequestBody {
    private static final c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, String> concern;
    private final List<Map<String, String>> contents;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<ReportAConcernRequestBody> serializer() {
            return ReportAConcernRequestBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    static {
        o0 o0Var = o0.f58340a;
        $childSerializers = new c[]{new L(o0Var, o0Var), new C4962e(new L(o0Var, o0Var))};
    }

    public /* synthetic */ ReportAConcernRequestBody(int i10, Map map, List list, k0 k0Var) {
        if (3 != (i10 & 3)) {
            e.h(i10, 3, ReportAConcernRequestBody$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.concern = map;
        this.contents = list;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(ReportAConcernRequestBody self, b output, p088dk.e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        output.v(serialDesc, 0, cVarArr[0], self.concern);
        output.v(serialDesc, 1, cVarArr[1], self.contents);
    }

    public final Map<String, String> getConcern() {
        return this.concern;
    }

    public final List<Map<String, String>> getContents() {
        return this.contents;
    }

    public ReportAConcernRequestBody(String kind, String reason, String comments, String str, String str2) {
        l.g(kind, "kind");
        l.g(reason, "reason");
        l.g(comments, "comments");
        this.concern = H.s(new Pair("kind", kind), new Pair("reason", reason), new Pair("comments", comments));
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(H.s(new Pair("id", str), new Pair("type", "songs")));
        }
        if (str2 != null) {
            arrayList.add(H.s(new Pair("id", str2), new Pair("type", Relationship.CREDIT_ARTISTS_RELATIONSHIP_KEY)));
        }
        this.contents = arrayList;
    }

    public static /* synthetic */ void getConcern$annotations() {
    }

    public static /* synthetic */ void getContents$annotations() {
    }
}
