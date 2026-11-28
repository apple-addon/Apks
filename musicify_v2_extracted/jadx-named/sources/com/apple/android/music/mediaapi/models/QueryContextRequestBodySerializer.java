package com.apple.android.music.mediaapi.models;

import ai.C8538o;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.google.android.exoplayer2.util.MimeTypes;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.C18810e;
import p660gk.C18831z;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContextRequestBodySerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class QueryContextRequestBodySerializer implements InterfaceC10091c<QueryContextRequestBody> {
    public static final QueryContextRequestBodySerializer INSTANCE = new QueryContextRequestBodySerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24205b("QueryContextRequestBody", new InterfaceC18177e[0]);

    private QueryContextRequestBodySerializer() {
    }

    private static final Unit serialize$lambda$5$lambda$0(QueryContextRequestBody queryContextRequestBody, C18831z putJsonObject) {
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, String> entry : queryContextRequestBody.getConcern().entrySet()) {
            C0953M.m1676q(putJsonObject, entry.getKey(), entry.getValue());
        }
        return Unit.f64582a;
    }

    private static final Unit serialize$lambda$5$lambda$2(QueryContextRequestBody queryContextRequestBody, C18831z putJsonObject) {
        String string;
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        Object obj = queryContextRequestBody.getForm().get("searchTerm");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        C0953M.m1676q(putJsonObject, "searchTerm", string);
        Object obj2 = queryContextRequestBody.getForm().get("queryContext");
        if (!(obj2 instanceof Map)) {
            throw new C10097i("queryContext must be a Map, but was ".concat(obj2 != null ? obj2.getClass().getSimpleName() : "null"));
        }
        C18831z c18831z = new C18831z();
        serialize$lambda$5$lambda$2$lambda$1((Map) obj2, c18831z);
        putJsonObject.m25080b(c18831z.m25079a(), "queryContext");
        return Unit.f64582a;
    }

    private static final Unit serialize$lambda$5$lambda$2$lambda$1(Object obj, C18831z putJsonObject) {
        String string;
        String string2;
        String string3;
        String string4;
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        Map map = (Map) obj;
        Object obj2 = map.get("highlight");
        String str = "";
        if (obj2 == null || (string = obj2.toString()) == null) {
            string = "";
        }
        C0953M.m1676q(putJsonObject, "highlight", string);
        Object obj3 = map.get(MimeTypes.BASE_TYPE_TEXT);
        if (obj3 == null || (string2 = obj3.toString()) == null) {
            string2 = "";
        }
        C0953M.m1676q(putJsonObject, MimeTypes.BASE_TYPE_TEXT, string2);
        Object obj4 = map.get("citations");
        if (obj4 == null || (string3 = obj4.toString()) == null) {
            string3 = "";
        }
        C0953M.m1676q(putJsonObject, "citations", string3);
        Object obj5 = map.get("disclaimer");
        if (obj5 != null && (string4 = obj5.toString()) != null) {
            str = string4;
        }
        C0953M.m1676q(putJsonObject, "disclaimer", str);
        return Unit.f64582a;
    }

    private static final Unit serialize$lambda$5$lambda$4(QueryContextRequestBody queryContextRequestBody, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        if (!queryContextRequestBody.getTarget().isEmpty()) {
            Map<String, String> map = queryContextRequestBody.getTarget().get(0);
            C18831z c18831z = new C18831z();
            serialize$lambda$5$lambda$4$lambda$3(map, c18831z);
            putJsonArray.m25055a(c18831z.m25079a());
        }
        return Unit.f64582a;
    }

    private static final Unit serialize$lambda$5$lambda$4$lambda$3(Map map, C18831z addJsonObject) {
        C19981l.m26525g(addJsonObject, "$this$addJsonObject");
        String str = (String) map.get("dataSetId");
        if (str == null) {
            str = "";
        }
        C0953M.m1676q(addJsonObject, "dataSetId", str);
        String str2 = (String) map.get("kind");
        C0953M.m1676q(addJsonObject, "kind", str2 != null ? str2 : "");
        return Unit.f64582a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public QueryContextRequestBody deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        throw new C8538o("Not implemented");
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, QueryContextRequestBody value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        C18831z c18831z = new C18831z();
        C18831z c18831z2 = new C18831z();
        serialize$lambda$5$lambda$0(value, c18831z2);
        c18831z.m25080b(c18831z2.m25079a(), "concern");
        C18831z c18831z3 = new C18831z();
        serialize$lambda$5$lambda$2(value, c18831z3);
        c18831z.m25080b(c18831z3.m25079a(), "form");
        C18810e c18810e = new C18810e();
        serialize$lambda$5$lambda$4(value, c18810e);
        c18831z.m25080b(c18810e.m25056b(), InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET);
        ((InterfaceC18821p) encoder).mo25075E(c18831z.m25079a());
    }
}
