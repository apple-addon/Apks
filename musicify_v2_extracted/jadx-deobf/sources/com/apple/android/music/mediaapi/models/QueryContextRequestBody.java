package com.apple.android.music.mediaapi.models;

import bi.C10056H;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR(\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR.\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b0\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "", "kind", "", "reason", "comments", "queryContext", "Lcom/apple/android/music/model/QueryContext;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V", "concern", "", "getConcern$annotations", "()V", "getConcern", "()Ljava/util/Map;", "form", "getForm$annotations", "getForm", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET, "", "getTarget$annotations", "getTarget", "()Ljava/util/List;", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h(with = QueryContextRequestBodySerializer.class)
public final class QueryContextRequestBody {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, String> concern;
    private final Map<String, Object> form;
    private final List<Map<String, String>> target;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<QueryContextRequestBody> serializer() {
            return QueryContextRequestBodySerializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public QueryContextRequestBody(String kind, String reason, String comments, com.apple.android.music.model.QueryContext queryContext) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(reason, "reason");
        C19981l.m26525g(comments, "comments");
        C19981l.m26525g(queryContext, "queryContext");
        this.concern = C10056H.m14324s(new Pair("kind", kind), new Pair("reason", reason), new Pair("comments", comments));
        HashMap map = new HashMap();
        String searchTerm = queryContext.getSearchTerm();
        map.put("searchTerm", searchTerm == null ? "" : searchTerm);
        String answer = queryContext.getAnswer();
        map.put("queryContext", C10056H.m14324s(new Pair("highlight", answer == null ? "" : answer), new Pair(MimeTypes.BASE_TYPE_TEXT, queryContext.getText()), new Pair("citations", queryContext.getCitations()), new Pair("disclaimer", queryContext.getDisclaimer())));
        this.form = map;
        String dataSetId = queryContext.getDataSetId();
        this.target = C0354c.m568l(C10056H.m14324s(new Pair("dataSetId", dataSetId != null ? dataSetId : ""), new Pair("kind", "search-results")));
    }

    public final Map<String, String> getConcern() {
        return this.concern;
    }

    public final Map<String, Object> getForm() {
        return this.form;
    }

    public final List<Map<String, String>> getTarget() {
        return this.target;
    }

    public static /* synthetic */ void getConcern$annotations() {
    }

    public static /* synthetic */ void getForm$annotations() {
    }

    public static /* synthetic */ void getTarget$annotations() {
    }
}
