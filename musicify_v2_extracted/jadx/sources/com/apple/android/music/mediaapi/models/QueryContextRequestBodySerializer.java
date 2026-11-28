package com.apple.android.music.mediaapi.models;

import E1.M;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.google.android.exoplayer2.util.MimeTypes;
import ek.d;
import gk.p;
import gk.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.o;
import p044bk.c;
import p044bk.i;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContextRequestBodySerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueryContextRequestBodySerializer implements c<QueryContextRequestBody> {
    public static final QueryContextRequestBodySerializer INSTANCE = new QueryContextRequestBodySerializer();
    private static final e descriptor = h.b("QueryContextRequestBody", new e[0]);

    private QueryContextRequestBodySerializer() {
    }

    private static final Unit serialize$lambda$5$lambda$0(QueryContextRequestBody queryContextRequestBody, z putJsonObject) {
        l.g(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, String> entry : queryContextRequestBody.getConcern().entrySet()) {
            M.q(putJsonObject, entry.getKey(), entry.getValue());
        }
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$5$lambda$2(QueryContextRequestBody queryContextRequestBody, z putJsonObject) {
        String string;
        l.g(putJsonObject, "$this$putJsonObject");
        Object obj = queryContextRequestBody.getForm().get("searchTerm");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        M.q(putJsonObject, "searchTerm", string);
        Object obj2 = queryContextRequestBody.getForm().get("queryContext");
        if (!(obj2 instanceof Map)) {
            throw new i("queryContext must be a Map, but was ".concat(obj2 != null ? obj2.getClass().getSimpleName() : "null"));
        }
        z zVar = new z();
        serialize$lambda$5$lambda$2$lambda$1((Map) obj2, zVar);
        putJsonObject.b(zVar.a(), "queryContext");
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$5$lambda$2$lambda$1(Object obj, z putJsonObject) {
        String string;
        String string2;
        String string3;
        String string4;
        l.g(putJsonObject, "$this$putJsonObject");
        Map map = (Map) obj;
        Object obj2 = map.get("highlight");
        String str = "";
        if (obj2 == null || (string = obj2.toString()) == null) {
            string = "";
        }
        M.q(putJsonObject, "highlight", string);
        Object obj3 = map.get(MimeTypes.BASE_TYPE_TEXT);
        if (obj3 == null || (string2 = obj3.toString()) == null) {
            string2 = "";
        }
        M.q(putJsonObject, MimeTypes.BASE_TYPE_TEXT, string2);
        Object obj4 = map.get("citations");
        if (obj4 == null || (string3 = obj4.toString()) == null) {
            string3 = "";
        }
        M.q(putJsonObject, "citations", string3);
        Object obj5 = map.get("disclaimer");
        if (obj5 != null && (string4 = obj5.toString()) != null) {
            str = string4;
        }
        M.q(putJsonObject, "disclaimer", str);
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$5$lambda$4(QueryContextRequestBody queryContextRequestBody, gk.e putJsonArray) {
        l.g(putJsonArray, "$this$putJsonArray");
        if (!queryContextRequestBody.getTarget().isEmpty()) {
            Map<String, String> map = queryContextRequestBody.getTarget().get(0);
            z zVar = new z();
            serialize$lambda$5$lambda$4$lambda$3(map, zVar);
            putJsonArray.a(zVar.a());
        }
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$5$lambda$4$lambda$3(Map map, z addJsonObject) {
        l.g(addJsonObject, "$this$addJsonObject");
        String str = (String) map.get("dataSetId");
        if (str == null) {
            str = "";
        }
        M.q(addJsonObject, "dataSetId", str);
        String str2 = (String) map.get("kind");
        M.q(addJsonObject, "kind", str2 != null ? str2 : "");
        return Unit.f62964a;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public QueryContextRequestBody deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        throw new o("Not implemented");
    }

    @Override // p044bk.j
    public void serialize(d encoder, QueryContextRequestBody value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        z zVar = new z();
        z zVar2 = new z();
        serialize$lambda$5$lambda$0(value, zVar2);
        zVar.b(zVar2.a(), "concern");
        z zVar3 = new z();
        serialize$lambda$5$lambda$2(value, zVar3);
        zVar.b(zVar3.a(), "form");
        gk.e eVar = new gk.e();
        serialize$lambda$5$lambda$4(value, eVar);
        zVar.b(eVar.b(), InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET);
        ((p) encoder).E(zVar.a());
    }
}
