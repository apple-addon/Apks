package p371Re;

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
import com.google.android.gms.internal.measurement.C16995J1;
import com.google.android.gms.internal.measurement.C17009L1;
import com.google.android.gms.internal.measurement.C17023N1;
import com.google.android.gms.internal.measurement.C17030O1;
import com.google.android.gms.internal.measurement.C17064T1;
import com.google.android.gms.internal.measurement.C17074U4;
import com.google.android.gms.internal.measurement.C17182j1;
import com.google.android.gms.internal.measurement.C17203m1;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC16948C3;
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
import ne.C20856m;
import p000A.C0001b;
import p108F.C1199a;
import p118F9.C1364j;
import p195J3.C2505j;
import p196J4.C2802w1;
import se.C23187a;

/* JADX INFO: renamed from: Re.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5326o extends AbstractC5236Y3 {

    /* JADX INFO: renamed from: d */
    public final C5362u f18262d;

    /* JADX INFO: renamed from: e */
    public final C5172L3 f18263e;

    /* JADX INFO: renamed from: f */
    public static final String[] f18254f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g */
    public static final String[] f18255g = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* JADX INFO: renamed from: h */
    public static final String[] f18256h = {TtmlNode.ATTR_TTS_ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: j */
    public static final String[] f18257j = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"};

    /* JADX INFO: renamed from: k */
    public static final String[] f18258k = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: l */
    public static final String[] f18259l = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: x */
    public static final String[] f18260x = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: y */
    public static final String[] f18261y = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: H */
    public static final String[] f18251H = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: L */
    public static final String[] f18252L = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* JADX INFO: renamed from: M */
    public static final String[] f18253M = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    public C5326o(C5259c4 c5259c4) {
        super(c5259c4);
        this.f18263e = new C5172L3(this.f18376a.f17800H);
        this.f18262d = new C5362u(this, this.f18376a.f17811a);
    }

    /* JADX INFO: renamed from: F */
    public static void m7804F(ContentValues contentValues, Object obj) {
        C20856m.m27424e("value");
        C20856m.m27427h(obj);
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

    /* JADX INFO: renamed from: Z */
    public static String m7805Z(ArrayList arrayList) {
        return arrayList.isEmpty() ? "" : C1364j.m2297c(" AND (upload_type IN (", TextUtils.join(", ", arrayList), "))");
    }

    /* JADX INFO: renamed from: A */
    public final List<C5289h4> m7806A(String str, C5216U3 c5216u3, int i10) throws Throwable {
        C5326o c5326o = this;
        Cursor cursor = null;
        if (!c5326o.f18376a.f17823g.m7745r(null, C5153I.f17546O0)) {
            return Collections.EMPTY_LIST;
        }
        C20856m.m27424e(str);
        c5326o.mo7517g();
        c5326o.m7639m();
        try {
            try {
                Cursor cursorQuery = c5326o.m7845p().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "app_id=?" + m7805Z(c5216u3.f17882a) + " AND NOT " + c5326o.m7826V(), new String[]{str}, null, null, "creation_timestamp ASC", i10 > 0 ? String.valueOf(i10) : null);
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
                        C5289h4 c5289h4M7861x = c5326o.m7861x(str, j10, blob, string, string2, i11, i12, cursorQuery.getLong(8), cursorQuery.getLong(9));
                        if (c5289h4M7861x != null) {
                            arrayList.add(c5289h4M7861x);
                        }
                        c5326o = this;
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e10) {
                    e = e10;
                    cursor = cursorQuery;
                    mo7589j().f18224f.m7869c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                    List<C5289h4> list = Collections.EMPTY_LIST;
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

    /* JADX INFO: renamed from: B */
    public final List<C5290i> m7807B(String str, String str2, String str3) {
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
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
        return m7808C(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX INFO: renamed from: C */
    public final List<C5290i> m7808C(String str, String[] strArr) {
        mo7517g();
        m7639m();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m7845p().query("conditional_properties", new String[]{"app_id", TtmlNode.ATTR_TTS_ORIGIN, "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objM7863y = m7863y(cursorQuery, 3);
                    boolean z10 = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j10 = cursorQuery.getLong(6);
                    C5301j4 c5301j4M7604h = m7604h();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<C5143G> creator = C5143G.CREATOR;
                    C5143G c5143g = (C5143G) c5301j4M7604h.m7782v(blob, creator);
                    arrayList.add(new C5290i(string, string2, new C5295i4(cursorQuery.getLong(10), objM7863y, string3, string2), cursorQuery.getLong(8), z10, string4, c5143g, j10, (C5143G) m7604h().m7782v(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (C5143G) m7604h().m7782v(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                mo7589j().f18224f.m7867a(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), "Read more than the max allowed conditional properties, ignoring extra");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7867a(e10, "Error querying conditional user property value");
                List<C5290i> list = Collections.EMPTY_LIST;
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

    /* JADX INFO: renamed from: D */
    public final void m7809D(C5188P c5188p, boolean z10) {
        mo7517g();
        m7639m();
        String strM7556f = c5188p.m7556f();
        C20856m.m27427h(strM7556f);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strM7556f);
        C5259c4 c5259c4 = this.f17874b;
        if (z10) {
            contentValues.put("app_instance_id", (String) null);
        } else if (c5259c4.m7671M(strM7556f).m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", c5188p.m7557g());
        }
        contentValues.put("gmp_app_id", c5188p.m7560j());
        boolean zM8009i = c5259c4.m7671M(strM7556f).m8009i(C5387y1.a.AD_STORAGE);
        C5198R0 c5198r0 = c5188p.f17753a;
        if (zM8009i) {
            C5184O0 c5184o0 = c5198r0.f17829k;
            C5198R0.m7584h(c5184o0);
            c5184o0.mo7517g();
            contentValues.put("resettable_device_id_hash", c5188p.f17757e);
        }
        C5184O0 c5184o1 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o1);
        c5184o1.mo7517g();
        contentValues.put("last_bundle_index", Long.valueOf(c5188p.f17759g));
        C5184O0 c5184o2 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o2);
        c5184o2.mo7517g();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c5188p.f17760h));
        C5184O0 c5184o3 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o3);
        c5184o3.mo7517g();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c5188p.f17761i));
        contentValues.put("app_version", c5188p.m7558h());
        C5184O0 c5184o4 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o4);
        c5184o4.mo7517g();
        contentValues.put("app_store", c5188p.f17764l);
        C5184O0 c5184o5 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o5);
        c5184o5.mo7517g();
        contentValues.put("gmp_version", Long.valueOf(c5188p.f17765m));
        C5184O0 c5184o6 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o6);
        c5184o6.mo7517g();
        contentValues.put("dev_cert_hash", Long.valueOf(c5188p.f17766n));
        C5184O0 c5184o7 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o7);
        c5184o7.mo7517g();
        contentValues.put("measurement_enabled", Boolean.valueOf(c5188p.f17767o));
        C5184O0 c5184o8 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o8);
        c5184o8.mo7517g();
        contentValues.put("day", Long.valueOf(c5188p.f17743K));
        C5184O0 c5184o9 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("daily_public_events_count", Long.valueOf(c5188p.f17744L));
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("daily_events_count", Long.valueOf(c5188p.f17745M));
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("daily_conversions_count", Long.valueOf(c5188p.f17746N));
        C5184O0 c5184o10 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o10);
        c5184o10.mo7517g();
        contentValues.put("config_fetched_time", Long.valueOf(c5188p.f17751S));
        C5184O0 c5184o11 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o11);
        c5184o11.mo7517g();
        contentValues.put("failed_config_fetch_time", Long.valueOf(c5188p.f17752T));
        contentValues.put("app_version_int", Long.valueOf(c5188p.m7575y()));
        contentValues.put("firebase_instance_id", c5188p.m7559i());
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("daily_error_events_count", Long.valueOf(c5188p.f17747O));
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("daily_realtime_events_count", Long.valueOf(c5188p.f17748P));
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("health_monitor_sample", c5188p.f17749Q);
        contentValues.put("android_id", (Long) 0L);
        C5184O0 c5184o12 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o12);
        c5184o12.mo7517g();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c5188p.f17768p));
        contentValues.put("admob_app_id", c5188p.m7554d());
        contentValues.put("dynamite_version", Long.valueOf(c5188p.m7543N()));
        if (c5259c4.m7671M(strM7556f).m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
            C5184O0 c5184o13 = c5198r0.f17829k;
            C5198R0.m7584h(c5184o13);
            c5184o13.mo7517g();
            contentValues.put("session_stitching_token", c5188p.f17773u);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(c5188p.m7564n()));
        C5184O0 c5184o14 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o14);
        c5184o14.mo7517g();
        contentValues.put("target_os_version", Long.valueOf(c5188p.f17775w));
        C5184O0 c5184o15 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o15);
        c5184o15.mo7517g();
        contentValues.put("session_stitching_token_hash", Long.valueOf(c5188p.f17776x));
        C17256t5.m21730a();
        C5198R0 c5198r1 = this.f18376a;
        if (c5198r1.f17823g.m7745r(strM7556f, C5153I.f17558U0)) {
            C5184O0 c5184o16 = c5198r0.f17829k;
            C5198R0.m7584h(c5184o16);
            c5184o16.mo7517g();
            contentValues.put("ad_services_version", Integer.valueOf(c5188p.f17777y));
            C5184O0 c5184o17 = c5198r0.f17829k;
            C5198R0.m7584h(c5184o17);
            c5184o17.mo7517g();
            contentValues.put("attribution_eligibility_status", Long.valueOf(c5188p.f17735C));
        }
        C5184O0 c5184o18 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o18);
        c5184o18.mo7517g();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(c5188p.f17778z));
        contentValues.put("npa_metadata_value", c5188p.m7550U());
        C5184O0 c5184o19 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o19);
        c5184o19.mo7517g();
        contentValues.put("bundle_delivery_index", Long.valueOf(c5188p.f17739G));
        contentValues.put("sgtm_preview_key", c5188p.m7562l());
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("dma_consent_state", Integer.valueOf(c5188p.f17737E));
        C5198R0.m7584h(c5184o9);
        c5184o9.mo7517g();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(c5188p.f17738F));
        contentValues.put("serialized_npa_metadata", c5188p.m7561k());
        if (c5198r1.f17823g.m7745r(strM7556f, C5153I.f17546O0)) {
            contentValues.put("client_upload_eligibility", Integer.valueOf(c5188p.m7565o()));
        }
        C5184O0 c5184o20 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o20);
        c5184o20.mo7517g();
        ArrayList arrayList = c5188p.f17772t;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                mo7589j().f18227j.m7867a(strM7556f, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        C17074U4.f55059b.get();
        if (c5198r1.f17823g.m7745r(null, C5153I.f17534I0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        C5184O0 c5184o21 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o21);
        c5184o21.mo7517g();
        contentValues.put("unmatched_pfo", c5188p.f17733A);
        C5184O0 c5184o22 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o22);
        c5184o22.mo7517g();
        contentValues.put("unmatched_uwa", c5188p.f17734B);
        C5184O0 c5184o23 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o23);
        c5184o23.mo7517g();
        contentValues.put("ad_campaign_info", c5188p.f17741I);
        try {
            SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
            if (sQLiteDatabaseM7845p.update("apps", contentValues, "app_id = ?", new String[]{strM7556f}) == 0 && sQLiteDatabaseM7845p.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                mo7589j().f18224f.m7867a(C5315m0.m7789m(strM7556f), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7869c("Error storing app. appId", C5315m0.m7789m(strM7556f), e10);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m7810E(ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                mo7589j().f18226h.m7867a(C5315m0.m7789m("app_id"), "Value of the primary key is not set.");
            } else if (sQLiteDatabaseM7845p.update("consent_settings", contentValues, "app_id = ?", new String[]{asString}) == 0 && sQLiteDatabaseM7845p.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                mo7589j().f18224f.m7869c("Failed to insert/update table (got -1). key", C5315m0.m7789m("consent_settings"), C5315m0.m7789m("app_id"));
            }
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7870d("Error storing into table. key", C5315m0.m7789m("consent_settings"), C5315m0.m7789m("app_id"), e10);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m7811G(C17030O1 c17030o1, boolean z10) {
        mo7517g();
        m7639m();
        C20856m.m27424e(c17030o1.m21106J());
        if (!c17030o1.m21096C0()) {
            throw new IllegalStateException();
        }
        m7864y0();
        this.f18376a.f17800H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM21133X1 = c17030o1.m21133X1();
        C5202S<Long> c5202s = C5153I.f17549Q;
        if (jM21133X1 < jCurrentTimeMillis - c5202s.m7600a(null).longValue() || c17030o1.m21133X1() > c5202s.m7600a(null).longValue() + jCurrentTimeMillis) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18227j.m7870d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C5315m0.m7789m(c17030o1.m21106J()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(c17030o1.m21133X1()));
        }
        try {
            byte[] bArrM7777T = m7604h().m7777T(c17030o1.m21248j());
            C5315m0 c5315m0Mo7589j2 = mo7589j();
            c5315m0Mo7589j2.f18220H.m7867a(Integer.valueOf(bArrM7777T.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", c17030o1.m21106J());
            contentValues.put("bundle_end_timestamp", Long.valueOf(c17030o1.m21133X1()));
            contentValues.put("data", bArrM7777T);
            contentValues.put("has_realtime", Integer.valueOf(z10 ? 1 : 0));
            if (c17030o1.m21107J0()) {
                contentValues.put("retry_count", Integer.valueOf(c17030o1.m21165s1()));
            }
            try {
                if (m7845p().insert("queue", null, contentValues) == -1) {
                    mo7589j().f18224f.m7867a(C5315m0.m7789m(c17030o1.m21106J()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e10) {
                C5315m0 c5315m0Mo7589j3 = mo7589j();
                c5315m0Mo7589j3.f18224f.m7869c("Error storing bundle. appId", C5315m0.m7789m(c17030o1.m21106J()), e10);
            }
        } catch (IOException e11) {
            C5315m0 c5315m0Mo7589j4 = mo7589j();
            c5315m0Mo7589j4.f18224f.m7869c("Data loss. Failed to serialize bundle. appId", C5315m0.m7789m(c17030o1.m21106J()), e11);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m7812H(Long l) {
        mo7517g();
        m7639m();
        if (this.f18376a.f17823g.m7745r(null, C5153I.f17540L0)) {
            try {
                if (m7845p().delete("upload_queue", "rowid=?", new String[]{String.valueOf(l)}) != 1) {
                    mo7589j().f18227j.m7868b("Deleted fewer rows from upload_queue than expected");
                }
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7867a(e10, "Failed to delete a MeasurementBatch in a upload_queue table");
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m7813I(String str, C5123C c5123c) {
        C20856m.m27427h(c5123c);
        mo7517g();
        m7639m();
        ContentValues contentValues = new ContentValues();
        String str2 = c5123c.f17414a;
        contentValues.put("app_id", str2);
        contentValues.put("name", c5123c.f17415b);
        contentValues.put("lifetime_count", Long.valueOf(c5123c.f17416c));
        contentValues.put("current_bundle_count", Long.valueOf(c5123c.f17417d));
        contentValues.put("last_fire_timestamp", Long.valueOf(c5123c.f17419f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(c5123c.f17420g));
        contentValues.put("last_bundled_day", c5123c.f17421h);
        contentValues.put("last_sampled_complex_event_id", c5123c.f17422i);
        contentValues.put("last_sampling_rate", c5123c.f17423j);
        contentValues.put("current_session_count", Long.valueOf(c5123c.f17418e));
        Boolean bool = c5123c.f17424k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m7845p().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                mo7589j().f18224f.m7867a(C5315m0.m7789m(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7869c("Error storing event aggregates. appId", C5315m0.m7789m(str2), e10);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m7814J(String str, C5387y1 c5387y1) {
        C20856m.m27427h(str);
        mo7517g();
        m7639m();
        m7832c0(str, m7843n0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", c5387y1.m8012l());
        m7810E(contentValues);
    }

    /* JADX INFO: renamed from: K */
    public final void m7815K(String str, C5187O3 c5187o3) {
        mo7517g();
        m7639m();
        C20856m.m27424e(str);
        this.f18376a.f17800H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C5202S<Long> c5202s = C5153I.f17623t0;
        long jLongValue = jCurrentTimeMillis - c5202s.m7600a(null).longValue();
        long j10 = c5187o3.f17731b;
        if (j10 < jLongValue || j10 > c5202s.m7600a(null).longValue() + jCurrentTimeMillis) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18227j.m7870d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", C5315m0.m7789m(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j10));
        }
        mo7589j().f18220H.m7868b("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", c5187o3.f17730a);
        contentValues.put("source", Integer.valueOf(c5187o3.f17732c));
        contentValues.put("timestamp_millis", Long.valueOf(j10));
        try {
            if (m7845p().insert("trigger_uris", null, contentValues) == -1) {
                mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j2 = mo7589j();
            c5315m0Mo7589j2.f18224f.m7869c("Error storing trigger URI. appId", C5315m0.m7789m(str), e10);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m7816L(String str, Long l, long j10, C16995J1 c16995j1) {
        mo7517g();
        m7639m();
        C20856m.m27427h(c16995j1);
        C20856m.m27424e(str);
        byte[] bArrM21248j = c16995j1.m21248j();
        C5315m0 c5315m0Mo7589j = mo7589j();
        c5315m0Mo7589j.f18220H.m7869c("Saving complex main event, appId, data size", this.f18376a.f17832y.m7732c(str), Integer.valueOf(bArrM21248j.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", bArrM21248j);
        try {
            if (m7845p().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j2 = mo7589j();
            c5315m0Mo7589j2.f18224f.m7869c("Error storing complex main event. appId", C5315m0.m7789m(str), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[LOOP:2: B:49:0x0100->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX INFO: renamed from: M */
    public final void m7817M(String str, Long l, String str2, Bundle bundle) throws Throwable {
        long j10;
        String str3;
        ContentValues contentValues;
        Cursor cursorQuery;
        C17030O1 c17030o1;
        Iterator<E> it;
        String str4 = str;
        C20856m.m27427h(bundle);
        mo7517g();
        m7639m();
        Cursor cursor = null;
        C5356t c5356t = (!this.f18376a.f17823g.m7745r(null, C5153I.f17583e1) || l == null) ? new C5356t(this, str4) : new C5356t(this, str4, l.longValue());
        List<C5344r> listM7958a = c5356t.m7958a();
        while (!listM7958a.isEmpty()) {
            for (C5344r c5344r : listM7958a) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            cursorQuery = m7845p().query("raw_events_metadata", new String[]{TtmlNode.TAG_METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(c5344r.f18311b)}, null, null, "rowid", "2");
                            try {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        try {
                                            c17030o1 = (C17030O1) ((C17030O1.a) C5301j4.m7770y(C17030O1.m21079p2(), cursorQuery.getBlob(0))).m21725i();
                                            try {
                                                if (cursorQuery.moveToNext()) {
                                                    mo7589j().f18227j.m7867a(C5315m0.m7789m(str4), "Get multiple raw event metadata records, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                cursorQuery.close();
                                            } catch (SQLiteException e10) {
                                                e = e10;
                                                mo7589j().f18224f.m7869c("Data loss. Error selecting raw event. appId", C5315m0.m7789m(str4), e);
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                            }
                                        } catch (IOException e11) {
                                            mo7589j().f18224f.m7869c("Data loss. Failed to merge raw event metadata. appId", C5315m0.m7789m(str4), e11);
                                            cursorQuery.close();
                                            c17030o1 = null;
                                        }
                                        if (c17030o1 != null) {
                                            it = c17030o1.m21143c0().iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (((C17064T1) it.next()).m21304H().equals(str2)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        mo7589j().f18224f.m7867a(C5315m0.m7789m(str4), "Raw event metadata record is missing. appId");
                                        cursorQuery.close();
                                    }
                                    c17030o1 = null;
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    c17030o1 = null;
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
                            c17030o1 = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        if (c17030o1 != null) {
                            it = c17030o1.m21143c0().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((C17064T1) it.next()).m21304H().equals(str2)) {
                                    }
                                }
                            }
                        }
                    }
                    long jUpdate = m7845p().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j10)});
                    if (jUpdate != 1) {
                        mo7589j().f18224f.m7869c("Failed to update raw event. appId, updatedRows", C5315m0.m7789m(str3), Long.valueOf(jUpdate));
                    }
                } catch (SQLiteException e14) {
                    mo7589j().f18224f.m7869c("Error updating raw event. appId", C5315m0.m7789m(str3), e14);
                }
                C5301j4 c5301j4M7604h = m7604h();
                C16995J1 c16995j1 = c5344r.f18313d;
                Bundle bundle2 = new Bundle();
                for (C17009L1 c17009l1 : c16995j1.m20865J()) {
                    if (c17009l1.m20976M()) {
                        bundle2.putDouble(c17009l1.m20973J(), c17009l1.m20981t());
                    } else if (c17009l1.m20977N()) {
                        bundle2.putFloat(c17009l1.m20973J(), c17009l1.m20970A());
                    } else if (c17009l1.m20978O()) {
                        bundle2.putLong(c17009l1.m20973J(), c17009l1.m20972F());
                    } else if (c17009l1.m20980Q()) {
                        bundle2.putString(c17009l1.m20973J(), c17009l1.m20974K());
                    } else if (c17009l1.m20975L().isEmpty()) {
                        c5301j4M7604h.mo7589j().f18224f.m7867a(c17009l1, "Unexpected parameter type for parameter");
                    } else {
                        bundle2.putParcelableArray(c17009l1.m20973J(), C5301j4.m7764U((InterfaceC16948C3) c17009l1.m20975L()));
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                if (string == null) {
                    string = "";
                }
                m7965e().m7893D(bundle2, bundle);
                C16995J1 c16995j2 = c5344r.f18313d;
                C5128D c5128d = new C5128D(this.f18376a, string, str4, c16995j2.m20864I(), c16995j2.m20863F(), c16995j2.m20862E(), bundle2);
                j10 = c5344r.f18310a;
                mo7517g();
                m7639m();
                str3 = c5128d.f17431a;
                C20856m.m27424e(str3);
                byte[] bArrM21248j = m7604h().m7783w(c5128d).m21248j();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put("name", c5128d.f17432b);
                contentValues.put("timestamp", Long.valueOf(c5128d.f17434d));
                contentValues.put("metadata_fingerprint", Long.valueOf(c5344r.f18311b));
                contentValues.put("data", bArrM21248j);
                contentValues.put("realtime", Integer.valueOf(c5344r.f18312c ? 1 : 0));
                str4 = str;
            }
            listM7958a = c5356t.m7958a();
            str4 = str;
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m7818N(String str, String str2) {
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        mo7517g();
        m7639m();
        try {
            m7845p().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18224f.m7870d("Error deleting conditional property", C5315m0.m7789m(str), this.f18376a.f17832y.m7735g(str2), e10);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m7819O(ArrayList arrayList) {
        mo7517g();
        m7639m();
        C20856m.m27427h(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (m7825U()) {
            String strM2297c = C1364j.m2297c("(", TextUtils.join(",", arrayList), ")");
            if (m7828X("SELECT COUNT(1) FROM queue WHERE rowid IN " + strM2297c + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                mo7589j().f18227j.m7868b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                m7845p().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strM2297c + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7867a(e10, "Error incrementing retry count. error");
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m7820P(C5290i c5290i) {
        mo7517g();
        m7639m();
        String str = c5290i.f18097a;
        C20856m.m27427h(str);
        if (m7839j0(str, c5290i.f18099c.f18122b) == null && m7828X("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, c5290i.f18098b);
        contentValues.put("name", c5290i.f18099c.f18122b);
        Object objM7736a = c5290i.f18099c.m7736a();
        C20856m.m27427h(objM7736a);
        m7804F(contentValues, objM7736a);
        contentValues.put("active", Boolean.valueOf(c5290i.f18101e));
        contentValues.put("trigger_event_name", c5290i.f18102f);
        contentValues.put("trigger_timeout", Long.valueOf(c5290i.f18104h));
        m7965e();
        contentValues.put("timed_out_event", C5331o4.m7878Y(c5290i.f18103g));
        contentValues.put("creation_timestamp", Long.valueOf(c5290i.f18100d));
        m7965e();
        contentValues.put("triggered_event", C5331o4.m7878Y(c5290i.f18105j));
        contentValues.put("triggered_timestamp", Long.valueOf(c5290i.f18099c.f18123c));
        contentValues.put("time_to_live", Long.valueOf(c5290i.f18106k));
        m7965e();
        contentValues.put("expired_event", C5331o4.m7878Y(c5290i.f18107l));
        try {
            if (m7845p().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Error storing conditional user property", C5315m0.m7789m(str), e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m7821Q(C5128D c5128d, long j10, boolean z10) {
        mo7517g();
        m7639m();
        String str = c5128d.f17431a;
        C20856m.m27424e(str);
        byte[] bArrM21248j = m7604h().m7783w(c5128d).m21248j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("name", c5128d.f17432b);
        contentValues.put("timestamp", Long.valueOf(c5128d.f17434d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j10));
        contentValues.put("data", bArrM21248j);
        contentValues.put("realtime", Integer.valueOf(z10 ? 1 : 0));
        try {
            if (m7845p().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert raw event (got -1). appId");
            return false;
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Error storing raw event. appId", C5315m0.m7789m(str), e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: R */
    public final boolean m7822R(C5313l4 c5313l4) {
        mo7517g();
        m7639m();
        String str = c5313l4.f18214a;
        String str2 = c5313l4.f18216c;
        C5313l4 c5313l4M7839j0 = m7839j0(str, str2);
        String str3 = c5313l4.f18215b;
        if (c5313l4M7839j0 == null) {
            if (C5331o4.m7884o0(str2)) {
                if (m7828X("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(this.f18376a.f17823g.m7740m(str, C5153I.f17557U), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str2) && m7828X("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(TtmlNode.ATTR_TTS_ORIGIN, str3);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(c5313l4.f18217d));
        m7804F(contentValues, c5313l4.f18218e);
        try {
            if (m7845p().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7869c("Error storing user property. appId", C5315m0.m7789m(str), e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m7823S(String str, int i10, C17182j1 c17182j1) {
        m7639m();
        mo7517g();
        C20856m.m27424e(str);
        C20856m.m27427h(c17182j1);
        if (c17182j1.m21540B().isEmpty()) {
            mo7589j().f18227j.m7870d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", C5315m0.m7789m(str), Integer.valueOf(i10), String.valueOf(c17182j1.m21546H() ? Integer.valueOf(c17182j1.m21550x()) : null));
            return false;
        }
        byte[] bArrM21248j = c17182j1.m21248j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        contentValues.put("filter_id", c17182j1.m21546H() ? Integer.valueOf(c17182j1.m21550x()) : null);
        contentValues.put("event_name", c17182j1.m21540B());
        contentValues.put("session_scoped", c17182j1.m21547I() ? Boolean.valueOf(c17182j1.m21544F()) : null);
        contentValues.put("data", bArrM21248j);
        try {
            if (m7845p().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert event filter (got -1). appId");
            return true;
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7869c("Error storing event filter. appId", C5315m0.m7789m(str), e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m7824T(String str, int i10, C17203m1 c17203m1) {
        m7639m();
        mo7517g();
        C20856m.m27424e(str);
        C20856m.m27427h(c17203m1);
        if (c17203m1.m21597y().isEmpty()) {
            mo7589j().f18227j.m7870d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", C5315m0.m7789m(str), Integer.valueOf(i10), String.valueOf(c17203m1.m21593C() ? Integer.valueOf(c17203m1.m21595t()) : null));
            return false;
        }
        byte[] bArrM21248j = c17203m1.m21248j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i10));
        contentValues.put("filter_id", c17203m1.m21593C() ? Integer.valueOf(c17203m1.m21595t()) : null);
        contentValues.put("property_name", c17203m1.m21597y());
        contentValues.put("session_scoped", c17203m1.m21594D() ? Boolean.valueOf(c17203m1.m21592B()) : null);
        contentValues.put("data", bArrM21248j);
        try {
            if (m7845p().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to insert property filter (got -1). appId");
            return false;
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7869c("Error storing property filter. appId", C5315m0.m7789m(str), e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: U */
    public final boolean m7825U() {
        return this.f18376a.f17811a.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX INFO: renamed from: V */
    public final String m7826V() {
        this.f18376a.f17800H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        EnumC5121B2 enumC5121B2 = EnumC5121B2.GOOGLE_SIGNAL;
        int iM7417a = enumC5121B2.m7417a();
        Long lM7600a = C5153I.f17551R.m7600a(null);
        lM7600a.getClass();
        return C2505j.m3999e("(", "(upload_type = " + iM7417a + " AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + lM7600a + ")", " OR ", "(upload_type != " + enumC5121B2.m7417a() + " AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + C5153I.f17549Q.m7600a(null).longValue() + ")", ")");
    }

    /* JADX INFO: renamed from: W */
    public final long m7827W(String str) {
        C20856m.m27424e(str);
        C20856m.m27424e("first_open_count");
        mo7517g();
        m7639m();
        SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
        sQLiteDatabaseM7845p.beginTransaction();
        long j10 = 0;
        try {
            try {
                long jM7849r = m7849r(-1L, "select first_open_count from app2 where app_id=?", new String[]{str});
                if (jM7849r == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseM7845p.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        mo7589j().f18224f.m7869c("Failed to insert column (got -1). appId", C5315m0.m7789m(str), "first_open_count");
                        return -1L;
                    }
                    jM7849r = 0;
                    mo7589j().f18224f.m7870d("Error inserting column. appId", C5315m0.m7789m(str), "first_open_count", e);
                    return j10;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jM7849r));
                    if (sQLiteDatabaseM7845p.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        mo7589j().f18224f.m7869c("Failed to update column (got 0). appId", C5315m0.m7789m(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseM7845p.setTransactionSuccessful();
                    return jM7849r;
                } catch (SQLiteException e10) {
                    long j11 = jM7849r;
                    e = e10;
                    j10 = j11;
                }
            } finally {
                sQLiteDatabaseM7845p.endTransaction();
            }
        } catch (SQLiteException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: X */
    public final long m7828X(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = m7845p().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7869c("Database error", str, e10);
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
    /* JADX INFO: renamed from: Y */
    public final String m7829Y(long j10) throws Throwable {
        Cursor cursorRawQuery;
        mo7517g();
        m7639m();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = m7845p().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf((long) j10)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    mo7589j().f18220H.m7868b("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e10) {
                    e = e10;
                    mo7589j().f18224f.m7867a(e, "Error selecting expired configs");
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
    /* JADX INFO: renamed from: a0 */
    public final List<C5313l4> m7830a0(String str, String str2, String str3) {
        C5326o c5326o;
        String string;
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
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
                        c5326o = this;
                        c5326o.mo7589j().f18224f.m7870d("(2)Error querying user properties", C5315m0.m7789m(str), string, e);
                        List<C5313l4> list = Collections.EMPTY_LIST;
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
                cursorQuery = m7845p().query("user_attributes", new String[]{"name", "set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN}, sb2.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string2 = cursorQuery.getString(0);
                    long j10 = cursorQuery.getLong(1);
                    c5326o = this;
                    try {
                        Object objM7863y = c5326o.m7863y(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objM7863y == null) {
                            c5326o.mo7589j().f18224f.m7870d("(2)Read invalid user property value, ignoring it", C5315m0.m7789m(str4), string, str3);
                        } else {
                            arrayList.add(new C5313l4(str4, string, string2, j10, objM7863y));
                        }
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str4 = str;
                    } catch (SQLiteException e11) {
                        e = e11;
                        c5326o.mo7589j().f18224f.m7870d("(2)Error querying user properties", C5315m0.m7789m(str), string, e);
                        List<C5313l4> list2 = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list2;
                    }
                }
                mo7589j().f18224f.m7867a(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), "Read more than the max allowed user properties, ignoring excess");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e12) {
                e = e12;
                c5326o = this;
                string = str2;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m7831b0(Long l) {
        String str;
        mo7517g();
        m7639m();
        C5198R0 c5198r0 = this.f18376a;
        if (c5198r0.f17823g.m7745r(null, C5153I.f17540L0) && m7825U()) {
            if (m7828X("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                mo7589j().f18227j.m7868b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
                if (c5198r0.f17823g.m7745r(null, C5153I.f17546O0)) {
                    c5198r0.f17800H.getClass();
                    str = " SET retry_count = retry_count + 1, last_upload_timestamp = " + System.currentTimeMillis();
                } else {
                    str = " SET retry_count = retry_count + 1 ";
                }
                sQLiteDatabaseM7845p.execSQL("UPDATE upload_queue" + str + " WHERE rowid = " + l + " AND retry_count < 2147483647");
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7867a(e10, "Error incrementing retry count. error");
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m7832c0(String str, C5387y1 c5387y1) {
        C20856m.m27427h(str);
        C20856m.m27427h(c5387y1);
        mo7517g();
        m7639m();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c5387y1.m8012l());
        contentValues.put("consent_source", Integer.valueOf(c5387y1.f18466b));
        m7810E(contentValues);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m7833d0(String str, ArrayList arrayList) {
        C20856m.m27424e(str);
        m7639m();
        mo7517g();
        SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
        try {
            long jM7828X = m7828X("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, this.f18376a.f17823g.m7740m(str, C5153I.f17555T)));
            if (jM7828X <= iMax) {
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
            sQLiteDatabaseM7845p.delete("audience_filter_values", C1364j.m2297c("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", C1364j.m2297c("(", TextUtils.join(",", arrayList2), ")"), " order by rowid desc limit -1 offset ?)"), new String[]{str, Integer.toString(iMax)});
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7869c("Database error querying filters. appId", C5315m0.m7789m(str), e10);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final long m7834e0(String str) {
        C20856m.m27424e(str);
        return m7849r(0L, "select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str});
    }

    /* JADX INFO: renamed from: f0 */
    public final C5290i m7835f0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        C5198R0 c5198r0 = this.f18376a;
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        mo7517g();
        m7639m();
        Cursor cursor = null;
        try {
            cursorQuery = m7845p().query("conditional_properties", new String[]{TtmlNode.ATTR_TTS_ORIGIN, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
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
                    Object objM7863y = m7863y(cursorQuery, 1);
                    boolean z10 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j10 = cursorQuery.getLong(4);
                    C5301j4 c5301j4M7604h = m7604h();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<C5143G> creator = C5143G.CREATOR;
                    str3 = str2;
                    try {
                        C5290i c5290i = new C5290i(str, str4, new C5295i4(cursorQuery.getLong(8), objM7863y, str3, str4), cursorQuery.getLong(6), z10, string2, (C5143G) c5301j4M7604h.m7782v(blob, creator), j10, (C5143G) m7604h().m7782v(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (C5143G) m7604h().m7782v(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            mo7589j().f18224f.m7869c("Got multiple records for conditional property, expected one", C5315m0.m7789m(str), c5198r0.f17832y.m7735g(str3));
                        }
                        cursorQuery.close();
                        return c5290i;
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
        mo7589j().f18224f.m7870d("Error querying conditional property", C5315m0.m7789m(str), c5198r0.f17832y.m7735g(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0128  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g0 */
    public final C5123C m7836g0(String str, String str2, String str3) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        C20856m.m27424e(str2);
        C20856m.m27424e(str3);
        mo7517g();
        m7639m();
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                cursorQuery = m7845p().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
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
                    C5123C c5123c = new C5123C(str2, str3, j10, j11, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j12, j13, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        mo7589j().f18224f.m7867a(C5315m0.m7789m(str2), "Got multiple records for event aggregates, expected one. appId");
                    }
                    cursorQuery.close();
                    return c5123c;
                } catch (SQLiteException e10) {
                    e = e10;
                    mo7589j().f18224f.m7870d("Error querying events. appId", C5315m0.m7789m(str2), this.f18376a.f17832y.m7732c(str3), e);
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
    /* JADX INFO: renamed from: h0 */
    public final C5188P m7837h0(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        Boolean boolValueOf;
        String string;
        C5259c4 c5259c4 = this.f17874b;
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = m7845p().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    C5188P c5188p = new C5188P(c5259c4.f18009x, str);
                    C5198R0 c5198r0 = c5188p.f17753a;
                    C5387y1 c5387y1M7671M = c5259c4.m7671M(str);
                    C5387y1.a aVar = C5387y1.a.ANALYTICS_STORAGE;
                    if (c5387y1M7671M.m8009i(aVar)) {
                        c5188p.m7567q(cursorQuery.getString(0));
                    }
                    boolean z10 = true;
                    c5188p.m7532C(cursorQuery.getString(1));
                    if (c5259c4.m7671M(str).m8009i(C5387y1.a.AD_STORAGE)) {
                        c5188p.m7536G(cursorQuery.getString(2));
                    }
                    c5188p.m7546Q(cursorQuery.getLong(3));
                    c5188p.m7547R(cursorQuery.getLong(4));
                    c5188p.m7545P(cursorQuery.getLong(5));
                    c5188p.m7574x(cursorQuery.getString(6));
                    c5188p.m7571u(cursorQuery.getString(7));
                    c5188p.m7542M(cursorQuery.getLong(8));
                    c5188p.m7539J(cursorQuery.getLong(9));
                    c5188p.m7568r(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    c5188p.m7538I(cursorQuery.getLong(11));
                    c5188p.m7535F(cursorQuery.getLong(12));
                    c5188p.m7533D(cursorQuery.getLong(13));
                    c5188p.m7576z(cursorQuery.getLong(14));
                    c5188p.m7573w(cursorQuery.getLong(15));
                    c5188p.m7541L(cursorQuery.getLong(16));
                    c5188p.m7566p(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    c5188p.m7530A(cursorQuery.getString(18));
                    c5188p.m7531B(cursorQuery.getLong(19));
                    c5188p.m7537H(cursorQuery.getLong(20));
                    c5188p.m7534E(cursorQuery.getString(21));
                    boolean z11 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    C5184O0 c5184o0 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o0);
                    c5184o0.mo7517g();
                    c5188p.f17750R |= c5188p.f17768p != z11;
                    c5188p.f17768p = z11;
                    c5188p.m7552b(cursorQuery.getString(24));
                    c5188p.m7540K(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        c5188p.m7553c(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    if (c5259c4.m7671M(str).m8009i(aVar)) {
                        String string2 = cursorQuery.getString(28);
                        C5184O0 c5184o1 = c5198r0.f17829k;
                        C5198R0.m7584h(c5184o1);
                        c5184o1.mo7517g();
                        c5188p.f17750R |= !Objects.equals(c5188p.f17773u, string2);
                        c5188p.f17773u = string2;
                    }
                    boolean z12 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                    C5184O0 c5184o2 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o2);
                    c5184o2.mo7517g();
                    c5188p.f17750R |= c5188p.f17774v != z12;
                    c5188p.f17774v = z12;
                    c5188p.m7544O(cursorQuery.getLong(39));
                    String string3 = cursorQuery.getString(36);
                    C5184O0 c5184o3 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o3);
                    c5184o3.mo7517g();
                    c5188p.f17750R |= c5188p.f17736D != string3;
                    c5188p.f17736D = string3;
                    c5188p.m7549T(cursorQuery.getLong(30));
                    c5188p.m7548S(cursorQuery.getLong(31));
                    C17256t5.m21730a();
                    C5198R0 c5198r1 = this.f18376a;
                    if (c5198r1.f17823g.m7745r(str, C5153I.f17558U0)) {
                        int i10 = cursorQuery.getInt(32);
                        C5184O0 c5184o4 = c5198r0.f17829k;
                        C5198R0.m7584h(c5184o4);
                        c5184o4.mo7517g();
                        c5188p.f17750R |= c5188p.f17777y != i10;
                        c5188p.f17777y = i10;
                        c5188p.m7570t(cursorQuery.getLong(35));
                    }
                    boolean z13 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                    C5184O0 c5184o5 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o5);
                    c5184o5.mo7517g();
                    c5188p.f17750R |= c5188p.f17778z != z13;
                    c5188p.f17778z = z13;
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    C5184O0 c5184o6 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o6);
                    c5184o6.mo7517g();
                    c5188p.f17750R |= !Objects.equals(c5188p.f17770r, boolValueOf);
                    c5188p.f17770r = boolValueOf;
                    c5188p.m7572v(cursorQuery.getInt(37));
                    c5188p.m7569s(cursorQuery.getInt(38));
                    if (cursorQuery.isNull(40)) {
                        string = "";
                    } else {
                        string = cursorQuery.getString(40);
                        C20856m.m27427h(string);
                    }
                    C5184O0 c5184o7 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o7);
                    c5184o7.mo7517g();
                    c5188p.f17750R |= c5188p.f17740H != string;
                    c5188p.f17740H = string;
                    if (!cursorQuery.isNull(41)) {
                        Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                        C5184O0 c5184o8 = c5198r0.f17829k;
                        C5198R0.m7584h(c5184o8);
                        c5184o8.mo7517g();
                        c5188p.f17750R |= !Objects.equals(c5188p.f17733A, lValueOf);
                        c5188p.f17733A = lValueOf;
                    }
                    if (!cursorQuery.isNull(42)) {
                        Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                        C5184O0 c5184o9 = c5198r0.f17829k;
                        C5198R0.m7584h(c5184o9);
                        c5184o9.mo7517g();
                        c5188p.f17750R |= !Objects.equals(c5188p.f17734B, lValueOf2);
                        c5188p.f17734B = lValueOf2;
                    }
                    byte[] blob = cursorQuery.getBlob(43);
                    C5184O0 c5184o10 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o10);
                    c5184o10.mo7517g();
                    c5188p.f17750R |= c5188p.f17741I != blob;
                    c5188p.f17741I = blob;
                    if (c5198r1.f17823g.m7745r(str, C5153I.f17546O0) && !cursorQuery.isNull(44)) {
                        int i11 = cursorQuery.getInt(44);
                        C5184O0 c5184o11 = c5198r0.f17829k;
                        C5198R0.m7584h(c5184o11);
                        c5184o11.mo7517g();
                        boolean z14 = c5188p.f17750R;
                        if (c5188p.f17742J == i11) {
                            z10 = false;
                        }
                        c5188p.f17750R = z10 | z14;
                        c5188p.f17742J = i11;
                    }
                    C5184O0 c5184o12 = c5198r0.f17829k;
                    C5198R0.m7584h(c5184o12);
                    c5184o12.mo7517g();
                    c5188p.f17750R = false;
                    if (cursorQuery.moveToNext()) {
                        mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Got multiple records for app, expected one. appId");
                    }
                    cursorQuery.close();
                    return c5188p;
                } catch (SQLiteException e10) {
                    e = e10;
                    mo7589j().f18224f.m7869c("Error querying app. appId", C5315m0.m7789m(str), e);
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

    /* JADX INFO: renamed from: i0 */
    public final C5338q m7838i0(String str) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
        Cursor cursor = null;
        try {
            cursorQuery = m7845p().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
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
                        mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Got multiple records for app config, expected one. appId");
                    }
                    if (blob == null) {
                        cursorQuery.close();
                        return null;
                    }
                    C5338q c5338q = new C5338q(blob, string, string2);
                    cursorQuery.close();
                    return c5338q;
                } catch (SQLiteException e10) {
                    e = e10;
                    mo7589j().f18224f.m7869c("Error querying remote config. appId", C5315m0.m7789m(str), e);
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
    /* JADX INFO: renamed from: j0 */
    public final C5313l4 m7839j0(String str, String str2) {
        Throwable th2;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        mo7517g();
        m7639m();
        Cursor cursor = null;
        try {
            cursorQuery = m7845p().query("user_attributes", new String[]{"set_timestamp", "value", TtmlNode.ATTR_TTS_ORIGIN}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    Object objM7863y = m7863y(cursorQuery, 1);
                    if (objM7863y == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        C5313l4 c5313l4 = new C5313l4(str3, cursorQuery.getString(2), str4, j10, objM7863y);
                        if (cursorQuery.moveToNext()) {
                            mo7589j().f18224f.m7867a(C5315m0.m7789m(str3), "Got multiple records for user property, expected one. appId");
                        }
                        cursorQuery.close();
                        return c5313l4;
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
        mo7589j().f18224f.m7870d("Error querying user property. appId", C5315m0.m7789m(str3), this.f18376a.f17832y.m7735g(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final Map<Integer, List<C17182j1>> m7840k0(String str, String str2) {
        m7639m();
        mo7517g();
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        C1199a c1199a = new C1199a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = m7845p().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<C17182j1>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        C17182j1 c17182j1 = (C17182j1) ((C17182j1.a) C5301j4.m7770y(C17182j1.m21537y(), cursorQuery.getBlob(1))).m21725i();
                        int i10 = cursorQuery.getInt(0);
                        List arrayList = (List) c1199a.get(Integer.valueOf(i10));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c1199a.put(Integer.valueOf(i10), arrayList);
                        }
                        arrayList.add(c17182j1);
                    } catch (IOException e10) {
                        mo7589j().f18224f.m7869c("Failed to merge filter. appId", C5315m0.m7789m(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1199a;
            } catch (SQLiteException e11) {
                mo7589j().f18224f.m7869c("Database error querying filters. appId", C5315m0.m7789m(str), e11);
                Map<Integer, List<C17182j1>> map2 = Collections.EMPTY_MAP;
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

    /* JADX INFO: renamed from: l0 */
    public final C5387y1 m7841l0(String str) {
        C20856m.m27427h(str);
        mo7517g();
        m7639m();
        return C5387y1.m8003c(100, m7865z("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    /* JADX INFO: renamed from: m0 */
    public final Map<Integer, List<C17203m1>> m7842m0(String str, String str2) {
        m7639m();
        mo7517g();
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        C1199a c1199a = new C1199a();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = m7845p().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<C17203m1>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        C17203m1 c17203m1 = (C17203m1) ((C17203m1.a) C5301j4.m7770y(C17203m1.m21589w(), cursorQuery.getBlob(1))).m21725i();
                        int i10 = cursorQuery.getInt(0);
                        List arrayList = (List) c1199a.get(Integer.valueOf(i10));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c1199a.put(Integer.valueOf(i10), arrayList);
                        }
                        arrayList.add(c17203m1);
                    } catch (IOException e10) {
                        mo7589j().f18224f.m7869c("Failed to merge filter", C5315m0.m7789m(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return c1199a;
            } catch (SQLiteException e11) {
                mo7589j().f18224f.m7869c("Database error querying filters. appId", C5315m0.m7789m(str), e11);
                Map<Integer, List<C17203m1>> map2 = Collections.EMPTY_MAP;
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
    /* JADX INFO: renamed from: n0 */
    public final C5387y1 m7843n0(String str) {
        Cursor cursorRawQuery;
        C20856m.m27427h(str);
        mo7517g();
        m7639m();
        Cursor cursor = null;
        c5387y1M8003c = null;
        c5387y1M8003c = null;
        C5387y1 c5387y1M8003c = null;
        try {
            cursorRawQuery = m7845p().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str});
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        c5387y1M8003c = C5387y1.m8003c(cursorRawQuery.getInt(1), cursorRawQuery.getString(0));
                        cursorRawQuery.close();
                    } else {
                        mo7589j().f18220H.m7868b("No data found");
                        cursorRawQuery.close();
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    mo7589j().f18224f.m7867a(e, "Error querying database.");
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
        return c5387y1M8003c == null ? C5387y1.f18464c : c5387y1M8003c;
    }

    @Override // p371Re.AbstractC5236Y3
    /* JADX INFO: renamed from: o */
    public final boolean mo7415o() {
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m7844o0(String str, String str2) {
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        mo7517g();
        m7639m();
        try {
            m7845p().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18224f.m7870d("Error deleting user property. appId", C5315m0.m7789m(str), this.f18376a.f17832y.m7735g(str2), e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public final SQLiteDatabase m7845p() {
        mo7517g();
        try {
            return this.f18262d.getWritableDatabase();
        } catch (SQLiteException e10) {
            mo7589j().f18227j.m7867a(e10, "Error opening database");
            throw e10;
        }
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00c3: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:196), block:B:21:0x00c3 */
    /* JADX INFO: renamed from: p0 */
    public final C5289h4 m7846p0(String str) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
        C5198R0 c5198r0 = this.f18376a;
        Cursor cursor2 = null;
        if (c5198r0.f17823g.m7745r(null, C5153I.f17540L0)) {
            try {
                if (c5198r0.f17823g.m7745r(null, C5153I.f17546O0)) {
                    List<C5289h4> listM7806A = m7806A(str, C5216U3.m7630a0(EnumC5121B2.GOOGLE_SIGNAL), 1);
                    if (!listM7806A.isEmpty()) {
                        return listM7806A.get(0);
                    }
                } else {
                    try {
                        cursorQuery = m7845p().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "app_id=? AND NOT " + m7826V(), new String[]{str}, null, null, "creation_timestamp ASC", "1");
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
                            C5289h4 c5289h4M7861x = m7861x(str, j10, blob, string, string2, i10, i11, cursorQuery.getLong(8), cursorQuery.getLong(9));
                            cursorQuery.close();
                            return c5289h4M7861x;
                        } catch (SQLiteException e10) {
                            e = e10;
                            mo7589j().f18224f.m7869c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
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
    /* JADX INFO: renamed from: q */
    public final String m7847q() throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseM7845p.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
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
                    mo7589j().f18224f.m7867a(e, "Database error getting next bundle app id");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r10 = sQLiteDatabaseM7845p;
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

    /* JADX INFO: renamed from: q0 */
    public final boolean m7848q0(String str, String str2) {
        return m7828X("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    /* JADX INFO: renamed from: r */
    public final long m7849r(long j10, String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m7845p().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j10;
                }
                long j11 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j11;
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7869c("Database error", str, e10);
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

    /* JADX INFO: renamed from: r0 */
    public final void m7850r0(String str, String str2) {
        C20856m.m27424e(str2);
        mo7517g();
        m7639m();
        try {
            m7845p().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Error deleting snapshot. appId", C5315m0.m7789m(str2), e10);
        }
    }

    /* JADX INFO: renamed from: s */
    public final long m7851s(C17030O1 c17030o1) throws IOException {
        mo7517g();
        m7639m();
        C20856m.m27424e(c17030o1.m21106J());
        byte[] bArrM21248j = c17030o1.m21248j();
        long jM7780q = m7604h().m7780q(bArrM21248j);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", c17030o1.m21106J());
        contentValues.put("metadata_fingerprint", Long.valueOf(jM7780q));
        contentValues.put(TtmlNode.TAG_METADATA, bArrM21248j);
        try {
            m7845p().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jM7780q;
        } catch (SQLiteException e10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Error storing raw event metadata. appId", C5315m0.m7789m(c17030o1.m21106J()), e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final List<C5313l4> m7852s0(String str) {
        String str2;
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m7845p().query("user_attributes", new String[]{"name", TtmlNode.ATTR_TTS_ORIGIN, "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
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
                    Object objM7863y = m7863y(cursorQuery, 3);
                    if (objM7863y == null) {
                        mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Read invalid user property value, ignoring it. appId");
                        str2 = str;
                    } else {
                        str2 = str;
                        arrayList.add(new C5313l4(str2, str3, string, j10, objM7863y));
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
        mo7589j().f18224f.m7869c("Error querying user properties. appId", C5315m0.m7789m(str2), e);
        List<C5313l4> list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    /* JADX INFO: renamed from: t */
    public final long m7853t(String str) {
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
        try {
            return m7845p().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, this.f18376a.f17823g.m7740m(str, C5153I.f17616q))))});
        } catch (SQLiteException e10) {
            mo7589j().f18224f.m7869c("Error deleting over the limit events. appId", C5315m0.m7789m(str), e10);
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: t0 */
    public final void m7854t0(String str) {
        C5123C c5123cM7836g0;
        m7850r0("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m7845p().query(RadioStation.Relationship.EVENTS, (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (c5123cM7836g0 = m7836g0(RadioStation.Relationship.EVENTS, str, string)) != null) {
                        m7813I("events_snapshot", c5123cM7836g0);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return;
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7869c("Error creating snapshot. appId", C5315m0.m7789m(str), e10);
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

    /* JADX INFO: renamed from: u */
    public final long m7855u(String str, C17023N1 c17023n1, String str2, Map<String, String> map, EnumC5121B2 enumC5121B2, Long l) {
        int iDelete;
        mo7517g();
        m7639m();
        C20856m.m27427h(c17023n1);
        C20856m.m27424e(str);
        C5198R0 c5198r0 = this.f18376a;
        if (!c5198r0.f17823g.m7745r(null, C5153I.f17540L0)) {
            return -1L;
        }
        mo7517g();
        m7639m();
        boolean zM7825U = m7825U();
        C23187a c23187a = c5198r0.f17800H;
        if (zM7825U) {
            C5259c4 c5259c4 = this.f17874b;
            long jM7999a = c5259c4.f18003j.f18367f.m7999a();
            c23187a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jM7999a) > C5153I.f17539L.m7600a(null).longValue()) {
                c5259c4.f18003j.f18367f.m8000b(jElapsedRealtime);
                mo7517g();
                m7639m();
                if (m7825U() && (iDelete = m7845p().delete("upload_queue", m7826V(), new String[0])) > 0) {
                    mo7589j().f18220H.m7867a(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                C5202S<Boolean> c5202s = C5153I.f17546O0;
                C5296j c5296j = c5198r0.f17823g;
                if (c5296j.m7745r(null, c5202s)) {
                    C20856m.m27424e(str);
                    mo7517g();
                    m7639m();
                    try {
                        int iM7740m = c5296j.m7740m(str, C5153I.f17517A);
                        if (iM7740m > 0) {
                            m7845p().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iM7740m)});
                        }
                    } catch (SQLiteException e10) {
                        mo7589j().f18224f.m7869c("Error deleting over the limit queued batches. appId", C5315m0.m7789m(str), e10);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        byte[] bArrM21248j = c17023n1.m21248j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrM21248j);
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
        contentValues.put("upload_type", Integer.valueOf(enumC5121B2.m7417a()));
        c23187a.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l != null) {
            contentValues.put("associated_row_id", l);
        }
        try {
            long jInsert = m7845p().insert("upload_queue", null, contentValues);
            if (jInsert == -1) {
                mo7589j().f18224f.m7867a(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            }
            return jInsert;
        } catch (SQLiteException e11) {
            mo7589j().f18224f.m7869c("Error storing MeasurementBatch to upload_queue. appId", str, e11);
            return -1L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: u0 */
    public final void m7856u0(String str) throws Throwable {
        boolean z10;
        C5123C c5123cM7836g0;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        C5123C c5123cM7836g1 = m7836g0(RadioStation.Relationship.EVENTS, str, "_f");
        C5123C c5123cM7836g2 = m7836g0(RadioStation.Relationship.EVENTS, str, "_v");
        m7850r0(RadioStation.Relationship.EVENTS, str);
        boolean z11 = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = m7845p().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                if (c5123cM7836g1 != null) {
                    m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g1);
                } else if (c5123cM7836g2 != null) {
                    m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g2);
                }
                m7850r0("events_snapshot", str);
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
                    if (string != null && (c5123cM7836g0 = m7836g0("events_snapshot", str, string)) != null) {
                        m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g0);
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    z11 = z12;
                    try {
                        mo7589j().f18224f.m7869c("Error querying snapshot. appId", C5315m0.m7789m(str), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (!z11 && c5123cM7836g1 != null) {
                            m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g1);
                        } else if (!z10 && c5123cM7836g2 != null) {
                            m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g2);
                        }
                        m7850r0("events_snapshot", str);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z11 && c5123cM7836g1 != null) {
                            m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g1);
                        } else if (!z10 && c5123cM7836g2 != null) {
                            m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g2);
                        }
                        m7850r0("events_snapshot", str);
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
                            m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g2);
                        }
                    } else if (!z10) {
                        m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g2);
                    }
                    m7850r0("events_snapshot", str);
                    throw th;
                }
            } while (cursorQuery.moveToNext());
            cursorQuery.close();
            if (!z12 && c5123cM7836g1 != null) {
                m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g1);
            } else if (!z10 && c5123cM7836g2 != null) {
                m7813I(RadioStation.Relationship.EVENTS, c5123cM7836g2);
            }
            m7850r0("events_snapshot", str);
        } catch (SQLiteException e11) {
            e = e11;
            z10 = false;
        } catch (Throwable th4) {
            th = th4;
            z10 = false;
        }
    }

    /* JADX INFO: renamed from: v */
    public final C5350s m7857v(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        C20856m.m27424e(str);
        mo7517g();
        m7639m();
        String[] strArr = {str};
        C5350s c5350s = new C5350s();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
                Cursor cursorQuery = sQLiteDatabaseM7845p.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    mo7589j().f18227j.m7867a(C5315m0.m7789m(str), "Not updating daily counts, app is not known. appId");
                    cursorQuery.close();
                    return c5350s;
                }
                if (cursorQuery.getLong(0) == j10) {
                    c5350s.f18330b = cursorQuery.getLong(1);
                    c5350s.f18329a = cursorQuery.getLong(2);
                    c5350s.f18331c = cursorQuery.getLong(3);
                    c5350s.f18332d = cursorQuery.getLong(4);
                    c5350s.f18333e = cursorQuery.getLong(5);
                    c5350s.f18334f = cursorQuery.getLong(6);
                    c5350s.f18335g = cursorQuery.getLong(7);
                }
                if (z10) {
                    c5350s.f18330b += j11;
                }
                if (z11) {
                    c5350s.f18329a += j11;
                }
                if (z12) {
                    c5350s.f18331c += j11;
                }
                if (z13) {
                    c5350s.f18332d += j11;
                }
                if (z14) {
                    c5350s.f18333e += j11;
                }
                if (z15) {
                    c5350s.f18334f += j11;
                }
                if (z16) {
                    c5350s.f18335g += j11;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j10));
                contentValues.put("daily_public_events_count", Long.valueOf(c5350s.f18329a));
                contentValues.put("daily_events_count", Long.valueOf(c5350s.f18330b));
                contentValues.put("daily_conversions_count", Long.valueOf(c5350s.f18331c));
                contentValues.put("daily_error_events_count", Long.valueOf(c5350s.f18332d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(c5350s.f18333e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(c5350s.f18334f));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(c5350s.f18335g));
                sQLiteDatabaseM7845p.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return c5350s;
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7869c("Error updating daily counts. appId", C5315m0.m7789m(str), e10);
                if (0 != 0) {
                    cursor.close();
                }
                return c5350s;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m7858v0() {
        m7639m();
        m7845p().beginTransaction();
    }

    /* JADX INFO: renamed from: w */
    public final C5350s m7859w(long j10, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        return m7857v(j10, str, 1L, false, false, z10, false, z11, z12, z13);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006d A[RETURN] */
    /* JADX INFO: renamed from: w0 */
    public final boolean m7860w0(String str) {
        C5198R0 c5198r0 = this.f18376a;
        if (c5198r0.f17823g.m7745r(null, C5153I.f17540L0)) {
            if (c5198r0.f17823g.m7745r(null, C5153I.f17546O0)) {
                EnumC5121B2[] enumC5121B2Arr = {EnumC5121B2.GOOGLE_SIGNAL};
                ArrayList arrayList = new ArrayList(1);
                for (int i10 = 0; i10 <= 0; i10++) {
                    arrayList.add(Integer.valueOf(enumC5121B2Arr[0].m7417a()));
                }
                if (m7828X(C2802w1.m4655d("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", m7805Z(arrayList), " AND NOT ", m7826V()), new String[]{str}) != 0) {
                    return true;
                }
            } else if (m7828X(C0001b.m5e("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ", m7826V()), new String[]{str}) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final C5289h4 m7861x(String str, long j10, byte[] bArr, String str2, String str3, int i10, int i11, long j11, long j12) {
        EnumC5121B2 enumC5121B2;
        if (TextUtils.isEmpty(str2)) {
            mo7589j().f18231y.m7868b("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            C17023N1.a aVar = (C17023N1.a) C5301j4.m7770y(C17023N1.m20995C(), bArr);
            EnumC5121B2[] enumC5121B2ArrValues = EnumC5121B2.values();
            int length = enumC5121B2ArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    enumC5121B2 = EnumC5121B2.UNKNOWN;
                    break;
                }
                enumC5121B2 = enumC5121B2ArrValues[i12];
                if (enumC5121B2.m7417a() == i10) {
                    break;
                }
                i12++;
            }
            if (enumC5121B2 != EnumC5121B2.GOOGLE_SIGNAL && enumC5121B2 != EnumC5121B2.GOOGLE_SIGNAL_PENDING && i11 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((C17023N1) aVar.f55330b).m21004G()).iterator();
                while (it.hasNext()) {
                    C17030O1.a aVarM21720p = ((C17030O1) it.next()).m21720p();
                    aVarM21720p.m21727k();
                    C17030O1.m21093z1((C17030O1) aVarM21720p.f55330b, i11);
                    arrayList.add((C17030O1) aVarM21720p.m21725i());
                }
                aVar.m21727k();
                C17023N1.m20993A((C17023N1) aVar.f55330b);
                aVar.m21727k();
                C17023N1.m21001z((C17023N1) aVar.f55330b, arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        mo7589j().f18224f.m7867a(str4, "Invalid upload header: ");
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            C17023N1 c17023n1 = (C17023N1) aVar.m21725i();
            C5289h4 c5289h4 = new C5289h4();
            c5289h4.f18089a = j10;
            c5289h4.f18090b = c17023n1;
            c5289h4.f18091c = str2;
            c5289h4.f18092d = map;
            c5289h4.f18093e = enumC5121B2;
            c5289h4.f18094f = j11;
            c5289h4.f18095g = j12;
            c5289h4.f18096h = i11;
            return c5289h4;
        } catch (IOException e10) {
            mo7589j().f18224f.m7869c("Failed to queued MeasurementBatch from upload_queue. appId", str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m7862x0() {
        m7639m();
        m7845p().endTransaction();
    }

    /* JADX INFO: renamed from: y */
    public final Object m7863y(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type == 0) {
            mo7589j().f18224f.m7868b("Loaded invalid null value from database");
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
            mo7589j().f18224f.m7868b("Loaded invalid blob type value, ignoring it");
            return null;
        }
        C5315m0 c5315m0Mo7589j = mo7589j();
        c5315m0Mo7589j.f18224f.m7867a(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m7864y0() {
        mo7517g();
        m7639m();
        if (m7825U()) {
            C5259c4 c5259c4 = this.f17874b;
            long jM7999a = c5259c4.f18003j.f18366e.m7999a();
            C5198R0 c5198r0 = this.f18376a;
            c5198r0.f17800H.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jM7999a) > C5153I.f17539L.m7600a(null).longValue()) {
                c5259c4.f18003j.f18366e.m8000b(jElapsedRealtime);
                mo7517g();
                m7639m();
                if (m7825U()) {
                    SQLiteDatabase sQLiteDatabaseM7845p = m7845p();
                    c5198r0.f17800H.getClass();
                    int iDelete = sQLiteDatabaseM7845p.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(C5153I.f17549Q.m7600a(null).longValue())});
                    if (iDelete > 0) {
                        C5315m0 c5315m0Mo7589j = mo7589j();
                        c5315m0Mo7589j.f18220H.m7867a(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX INFO: renamed from: z */
    public final String m7865z(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m7845p().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e10) {
                mo7589j().f18224f.m7869c("Database error", str, e10);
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

    /* JADX INFO: renamed from: z0 */
    public final void m7866z0() {
        m7639m();
        m7845p().setTransactionSuccessful();
    }
}
