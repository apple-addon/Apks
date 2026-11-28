package Re;

import F.C1093a;
import J3.C1344j;
import J4.C1480w1;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C4624j1;
import com.google.android.gms.internal.measurement.C4645m1;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.U4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1956o extends Y3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1985u f18027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final L3 f18028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f18020f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f18021g = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f18022h = {TtmlNode.ATTR_TTS_ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f18023j = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f18024k = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] l = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String[] f18025x = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f18026y = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final String[] f18017H = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final String[] f18018L = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final String[] f18019M = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    public C1956o(c4 c4Var) {
        super(c4Var);
        this.f18028e = new L3(this.f18141a.f17572H);
        this.f18027d = new C1985u(this, this.f18141a.f17583a);
    }

    public static void F(ContentValues contentValues, Object obj) {
        C5538m.e("value");
        C5538m.h(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    public static String Z(ArrayList arrayList) {
        return arrayList.isEmpty() ? "" : F9.j.c(" AND (upload_type IN (", TextUtils.join(", ", arrayList), "))");
    }

    public final List<h4> A(String str, U3 u9, int i10) throws Throwable {
        C1956o c1956o = this;
        Cursor cursor = null;
        if (!c1956o.f18141a.f17595g.r(null, I.f17325O0)) {
            return Collections.EMPTY_LIST;
        }
        C5538m.e(str);
        c1956o.g();
        c1956o.m();
        try {
            try {
                Cursor cursorQuery = c1956o.p().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "app_id=?" + Z(u9.f17653a) + " AND NOT " + c1956o.V(), new String[]{str}, null, null, "creation_timestamp ASC", i10 > 0 ? String.valueOf(i10) : null);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        long j10 = cursorQuery.getLong(0);
                        byte[] blob = cursorQuery.getBlob(2);
                        String string = cursorQuery.getString(3);
                        String string2 = cursorQuery.getString(4);
                        int i11 = cursorQuery.getInt(5);
                        int i12 = cursorQuery.getInt(6);
                        cursorQuery.getLong(7);
                        h4 h4VarX = c1956o.x(str, j10, blob, string, string2, i11, i12, cursorQuery.getLong(8), cursorQuery.getLong(9));
                        if (h4VarX != null) {
                            arrayList.add(h4VarX);
                        }
                        c1956o = this;
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e10) {
                    e = e10;
                    cursor = cursorQuery;
                    j().f17991f.c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                    List<h4> list = Collections.EMPTY_LIST;
                    if (cursor != null) {
                        cursor.close();
                    }
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (SQLiteException e11) {
            e = e11;
        }
    }

    public final List<C1926i> B(String str, String str2, String str3) {
        C5538m.e(str);
        g();
        m();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb2.append(" and name glob ?");
        }
        return C(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List<C1926i> C(String str, String[] strArr) {
        g();
        m();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = p().query("conditional_properties", new String[]{"app_id", TtmlNode.ATTR_TTS_ORIGIN, "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objY = y(cursorQuery, 3);
                    boolean z10 = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j10 = cursorQuery.getLong(6);
                    j4 j4VarH = h();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<G> creator = G.CREATOR;
                    G g10 = (G) j4VarH.v(blob, creator);
                    arrayList.add(new C1926i(string, string2, new i4(cursorQuery.getLong(10), objY, string3, string2), cursorQuery.getLong(8), z10, string4, g10, j10, (G) h().v(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (G) h().v(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                j().f17991f.a(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), "Read more than the max allowed conditional properties, ignoring extra");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e10) {
                j().f17991f.a(e10, "Error querying conditional user property value");
                List<C1926i> list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    public final void D(P p8, boolean z10) {
        g();
        m();
        String strF = p8.f();
        C5538m.h(strF);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strF);
        c4 c4Var = this.f17645b;
        if (z10) {
            contentValues.put("app_instance_id", (String) null);
        } else if (c4Var.M(strF).i(C2007y1.a.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", p8.g());
        }
        contentValues.put("gmp_app_id", p8.j());
        boolean zI = c4Var.M(strF).i(C2007y1.a.AD_STORAGE);
        R0 r10 = p8.f17527a;
        if (zI) {
            O0 o10 = r10.f17601k;
            R0.h(o10);
            o10.g();
            contentValues.put("resettable_device_id_hash", p8.f17531e);
        }
        O0 o11 = r10.f17601k;
        R0.h(o11);
        o11.g();
        contentValues.put("last_bundle_index", Long.valueOf(p8.f17533g));
        O0 o12 = r10.f17601k;
        R0.h(o12);
        o12.g();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(p8.f17534h));
        O0 o13 = r10.f17601k;
        R0.h(o13);
        o13.g();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(p8.f17535i));
        contentValues.put("app_version", p8.h());
        O0 o14 = r10.f17601k;
        R0.h(o14);
        o14.g();
        contentValues.put("app_store", p8.l);
        O0 o15 = r10.f17601k;
        R0.h(o15);
        o15.g();
        contentValues.put("gmp_version", Long.valueOf(p8.f17538m));
        O0 o16 = r10.f17601k;
        R0.h(o16);
        o16.g();
        contentValues.put("dev_cert_hash", Long.valueOf(p8.f17539n));
        O0 o17 = r10.f17601k;
        R0.h(o17);
        o17.g();
        contentValues.put("measurement_enabled", Boolean.valueOf(p8.f17540o));
        O0 o18 = r10.f17601k;
        R0.h(o18);
        o18.g();
        contentValues.put("day", Long.valueOf(p8.f17517K));
        O0 o19 = r10.f17601k;
        R0.h(o19);
        o19.g();
        contentValues.put("daily_public_events_count", Long.valueOf(p8.f17518L));
        R0.h(o19);
        o19.g();
        contentValues.put("daily_events_count", Long.valueOf(p8.f17519M));
        R0.h(o19);
        o19.g();
        contentValues.put("daily_conversions_count", Long.valueOf(p8.f17520N));
        O0 o20 = r10.f17601k;
        R0.h(o20);
        o20.g();
        contentValues.put("config_fetched_time", Long.valueOf(p8.f17525S));
        O0 o21 = r10.f17601k;
        R0.h(o21);
        o21.g();
        contentValues.put("failed_config_fetch_time", Long.valueOf(p8.f17526T));
        contentValues.put("app_version_int", Long.valueOf(p8.y()));
        contentValues.put("firebase_instance_id", p8.i());
        R0.h(o19);
        o19.g();
        contentValues.put("daily_error_events_count", Long.valueOf(p8.f17521O));
        R0.h(o19);
        o19.g();
        contentValues.put("daily_realtime_events_count", Long.valueOf(p8.f17522P));
        R0.h(o19);
        o19.g();
        contentValues.put("health_monitor_sample", p8.f17523Q);
        contentValues.put("android_id", (Long) 0L);
        O0 o22 = r10.f17601k;
        R0.h(o22);
        o22.g();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(p8.f17541p));
        contentValues.put("admob_app_id", p8.d());
        contentValues.put("dynamite_version", Long.valueOf(p8.N()));
        if (c4Var.M(strF).i(C2007y1.a.ANALYTICS_STORAGE)) {
            O0 o23 = r10.f17601k;
            R0.h(o23);
            o23.g();
            contentValues.put("session_stitching_token", p8.f17546u);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(p8.n()));
        O0 o24 = r10.f17601k;
        R0.h(o24);
        o24.g();
        contentValues.put("target_os_version", Long.valueOf(p8.w));
        O0 o25 = r10.f17601k;
        R0.h(o25);
        o25.g();
        contentValues.put("session_stitching_token_hash", Long.valueOf(p8.f17548x));
        C4697t5.a();
        R0 r11 = this.f18141a;
        if (r11.f17595g.r(strF, I.f17337U0)) {
            O0 o26 = r10.f17601k;
            R0.h(o26);
            o26.g();
            contentValues.put("ad_services_version", Integer.valueOf(p8.f17549y));
            O0 o27 = r10.f17601k;
            R0.h(o27);
            o27.g();
            contentValues.put("attribution_eligibility_status", Long.valueOf(p8.f17509C));
        }
        O0 o28 = r10.f17601k;
        R0.h(o28);
        o28.g();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(p8.f17550z));
        contentValues.put("npa_metadata_value", p8.U());
        O0 o29 = r10.f17601k;
        R0.h(o29);
        o29.g();
        contentValues.put("bundle_delivery_index", Long.valueOf(p8.f17513G));
        contentValues.put("sgtm_preview_key", p8.l());
        R0.h(o19);
        o19.g();
        contentValues.put("dma_consent_state", Integer.valueOf(p8.f17511E));
        R0.h(o19);
        o19.g();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(p8.f17512F));
        contentValues.put("serialized_npa_metadata", p8.k());
        if (r11.f17595g.r(strF, I.f17325O0)) {
            contentValues.put("client_upload_eligibility", Integer.valueOf(p8.o()));
        }
        O0 o30 = r10.f17601k;
        R0.h(o30);
        o30.g();
        ArrayList arrayList = p8.f17545t;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                j().f17994j.a(strF, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        U4.f53616b.get();
        if (r11.f17595g.r(null, I.f17313I0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        O0 o31 = r10.f17601k;
        R0.h(o31);
        o31.g();
        contentValues.put("unmatched_pfo", p8.f17507A);
        O0 o32 = r10.f17601k;
        R0.h(o32);
        o32.g();
        contentValues.put("unmatched_uwa", p8.f17508B);
        O0 o33 = r10.f17601k;
        R0.h(o33);
        o33.g();
        contentValues.put("ad_campaign_info", p8.f17515I);
        try {
            SQLiteDatabase sQLiteDatabaseP = p();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strF}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                j().f17991f.a(C1947m0.m(strF), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e10) {
            j().f17991f.c("Error storing app. appId", C1947m0.m(strF), e10);
        }
    }

    public final void E(ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseP = p();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                j().f17993h.a(C1947m0.m("app_id"), "Value of the primary key is not set.");
            } else if (sQLiteDatabaseP.update("consent_settings", contentValues, "app_id = ?", new String[]{asString}) == 0 && sQLiteDatabaseP.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                j().f17991f.c("Failed to insert/update table (got -1). key", C1947m0.m("consent_settings"), C1947m0.m("app_id"));
            }
        } catch (SQLiteException e10) {
            j().f17991f.d("Error storing into table. key", C1947m0.m("consent_settings"), C1947m0.m("app_id"), e10);
        }
    }

    public final void G(com.google.android.gms.internal.measurement.O1 o10, boolean z10) {
        g();
        m();
        C5538m.e(o10.J());
        if (!o10.C0()) {
            throw new IllegalStateException();
        }
        y0();
        this.f18141a.f17572H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jX1 = o10.X1();
        S<Long> s10 = I.f17328Q;
        if (jX1 < jCurrentTimeMillis - s10.a(null).longValue() || o10.X1() > s10.a(null).longValue() + jCurrentTimeMillis) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17994j.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C1947m0.m(o10.J()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(o10.X1()));
        }
        try {
            byte[] bArrT = h().T(o10.j());
            C1947m0 c1947m0J2 = j();
            c1947m0J2.f17987H.a(Integer.valueOf(bArrT.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", o10.J());
            contentValues.put("bundle_end_timestamp", Long.valueOf(o10.X1()));
            contentValues.put("data", bArrT);
            contentValues.put("has_realtime", Integer.valueOf(z10 ? 1 : 0));
            if (o10.J0()) {
                contentValues.put("retry_count", Integer.valueOf(o10.s1()));
            }
            try {
                if (p().insert("queue", null, contentValues) == -1) {
                    j().f17991f.a(C1947m0.m(o10.J()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e10) {
                C1947m0 c1947m0J3 = j();
                c1947m0J3.f17991f.c("Error storing bundle. appId", C1947m0.m(o10.J()), e10);
            }
        } catch (IOException e11) {
            C1947m0 c1947m0J4 = j();
            c1947m0J4.f17991f.c("Data loss. Failed to serialize bundle. appId", C1947m0.m(o10.J()), e11);
        }
    }

    public final void H(Long l10) {
        g();
        m();
        if (this.f18141a.f17595g.r(null, I.f17319L0)) {
            try {
                if (p().delete("upload_queue", "rowid=?", new String[]{String.valueOf(l10)}) != 1) {
                    j().f17994j.b("Deleted fewer rows from upload_queue than expected");
                }
            } catch (SQLiteException e10) {
                j().f17991f.a(e10, "Failed to delete a MeasurementBatch in a upload_queue table");
                throw e10;
            }
        }
    }

    public final void I(String str, C c10) {
        C5538m.h(c10);
        g();
        m();
        ContentValues contentValues = new ContentValues();
        String str2 = c10.f17195a;
        contentValues.put("app_id", str2);
        contentValues.put("name", c10.f17196b);
        contentValues.put("lifetime_count", Long.valueOf(c10.f17197c));
        contentValues.put("current_bundle_count", Long.valueOf(c10.f17198d));
        contentValues.put("last_fire_timestamp", Long.valueOf(c10.f17200f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(c10.f17201g));
        contentValues.put("last_bundled_day", c10.f17202h);
        contentValues.put("last_sampled_complex_event_id", c10.f17203i);
        contentValues.put("last_sampling_rate", c10.f17204j);
        contentValues.put("current_session_count", Long.valueOf(c10.f17199e));
        Boolean bool = c10.f17205k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (p().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                j().f17991f.a(C1947m0.m(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e10) {
            j().f17991f.c("Error storing event aggregates. appId", C1947m0.m(str2), e10);
        }
    }

    public final void J(String str, C2007y1 c2007y1) {
        C5538m.h(str);
        g();
        m();
        c0(str, n0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", c2007y1.l());
        E(contentValues);
    }

    public final void K(String str, O3 o10) {
        g();
        m();
        C5538m.e(str);
        this.f18141a.f17572H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        S<Long> s10 = I.f17401t0;
        long jLongValue = jCurrentTimeMillis - s10.a(null).longValue();
        long j10 = o10.f17505b;
        if (j10 < jLongValue || j10 > s10.a(null).longValue() + jCurrentTimeMillis) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17994j.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", C1947m0.m(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j10));
        }
        j().f17987H.b("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", o10.f17504a);
        contentValues.put("source", Integer.valueOf(o10.f17506c));
        contentValues.put("timestamp_millis", Long.valueOf(j10));
        try {
            if (p().insert("trigger_uris", null, contentValues) == -1) {
                j().f17991f.a(C1947m0.m(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J2 = j();
            c1947m0J2.f17991f.c("Error storing trigger URI. appId", C1947m0.m(str), e10);
        }
    }

    public final void L(String str, Long l10, long j10, com.google.android.gms.internal.measurement.J1 j11) {
        g();
        m();
        C5538m.h(j11);
        C5538m.e(str);
        byte[] bArrJ = j11.j();
        C1947m0 c1947m0J = j();
        c1947m0J.f17987H.c("Saving complex main event, appId, data size", this.f18141a.f17603y.c(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", bArrJ);
        try {
            if (p().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                j().f17991f.a(C1947m0.m(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J2 = j();
            c1947m0J2.f17991f.c("Error storing complex main event. appId", C1947m0.m(str), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[LOOP:2: B:49:0x0100->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    public final void M(String str, Long l10, String str2, Bundle bundle) throws Throwable {
        long j10;
        String str3;
        ContentValues contentValues;
        Cursor cursorQuery;
        com.google.android.gms.internal.measurement.O1 o10;
        Iterator<E> it;
        String str4 = str;
        C5538m.h(bundle);
        g();
        m();
        Cursor cursor = null;
        C1980t c1980t = (!this.f18141a.f17595g.r(null, I.f17362e1) || l10 == null) ? new C1980t(this, str4) : new C1980t(this, str4, l10.longValue());
        List<r> listA = c1980t.a();
        while (!listA.isEmpty()) {
            for (r rVar : listA) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            cursorQuery = p().query("raw_events_metadata", new String[]{TtmlNode.TAG_METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(rVar.f18076b)}, null, null, "rowid", "2");
                            try {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        try {
                                            o10 = (com.google.android.gms.internal.measurement.O1) ((com.google.android.gms.internal.measurement.O1.a) j4.y(com.google.android.gms.internal.measurement.O1.p2(), cursorQuery.getBlob(0))).i();
                                            try {
                                                if (cursorQuery.moveToNext()) {
                                                    j().f17994j.a(C1947m0.m(str4), "Get multiple raw event metadata records, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                cursorQuery.close();
                                            } catch (SQLiteException e10) {
                                                e = e10;
                                                j().f17991f.c("Data loss. Error selecting raw event. appId", C1947m0.m(str4), e);
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                            }
                                        } catch (IOException e11) {
                                            j().f17991f.c("Data loss. Failed to merge raw event metadata. appId", C1947m0.m(str4), e11);
                                            cursorQuery.close();
                                            o10 = null;
                                        }
                                        if (o10 != null) {
                                            it = o10.c0().iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (((com.google.android.gms.internal.measurement.T1) it.next()).H().equals(str2)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        j().f17991f.a(C1947m0.m(str4), "Raw event metadata record is missing. appId");
                                        cursorQuery.close();
                                    }
                                    o10 = null;
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    o10 = null;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                            cursorQuery = null;
                            o10 = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        if (o10 != null) {
                            it = o10.c0().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((com.google.android.gms.internal.measurement.T1) it.next()).H().equals(str2)) {
                                    }
                                }
                            }
                        }
                    }
                    long jUpdate = p().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j10)});
                    if (jUpdate != 1) {
                        j().f17991f.c("Failed to update raw event. appId, updatedRows", C1947m0.m(str3), Long.valueOf(jUpdate));
                    }
                } catch (SQLiteException e14) {
                    j().f17991f.c("Error updating raw event. appId", C1947m0.m(str3), e14);
                }
                j4 j4VarH = h();
                com.google.android.gms.internal.measurement.J1 j11 = rVar.f18078d;
                Bundle bundle2 = new Bundle();
                for (com.google.android.gms.internal.measurement.L1 l11 : j11.J()) {
                    if (l11.M()) {
                        bundle2.putDouble(l11.J(), l11.t());
                    } else if (l11.N()) {
                        bundle2.putFloat(l11.J(), l11.A());
                    } else if (l11.O()) {
                        bundle2.putLong(l11.J(), l11.F());
                    } else if (l11.Q()) {
                        bundle2.putString(l11.J(), l11.K());
                    } else if (l11.L().isEmpty()) {
                        j4VarH.j().f17991f.a(l11, "Unexpected parameter type for parameter");
                    } else {
                        bundle2.putParcelableArray(l11.J(), j4.U((com.google.android.gms.internal.measurement.C3) l11.L()));
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                if (string == null) {
                    string = "";
                }
                e().D(bundle2, bundle);
                com.google.android.gms.internal.measurement.J1 j12 = rVar.f18078d;
                D d10 = new D(this.f18141a, string, str4, j12.I(), j12.F(), j12.E(), bundle2);
                j10 = rVar.f18075a;
                g();
                m();
                str3 = d10.f17212a;
                C5538m.e(str3);
                byte[] bArrJ = h().w(d10).j();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put("name", d10.f17213b);
                contentValues.put("timestamp", Long.valueOf(d10.f17215d));
                contentValues.put("metadata_fingerprint", Long.valueOf(rVar.f18076b));
                contentValues.put("data", bArrJ);
                contentValues.put("realtime", Integer.valueOf(rVar.f18077c ? 1 : 0));
                str4 = str;
            }
            listA = c1980t.a();
            str4 = str;
        }
    }

    public final void N(String str, String str2) {
        C5538m.e(str);
        C5538m.e(str2);
        g();
        m();
        try {
            p().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17991f.d("Error deleting conditional property", C1947m0.m(str), this.f18141a.f17603y.g(str2), e10);
        }
    }

    public final void O(ArrayList arrayList) {
        g();
        m();
        C5538m.h(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (U()) {
            String strC = F9.j.c("(", TextUtils.join(",", arrayList), ")");
            if (X("SELECT COUNT(1) FROM queue WHERE rowid IN " + strC + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                j().f17994j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                p().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strC + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e10) {
                j().f17991f.a(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final boolean P(C1926i c1926i) {
        g();
        m();
        String str = c1926i.f17866a;
        C5538m.h(str);
        if (j0(str, c1926i.f17868c.f17890b) == null && X("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, c1926i.f17867b);
        contentValues.put("name", c1926i.f17868c.f17890b);
        Object objA = c1926i.f17868c.a();
        C5538m.h(objA);
        F(contentValues, objA);
        contentValues.put("active", Boolean.valueOf(c1926i.f17870e));
        contentValues.put("trigger_event_name", c1926i.f17871f);
        contentValues.put("trigger_timeout", Long.valueOf(c1926i.f17873h));
        e();
        contentValues.put("timed_out_event", o4.Y(c1926i.f17872g));
        contentValues.put("creation_timestamp", Long.valueOf(c1926i.f17869d));
        e();
        contentValues.put("triggered_event", o4.Y(c1926i.f17874j));
        contentValues.put("triggered_timestamp", Long.valueOf(c1926i.f17868c.f17891c));
        contentValues.put("time_to_live", Long.valueOf(c1926i.f17875k));
        e();
        contentValues.put("expired_event", o4.Y(c1926i.l));
        try {
            if (p().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            j().f17991f.a(C1947m0.m(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17991f.c("Error storing conditional user property", C1947m0.m(str), e10);
            return true;
        }
    }

    public final boolean Q(D d10, long j10, boolean z10) {
        g();
        m();
        String str = d10.f17212a;
        C5538m.e(str);
        byte[] bArrJ = h().w(d10).j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("name", d10.f17213b);
        contentValues.put("timestamp", Long.valueOf(d10.f17215d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j10));
        contentValues.put("data", bArrJ);
        contentValues.put("realtime", Integer.valueOf(z10 ? 1 : 0));
        try {
            if (p().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            j().f17991f.a(C1947m0.m(str), "Failed to insert raw event (got -1). appId");
            return false;
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17991f.c("Error storing raw event. appId", C1947m0.m(str), e10);
            return false;
        }
    }

    public final boolean R(l4 l4Var) {
        g();
        m();
        String str = l4Var.f17981a;
        String str2 = l4Var.f17983c;
        l4 l4VarJ0 = j0(str, str2);
        String str3 = l4Var.f17982b;
        if (l4VarJ0 == null) {
            if (o4.o0(str2)) {
                if (X("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(this.f18141a.f17595g.m(str, I.f17336U), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str2) && X("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, str3);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(l4Var.f17984d));
        F(contentValues, l4Var.f17985e);
        try {
            if (p().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            j().f17991f.a(C1947m0.m(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e10) {
            j().f17991f.c("Error storing user property. appId", C1947m0.m(str), e10);
            return true;
        }
    }

    public final boolean S(String str, int i10, C4624j1 c4624j1) {
        m();
        g();
        C5538m.e(str);
        C5538m.h(c4624j1);
        if (c4624j1.B().isEmpty()) {
            j().f17994j.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", C1947m0.m(str), Integer.valueOf(i10), String.valueOf(c4624j1.H() ? Integer.valueOf(c4624j1.x()) : null));
            return false;
        }
        byte[] bArrJ = c4624j1.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        contentValues.put("filter_id", c4624j1.H() ? Integer.valueOf(c4624j1.x()) : null);
        contentValues.put("event_name", c4624j1.B());
        contentValues.put("session_scoped", c4624j1.I() ? Boolean.valueOf(c4624j1.F()) : null);
        contentValues.put("data", bArrJ);
        try {
            if (p().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            j().f17991f.a(C1947m0.m(str), "Failed to insert event filter (got -1). appId");
            return true;
        } catch (SQLiteException e10) {
            j().f17991f.c("Error storing event filter. appId", C1947m0.m(str), e10);
            return false;
        }
    }

    public final boolean T(String str, int i10, C4645m1 c4645m1) {
        m();
        g();
        C5538m.e(str);
        C5538m.h(c4645m1);
        if (c4645m1.y().isEmpty()) {
            j().f17994j.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", C1947m0.m(str), Integer.valueOf(i10), String.valueOf(c4645m1.C() ? Integer.valueOf(c4645m1.t()) : null));
            return false;
        }
        byte[] bArrJ = c4645m1.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        contentValues.put("filter_id", c4645m1.C() ? Integer.valueOf(c4645m1.t()) : null);
        contentValues.put("property_name", c4645m1.y());
        contentValues.put("session_scoped", c4645m1.D() ? Boolean.valueOf(c4645m1.B()) : null);
        contentValues.put("data", bArrJ);
        try {
            if (p().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            j().f17991f.a(C1947m0.m(str), "Failed to insert property filter (got -1). appId");
            return false;
        } catch (SQLiteException e10) {
            j().f17991f.c("Error storing property filter. appId", C1947m0.m(str), e10);
            return false;
        }
    }

    public final boolean U() {
        return this.f18141a.f17583a.getDatabasePath("google_app_measurement.db").exists();
    }

    public final String V() {
        this.f18141a.f17572H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        B2 b10 = B2.GOOGLE_SIGNAL;
        int iA = b10.a();
        Long lA = I.f17330R.a(null);
        lA.getClass();
        return C1344j.e("(", "(upload_type = " + iA + " AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + lA + ")", " OR ", "(upload_type != " + b10.a() + " AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + I.f17328Q.a(null).longValue() + ")", ")");
    }

    public final long W(String str) {
        C5538m.e(str);
        C5538m.e("first_open_count");
        g();
        m();
        SQLiteDatabase sQLiteDatabaseP = p();
        sQLiteDatabaseP.beginTransaction();
        long j10 = 0;
        try {
            try {
                long jR = r(-1L, "select first_open_count from app2 where app_id=?", new String[]{str});
                if (jR == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        j().f17991f.c("Failed to insert column (got -1). appId", C1947m0.m(str), "first_open_count");
                        return -1L;
                    }
                    jR = 0;
                    j().f17991f.d("Error inserting column. appId", C1947m0.m(str), "first_open_count", e);
                    return j10;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jR));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        j().f17991f.c("Failed to update column (got 0). appId", C1947m0.m(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jR;
                } catch (SQLiteException e10) {
                    long j11 = jR;
                    e = e10;
                    j10 = j11;
                }
            } finally {
                sQLiteDatabaseP.endTransaction();
            }
        } catch (SQLiteException e11) {
            e = e11;
        }
    }

    public final long X(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = p().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                j().f17991f.c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    public final String Y(long j10) throws Throwable {
        Cursor cursorRawQuery;
        g();
        m();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = p().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf((long) j10)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    j().f17987H.b("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e10) {
                    e = e10;
                    j().f17991f.a(e, "Error selecting expired configs");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r10 = j10;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    public final List<l4> a0(String str, String str2, String str3) {
        C1956o c1956o;
        String string;
        C5538m.e(str);
        g();
        m();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str4 = str;
                arrayList2.add(str4);
                StringBuilder sb2 = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    string = str2;
                } else {
                    string = str2;
                    try {
                        arrayList2.add(string);
                        sb2.append(" and origin=?");
                    } catch (SQLiteException e10) {
                        e = e10;
                        c1956o = this;
                        c1956o.j().f17991f.d("(2)Error querying user properties", C1947m0.m(str), string, e);
                        List<l4> list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + "*");
                    sb2.append(" and name glob ?");
                }
                cursorQuery = p().query("user_attributes", new String[]{"name", "set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN}, sb2.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string2 = cursorQuery.getString(0);
                    long j10 = cursorQuery.getLong(1);
                    c1956o = this;
                    try {
                        Object objY = c1956o.y(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objY == null) {
                            c1956o.j().f17991f.d("(2)Read invalid user property value, ignoring it", C1947m0.m(str4), string, str3);
                        } else {
                            arrayList.add(new l4(str4, string, string2, j10, objY));
                        }
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str4 = str;
                    } catch (SQLiteException e11) {
                        e = e11;
                        c1956o.j().f17991f.d("(2)Error querying user properties", C1947m0.m(str), string, e);
                        List<l4> list2 = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list2;
                    }
                }
                j().f17991f.a(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), "Read more than the max allowed user properties, ignoring excess");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e12) {
                e = e12;
                c1956o = this;
                string = str2;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    public final void b0(Long l10) {
        String str;
        g();
        m();
        R0 r10 = this.f18141a;
        if (r10.f17595g.r(null, I.f17319L0) && U()) {
            if (X("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l10 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                j().f17994j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseP = p();
                if (r10.f17595g.r(null, I.f17325O0)) {
                    r10.f17572H.getClass();
                    str = " SET retry_count = retry_count + 1, last_upload_timestamp = " + System.currentTimeMillis();
                } else {
                    str = " SET retry_count = retry_count + 1 ";
                }
                sQLiteDatabaseP.execSQL("UPDATE upload_queue" + str + " WHERE rowid = " + l10 + " AND retry_count < 2147483647");
            } catch (SQLiteException e10) {
                j().f17991f.a(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final void c0(String str, C2007y1 c2007y1) {
        C5538m.h(str);
        C5538m.h(c2007y1);
        g();
        m();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c2007y1.l());
        contentValues.put("consent_source", Integer.valueOf(c2007y1.f18230b));
        E(contentValues);
    }

    public final void d0(String str, ArrayList arrayList) {
        C5538m.e(str);
        m();
        g();
        SQLiteDatabase sQLiteDatabaseP = p();
        try {
            long jX = X("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, this.f18141a.f17595g.m(str, I.f17334T)));
            if (jX <= iMax) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Integer num = (Integer) arrayList.get(i10);
                if (num == null) {
                    return;
                }
                arrayList2.add(Integer.toString(num.intValue()));
            }
            sQLiteDatabaseP.delete("audience_filter_values", F9.j.c("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", F9.j.c("(", TextUtils.join(",", arrayList2), ")"), " order by rowid desc limit -1 offset ?)"), new String[]{str, Integer.toString(iMax)});
        } catch (SQLiteException e10) {
            j().f17991f.c("Database error querying filters. appId", C1947m0.m(str), e10);
        }
    }

    public final long e0(String str) {
        C5538m.e(str);
        return r(0L, "select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str});
    }

    public final C1926i f0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        R0 r10 = this.f18141a;
        C5538m.e(str);
        C5538m.e(str2);
        g();
        m();
        Cursor cursor = null;
        try {
            cursorQuery = p().query("conditional_properties", new String[]{TtmlNode.ATTR_TTS_ORIGIN, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objY = y(cursorQuery, 1);
                    boolean z10 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j10 = cursorQuery.getLong(4);
                    j4 j4VarH = h();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<G> creator = G.CREATOR;
                    str3 = str2;
                    try {
                        C1926i c1926i = new C1926i(str, str4, new i4(cursorQuery.getLong(8), objY, str3, str4), cursorQuery.getLong(6), z10, string2, (G) j4VarH.v(blob, creator), j10, (G) h().v(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (G) h().v(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            j().f17991f.c("Got multiple records for conditional property, expected one", C1947m0.m(str), r10.f17603y.g(str3));
                        }
                        cursorQuery.close();
                        return c1926i;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str3 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        j().f17991f.d("Error querying conditional property", C1947m0.m(str), r10.f17603y.g(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0128  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C g0(String str, String str2, String str3) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        C5538m.e(str2);
        C5538m.e(str3);
        g();
        m();
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                cursorQuery = p().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    long j11 = cursorQuery.getLong(1);
                    long j12 = cursorQuery.getLong(2);
                    long j13 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    C c10 = new C(str2, str3, j10, j11, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j12, j13, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        j().f17991f.a(C1947m0.m(str2), "Got multiple records for event aggregates, expected one. appId");
                    }
                    cursorQuery.close();
                    return c10;
                } catch (SQLiteException e10) {
                    e = e10;
                    j().f17991f.d("Error querying events. appId", C1947m0.m(str2), this.f18141a.f17603y.c(str3), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteCursor = "current_bundle_count";
                if (sQLiteCursor != 0) {
                    sQLiteCursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (sQLiteCursor != 0) {
                sQLiteCursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x03fd  */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00aa: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:171), block:B:12:0x00aa */
    public final P h0(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        Boolean boolValueOf;
        String string;
        c4 c4Var = this.f17645b;
        C5538m.e(str);
        g();
        m();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = p().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    P p8 = new P(c4Var.f17778x, str);
                    R0 r10 = p8.f17527a;
                    C2007y1 c2007y1M = c4Var.M(str);
                    C2007y1.a aVar = C2007y1.a.ANALYTICS_STORAGE;
                    if (c2007y1M.i(aVar)) {
                        p8.q(cursorQuery.getString(0));
                    }
                    boolean z10 = true;
                    p8.C(cursorQuery.getString(1));
                    if (c4Var.M(str).i(C2007y1.a.AD_STORAGE)) {
                        p8.G(cursorQuery.getString(2));
                    }
                    p8.Q(cursorQuery.getLong(3));
                    p8.R(cursorQuery.getLong(4));
                    p8.P(cursorQuery.getLong(5));
                    p8.x(cursorQuery.getString(6));
                    p8.u(cursorQuery.getString(7));
                    p8.M(cursorQuery.getLong(8));
                    p8.J(cursorQuery.getLong(9));
                    p8.r(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    p8.I(cursorQuery.getLong(11));
                    p8.F(cursorQuery.getLong(12));
                    p8.D(cursorQuery.getLong(13));
                    p8.z(cursorQuery.getLong(14));
                    p8.w(cursorQuery.getLong(15));
                    p8.L(cursorQuery.getLong(16));
                    p8.p(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    p8.A(cursorQuery.getString(18));
                    p8.B(cursorQuery.getLong(19));
                    p8.H(cursorQuery.getLong(20));
                    p8.E(cursorQuery.getString(21));
                    boolean z11 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    O0 o10 = r10.f17601k;
                    R0.h(o10);
                    o10.g();
                    p8.f17524R |= p8.f17541p != z11;
                    p8.f17541p = z11;
                    p8.b(cursorQuery.getString(24));
                    p8.K(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        p8.c(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    if (c4Var.M(str).i(aVar)) {
                        String string2 = cursorQuery.getString(28);
                        O0 o11 = r10.f17601k;
                        R0.h(o11);
                        o11.g();
                        p8.f17524R |= !Objects.equals(p8.f17546u, string2);
                        p8.f17546u = string2;
                    }
                    boolean z12 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                    O0 o12 = r10.f17601k;
                    R0.h(o12);
                    o12.g();
                    p8.f17524R |= p8.f17547v != z12;
                    p8.f17547v = z12;
                    p8.O(cursorQuery.getLong(39));
                    String string3 = cursorQuery.getString(36);
                    O0 o13 = r10.f17601k;
                    R0.h(o13);
                    o13.g();
                    p8.f17524R |= p8.f17510D != string3;
                    p8.f17510D = string3;
                    p8.T(cursorQuery.getLong(30));
                    p8.S(cursorQuery.getLong(31));
                    C4697t5.a();
                    R0 r11 = this.f18141a;
                    if (r11.f17595g.r(str, I.f17337U0)) {
                        int i10 = cursorQuery.getInt(32);
                        O0 o14 = r10.f17601k;
                        R0.h(o14);
                        o14.g();
                        p8.f17524R |= p8.f17549y != i10;
                        p8.f17549y = i10;
                        p8.t(cursorQuery.getLong(35));
                    }
                    boolean z13 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                    O0 o15 = r10.f17601k;
                    R0.h(o15);
                    o15.g();
                    p8.f17524R |= p8.f17550z != z13;
                    p8.f17550z = z13;
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    O0 o16 = r10.f17601k;
                    R0.h(o16);
                    o16.g();
                    p8.f17524R |= !Objects.equals(p8.f17543r, boolValueOf);
                    p8.f17543r = boolValueOf;
                    p8.v(cursorQuery.getInt(37));
                    p8.s(cursorQuery.getInt(38));
                    if (cursorQuery.isNull(40)) {
                        string = "";
                    } else {
                        string = cursorQuery.getString(40);
                        C5538m.h(string);
                    }
                    O0 o17 = r10.f17601k;
                    R0.h(o17);
                    o17.g();
                    p8.f17524R |= p8.f17514H != string;
                    p8.f17514H = string;
                    if (!cursorQuery.isNull(41)) {
                        Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                        O0 o18 = r10.f17601k;
                        R0.h(o18);
                        o18.g();
                        p8.f17524R |= !Objects.equals(p8.f17507A, lValueOf);
                        p8.f17507A = lValueOf;
                    }
                    if (!cursorQuery.isNull(42)) {
                        Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                        O0 o19 = r10.f17601k;
                        R0.h(o19);
                        o19.g();
                        p8.f17524R |= !Objects.equals(p8.f17508B, lValueOf2);
                        p8.f17508B = lValueOf2;
                    }
                    byte[] blob = cursorQuery.getBlob(43);
                    O0 o20 = r10.f17601k;
                    R0.h(o20);
                    o20.g();
                    p8.f17524R |= p8.f17515I != blob;
                    p8.f17515I = blob;
                    if (r11.f17595g.r(str, I.f17325O0) && !cursorQuery.isNull(44)) {
                        int i11 = cursorQuery.getInt(44);
                        O0 o21 = r10.f17601k;
                        R0.h(o21);
                        o21.g();
                        boolean z14 = p8.f17524R;
                        if (p8.f17516J == i11) {
                            z10 = false;
                        }
                        p8.f17524R = z10 | z14;
                        p8.f17516J = i11;
                    }
                    O0 o22 = r10.f17601k;
                    R0.h(o22);
                    o22.g();
                    p8.f17524R = false;
                    if (cursorQuery.moveToNext()) {
                        j().f17991f.a(C1947m0.m(str), "Got multiple records for app, expected one. appId");
                    }
                    cursorQuery.close();
                    return p8;
                } catch (SQLiteException e10) {
                    e = e10;
                    j().f17991f.c("Error querying app. appId", C1947m0.m(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final C1966q i0(String str) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        C5538m.e(str);
        g();
        m();
        Cursor cursor = null;
        try {
            cursorQuery = p().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    byte[] blob = cursorQuery.getBlob(0);
                    String string = cursorQuery.getString(1);
                    String string2 = cursorQuery.getString(2);
                    if (cursorQuery.moveToNext()) {
                        j().f17991f.a(C1947m0.m(str), "Got multiple records for app config, expected one. appId");
                    }
                    if (blob == null) {
                        cursorQuery.close();
                        return null;
                    }
                    C1966q c1966q = new C1966q(blob, string, string2);
                    cursorQuery.close();
                    return c1966q;
                } catch (SQLiteException e10) {
                    e = e10;
                    j().f17991f.c("Error querying remote config. appId", C1947m0.m(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
        }
        th2 = th3;
        cursor = cursorQuery;
        if (cursor == null) {
            throw th2;
        }
        cursor.close();
        throw th2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:? A[SYNTHETIC] */
    public final l4 j0(String str, String str2) {
        Throwable th2;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        C5538m.e(str);
        C5538m.e(str2);
        g();
        m();
        Cursor cursor = null;
        try {
            cursorQuery = p().query("user_attributes", new String[]{"set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    Object objY = y(cursorQuery, 1);
                    if (objY == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        l4 l4Var = new l4(str3, cursorQuery.getString(2), str4, j10, objY);
                        if (cursorQuery.moveToNext()) {
                            j().f17991f.a(C1947m0.m(str3), "Got multiple records for user property, expected one. appId");
                        }
                        cursorQuery.close();
                        return l4Var;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            } catch (SQLiteException e11) {
                e = e11;
                str3 = str;
                str4 = str2;
            }
            sQLiteException = e;
        } catch (SQLiteException e12) {
            str3 = str;
            str4 = str2;
            sQLiteException = e12;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor != null) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
        j().f17991f.d("Error querying user property. appId", C1947m0.m(str3), this.f18141a.f17603y.g(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final Map<Integer, List<C4624j1>> k0(String str, String str2) {
        m();
        g();
        C5538m.e(str);
        C5538m.e(str2);
        C1093a c1093a = new C1093a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = p().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<C4624j1>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        C4624j1 c4624j1 = (C4624j1) ((C4624j1.a) j4.y(C4624j1.y(), cursorQuery.getBlob(1))).i();
                        int i10 = cursorQuery.getInt(0);
                        List arrayList = (List) c1093a.get(Integer.valueOf(i10));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c1093a.put(Integer.valueOf(i10), arrayList);
                        }
                        arrayList.add(c4624j1);
                    } catch (IOException e10) {
                        j().f17991f.c("Failed to merge filter. appId", C1947m0.m(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1093a;
            } catch (SQLiteException e11) {
                j().f17991f.c("Database error querying filters. appId", C1947m0.m(str), e11);
                Map<Integer, List<C4624j1>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final C2007y1 l0(String str) {
        C5538m.h(str);
        g();
        m();
        return C2007y1.c(100, z("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final Map<Integer, List<C4645m1>> m0(String str, String str2) {
        m();
        g();
        C5538m.e(str);
        C5538m.e(str2);
        C1093a c1093a = new C1093a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = p().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<C4645m1>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        C4645m1 c4645m1 = (C4645m1) ((C4645m1.a) j4.y(C4645m1.w(), cursorQuery.getBlob(1))).i();
                        int i10 = cursorQuery.getInt(0);
                        List arrayList = (List) c1093a.get(Integer.valueOf(i10));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c1093a.put(Integer.valueOf(i10), arrayList);
                        }
                        arrayList.add(c4645m1);
                    } catch (IOException e10) {
                        j().f17991f.c("Failed to merge filter", C1947m0.m(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1093a;
            } catch (SQLiteException e11) {
                j().f17991f.c("Database error querying filters. appId", C1947m0.m(str), e11);
                Map<Integer, List<C4645m1>> map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final C2007y1 n0(String str) {
        Cursor cursorRawQuery;
        C5538m.h(str);
        g();
        m();
        Cursor cursor = null;
        c2007y1C = null;
        c2007y1C = null;
        C2007y1 c2007y1C = null;
        try {
            cursorRawQuery = p().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str});
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        c2007y1C = C2007y1.c(cursorRawQuery.getInt(1), cursorRawQuery.getString(0));
                        cursorRawQuery.close();
                    } else {
                        j().f17987H.b("No data found");
                        cursorRawQuery.close();
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    j().f17991f.a(e, "Error querying database.");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorRawQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return c2007y1C == null ? C2007y1.f18228c : c2007y1C;
    }

    @Override // Re.Y3
    public final boolean o() {
        return false;
    }

    public final void o0(String str, String str2) {
        C5538m.e(str);
        C5538m.e(str2);
        g();
        m();
        try {
            p().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17991f.d("Error deleting user property. appId", C1947m0.m(str), this.f18141a.f17603y.g(str2), e10);
        }
    }

    public final SQLiteDatabase p() {
        g();
        try {
            return this.f18027d.getWritableDatabase();
        } catch (SQLiteException e10) {
            j().f17994j.a(e10, "Error opening database");
            throw e10;
        }
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00c3: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:196), block:B:21:0x00c3 */
    public final h4 p0(String str) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        C5538m.e(str);
        g();
        m();
        R0 r10 = this.f18141a;
        Cursor cursor2 = null;
        if (r10.f17595g.r(null, I.f17319L0)) {
            try {
                if (r10.f17595g.r(null, I.f17325O0)) {
                    List<h4> listA = A(str, U3.a0(B2.GOOGLE_SIGNAL), 1);
                    if (!listA.isEmpty()) {
                        return listA.get(0);
                    }
                } else {
                    try {
                        cursorQuery = p().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "app_id=? AND NOT " + V(), new String[]{str}, null, null, "creation_timestamp ASC", "1");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                cursorQuery.close();
                                return null;
                            }
                            long j10 = cursorQuery.getLong(0);
                            byte[] blob = cursorQuery.getBlob(2);
                            String string = cursorQuery.getString(3);
                            String string2 = cursorQuery.getString(4);
                            int i10 = cursorQuery.getInt(5);
                            int i11 = cursorQuery.getInt(6);
                            cursorQuery.getLong(7);
                            h4 h4VarX = x(str, j10, blob, string, string2, i10, i11, cursorQuery.getLong(8), cursorQuery.getLong(9));
                            cursorQuery.close();
                            return h4VarX;
                        } catch (SQLiteException e10) {
                            e = e10;
                            j().f17991f.c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    } catch (SQLiteException e11) {
                        e = e11;
                        cursorQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final String q() throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseP = p();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e10) {
                    e = e10;
                    j().f17991f.a(e, "Database error getting next bundle app id");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r10 = sQLiteDatabaseP;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    public final boolean q0(String str, String str2) {
        return X("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public final long r(long j10, String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = p().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j10;
                }
                long j11 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j11;
            } catch (SQLiteException e10) {
                j().f17991f.c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th2;
    }

    public final void r0(String str, String str2) {
        C5538m.e(str2);
        g();
        m();
        try {
            p().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17991f.c("Error deleting snapshot. appId", C1947m0.m(str2), e10);
        }
    }

    public final long s(com.google.android.gms.internal.measurement.O1 o10) throws IOException {
        g();
        m();
        C5538m.e(o10.J());
        byte[] bArrJ = o10.j();
        long jQ = h().q(bArrJ);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", o10.J());
        contentValues.put("metadata_fingerprint", Long.valueOf(jQ));
        contentValues.put(TtmlNode.TAG_METADATA, bArrJ);
        try {
            p().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jQ;
        } catch (SQLiteException e10) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17991f.c("Error storing raw event metadata. appId", C1947m0.m(o10.J()), e10);
            throw e10;
        }
    }

    public final List<l4> s0(String str) {
        String str2;
        C5538m.e(str);
        g();
        m();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = p().query("user_attributes", new String[]{"name", TtmlNode.ATTR_TTS_ORIGIN, "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str3 = string2;
                    long j10 = cursorQuery.getLong(2);
                    Object objY = y(cursorQuery, 3);
                    if (objY == null) {
                        j().f17991f.a(C1947m0.m(str), "Read invalid user property value, ignoring it. appId");
                        str2 = str;
                    } else {
                        str2 = str;
                        arrayList.add(new l4(str2, str3, string, j10, objY));
                    }
                    try {
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str = str2;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                }
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                cursorQuery.close();
                throw th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
            str2 = str;
        }
        j().f17991f.c("Error querying user properties. appId", C1947m0.m(str2), e);
        List<l4> list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    public final long t(String str) {
        C5538m.e(str);
        g();
        m();
        try {
            return p().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, this.f18141a.f17595g.m(str, I.f17394q))))});
        } catch (SQLiteException e10) {
            j().f17991f.c("Error deleting over the limit events. appId", C1947m0.m(str), e10);
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:? A[SYNTHETIC] */
    public final void t0(String str) {
        C cG0;
        r0("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = p().query(RadioStation.Relationship.EVENTS, (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (cG0 = g0(RadioStation.Relationship.EVENTS, str, string)) != null) {
                        I("events_snapshot", cG0);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return;
            } catch (SQLiteException e10) {
                j().f17991f.c("Error creating snapshot. appId", C1947m0.m(str), e10);
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
        if (cursorQuery != null) {
            throw th2;
        }
        cursorQuery.close();
        throw th2;
    }

    public final long u(String str, com.google.android.gms.internal.measurement.N1 n10, String str2, Map<String, String> map, B2 b10, Long l10) {
        int iDelete;
        g();
        m();
        C5538m.h(n10);
        C5538m.e(str);
        R0 r10 = this.f18141a;
        if (!r10.f17595g.r(null, I.f17319L0)) {
            return -1L;
        }
        g();
        m();
        boolean zU = U();
        p384se.a aVar = r10.f17572H;
        if (zU) {
            c4 c4Var = this.f17645b;
            long jA = c4Var.f17773j.f18132f.a();
            aVar.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > I.f17318L.a(null).longValue()) {
                c4Var.f17773j.f18132f.b(jElapsedRealtime);
                g();
                m();
                if (U() && (iDelete = p().delete("upload_queue", V(), new String[0])) > 0) {
                    j().f17987H.a(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                S<Boolean> s10 = I.f17325O0;
                C1931j c1931j = r10.f17595g;
                if (c1931j.r(null, s10)) {
                    C5538m.e(str);
                    g();
                    m();
                    try {
                        int iM = c1931j.m(str, I.f17296A);
                        if (iM > 0) {
                            p().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iM)});
                        }
                    } catch (SQLiteException e10) {
                        j().f17991f.c("Error deleting over the limit queued batches. appId", C1947m0.m(str), e10);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        byte[] bArrJ = n10.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrJ);
        contentValues.put("upload_uri", str2);
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        if (size > 0) {
            sb2.append((CharSequence) arrayList.get(0));
            int i10 = 1;
            while (i10 < size) {
                sb2.append((CharSequence) "\r\n");
                Object obj = arrayList.get(i10);
                i10++;
                sb2.append((CharSequence) obj);
            }
        }
        contentValues.put("upload_headers", sb2.toString());
        contentValues.put("upload_type", Integer.valueOf(b10.a()));
        aVar.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l10 != null) {
            contentValues.put("associated_row_id", l10);
        }
        try {
            long jInsert = p().insert("upload_queue", null, contentValues);
            if (jInsert == -1) {
                j().f17991f.a(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            }
            return jInsert;
        } catch (SQLiteException e11) {
            j().f17991f.c("Error storing MeasurementBatch to upload_queue. appId", str, e11);
            return -1L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec A[ADDED_TO_REGION] */
    public final void u0(String str) throws Throwable {
        boolean z10;
        C cG0;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        C cG1 = g0(RadioStation.Relationship.EVENTS, str, "_f");
        C cG2 = g0(RadioStation.Relationship.EVENTS, str, "_v");
        r0(RadioStation.Relationship.EVENTS, str);
        boolean z11 = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = p().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                if (cG1 != null) {
                    I(RadioStation.Relationship.EVENTS, cG1);
                } else if (cG2 != null) {
                    I(RadioStation.Relationship.EVENTS, cG2);
                }
                r0("events_snapshot", str);
                return;
            }
            boolean z12 = false;
            z10 = false;
            do {
                try {
                    String string = cursorQuery.getString(0);
                    if (cursorQuery.getLong(1) >= 1) {
                        if ("_f".equals(string)) {
                            z12 = true;
                        } else if ("_v".equals(string)) {
                            z10 = true;
                        }
                    }
                    if (string != null && (cG0 = g0("events_snapshot", str, string)) != null) {
                        I(RadioStation.Relationship.EVENTS, cG0);
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    z11 = z12;
                    try {
                        j().f17991f.c("Error querying snapshot. appId", C1947m0.m(str), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (!z11 && cG1 != null) {
                            I(RadioStation.Relationship.EVENTS, cG1);
                        } else if (!z10 && cG2 != null) {
                            I(RadioStation.Relationship.EVENTS, cG2);
                        }
                        r0("events_snapshot", str);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z11 && cG1 != null) {
                            I(RadioStation.Relationship.EVENTS, cG1);
                        } else if (!z10 && cG2 != null) {
                            I(RadioStation.Relationship.EVENTS, cG2);
                        }
                        r0("events_snapshot", str);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z11 = z12;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (z11) {
                        if (!z10) {
                            I(RadioStation.Relationship.EVENTS, cG2);
                        }
                    } else if (!z10) {
                        I(RadioStation.Relationship.EVENTS, cG2);
                    }
                    r0("events_snapshot", str);
                    throw th;
                }
            } while (cursorQuery.moveToNext());
            cursorQuery.close();
            if (!z12 && cG1 != null) {
                I(RadioStation.Relationship.EVENTS, cG1);
            } else if (!z10 && cG2 != null) {
                I(RadioStation.Relationship.EVENTS, cG2);
            }
            r0("events_snapshot", str);
        } catch (SQLiteException e11) {
            e = e11;
            z10 = false;
        } catch (Throwable th4) {
            th = th4;
            z10 = false;
        }
    }

    public final C1975s v(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        C5538m.e(str);
        g();
        m();
        String[] strArr = {str};
        C1975s c1975s = new C1975s();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = p();
                Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    j().f17994j.a(C1947m0.m(str), "Not updating daily counts, app is not known. appId");
                    cursorQuery.close();
                    return c1975s;
                }
                if (cursorQuery.getLong(0) == j10) {
                    c1975s.f18095b = cursorQuery.getLong(1);
                    c1975s.f18094a = cursorQuery.getLong(2);
                    c1975s.f18096c = cursorQuery.getLong(3);
                    c1975s.f18097d = cursorQuery.getLong(4);
                    c1975s.f18098e = cursorQuery.getLong(5);
                    c1975s.f18099f = cursorQuery.getLong(6);
                    c1975s.f18100g = cursorQuery.getLong(7);
                }
                if (z10) {
                    c1975s.f18095b += j11;
                }
                if (z11) {
                    c1975s.f18094a += j11;
                }
                if (z12) {
                    c1975s.f18096c += j11;
                }
                if (z13) {
                    c1975s.f18097d += j11;
                }
                if (z14) {
                    c1975s.f18098e += j11;
                }
                if (z15) {
                    c1975s.f18099f += j11;
                }
                if (z16) {
                    c1975s.f18100g += j11;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j10));
                contentValues.put("daily_public_events_count", Long.valueOf(c1975s.f18094a));
                contentValues.put("daily_events_count", Long.valueOf(c1975s.f18095b));
                contentValues.put("daily_conversions_count", Long.valueOf(c1975s.f18096c));
                contentValues.put("daily_error_events_count", Long.valueOf(c1975s.f18097d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(c1975s.f18098e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(c1975s.f18099f));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(c1975s.f18100g));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return c1975s;
            } catch (SQLiteException e10) {
                j().f17991f.c("Error updating daily counts. appId", C1947m0.m(str), e10);
                if (0 != 0) {
                    cursor.close();
                }
                return c1975s;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final void v0() {
        m();
        p().beginTransaction();
    }

    public final C1975s w(long j10, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        return v(j10, str, 1L, false, false, z10, false, z11, z12, z13);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006d A[RETURN] */
    public final boolean w0(String str) {
        R0 r10 = this.f18141a;
        if (r10.f17595g.r(null, I.f17319L0)) {
            if (r10.f17595g.r(null, I.f17325O0)) {
                B2[] b2Arr = {B2.GOOGLE_SIGNAL};
                ArrayList arrayList = new ArrayList(1);
                for (int i10 = 0; i10 <= 0; i10++) {
                    arrayList.add(Integer.valueOf(b2Arr[0].a()));
                }
                if (X(C1480w1.d("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", Z(arrayList), " AND NOT ", V()), new String[]{str}) != 0) {
                    return true;
                }
            } else if (X(A.b.e("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ", V()), new String[]{str}) != 0) {
                return true;
            }
        }
        return false;
    }

    public final h4 x(String str, long j10, byte[] bArr, String str2, String str3, int i10, int i11, long j11, long j12) {
        B2 b10;
        if (TextUtils.isEmpty(str2)) {
            j().f17997y.b("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            com.google.android.gms.internal.measurement.N1.a aVar = (com.google.android.gms.internal.measurement.N1.a) j4.y(com.google.android.gms.internal.measurement.N1.C(), bArr);
            B2[] b2ArrValues = B2.values();
            int length = b2ArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    b10 = B2.UNKNOWN;
                    break;
                }
                b10 = b2ArrValues[i12];
                if (b10.a() == i10) {
                    break;
                }
                i12++;
            }
            if (b10 != B2.GOOGLE_SIGNAL && b10 != B2.GOOGLE_SIGNAL_PENDING && i11 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((com.google.android.gms.internal.measurement.N1) aVar.f53885b).G()).iterator();
                while (it.hasNext()) {
                    com.google.android.gms.internal.measurement.O1.a aVarP = ((com.google.android.gms.internal.measurement.O1) it.next()).p();
                    aVarP.k();
                    com.google.android.gms.internal.measurement.O1.z1((com.google.android.gms.internal.measurement.O1) aVarP.f53885b, i11);
                    arrayList.add((com.google.android.gms.internal.measurement.O1) aVarP.i());
                }
                aVar.k();
                com.google.android.gms.internal.measurement.N1.A((com.google.android.gms.internal.measurement.N1) aVar.f53885b);
                aVar.k();
                com.google.android.gms.internal.measurement.N1.z((com.google.android.gms.internal.measurement.N1) aVar.f53885b, arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        j().f17991f.a(str4, "Invalid upload header: ");
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            com.google.android.gms.internal.measurement.N1 n10 = (com.google.android.gms.internal.measurement.N1) aVar.i();
            h4 h4Var = new h4();
            h4Var.f17858a = j10;
            h4Var.f17859b = n10;
            h4Var.f17860c = str2;
            h4Var.f17861d = map;
            h4Var.f17862e = b10;
            h4Var.f17863f = j11;
            h4Var.f17864g = j12;
            h4Var.f17865h = i11;
            return h4Var;
        } catch (IOException e10) {
            j().f17991f.c("Failed to queued MeasurementBatch from upload_queue. appId", str, e10);
            return null;
        }
    }

    public final void x0() {
        m();
        p().endTransaction();
    }

    public final Object y(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type == 0) {
            j().f17991f.b("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i10));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i10));
        }
        if (type == 3) {
            return cursor.getString(i10);
        }
        if (type == 4) {
            j().f17991f.b("Loaded invalid blob type value, ignoring it");
            return null;
        }
        C1947m0 c1947m0J = j();
        c1947m0J.f17991f.a(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
        return null;
    }

    public final void y0() {
        g();
        m();
        if (U()) {
            c4 c4Var = this.f17645b;
            long jA = c4Var.f17773j.f18131e.a();
            R0 r10 = this.f18141a;
            r10.f17572H.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > I.f17318L.a(null).longValue()) {
                c4Var.f17773j.f18131e.b(jElapsedRealtime);
                g();
                m();
                if (U()) {
                    SQLiteDatabase sQLiteDatabaseP = p();
                    r10.f17572H.getClass();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(I.f17328Q.a(null).longValue())});
                    if (iDelete > 0) {
                        C1947m0 c1947m0J = j();
                        c1947m0J.f17987H.a(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public final String z(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = p().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e10) {
                j().f17991f.c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th2;
    }

    public final void z0() {
        m();
        p().setTransactionSuccessful();
    }
}
