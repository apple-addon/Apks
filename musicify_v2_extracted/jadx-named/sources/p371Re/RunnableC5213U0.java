package p371Re;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.util.HashMap;
import ne.C20856m;
import p118F9.C1365k;

/* JADX INFO: renamed from: Re.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5213U0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ BinderC5218V0 f17875a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C5307k4 f17876b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ C5278g f17877c;

    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0113  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x014a  */
    /* JADX WARN: Code duplicated, block: B:52:0x019b A[Catch: SQLiteException -> 0x01ab, TRY_LEAVE, TryCatch #8 {SQLiteException -> 0x01ab, blocks: (B:50:0x0176, B:52:0x019b), top: B:78:0x0176 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x01df  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0234  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        C5289h4 c5289h4M7861x;
        long j10;
        int iM7423a;
        HashMap map;
        String str;
        int i10;
        C5259c4.c cVar;
        long j11;
        C5326o c5326o;
        C5198R0 c5198r0;
        ContentValues contentValues;
        BinderC5218V0 binderC5218V0 = this.f17875a;
        binderC5218V0.f17883f.m7696i0();
        String str2 = this.f17876b.f18174a;
        C20856m.m27427h(str2);
        C5259c4 c5259c4 = binderC5218V0.f17883f;
        C5296j c5296jM7683Y = c5259c4.m7683Y();
        C5202S<Boolean> c5202s = C5153I.f17546O0;
        Cursor cursor2 = null;
        if (c5296jM7683Y.m7745r(null, c5202s)) {
            C1365k.m2302f(c5259c4);
            C5326o c5326o2 = c5259c4.f17990c;
            C5259c4.m7656t(c5326o2);
            C5278g c5278g = this.f17877c;
            long j12 = c5278g.f18068a;
            if (c5326o2.f18376a.f17823g.m7745r(null, c5202s)) {
                c5326o2.mo7517g();
                c5326o2.m7639m();
                try {
                    cursorQuery = c5326o2.m7845p().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowId=?", new String[]{String.valueOf(j12)}, null, null, null, "1");
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(1);
                                C20856m.m27427h(string);
                                byte[] blob = cursorQuery.getBlob(2);
                                String string2 = cursorQuery.getString(3);
                                String string3 = cursorQuery.getString(4);
                                int i11 = cursorQuery.getInt(5);
                                int i12 = cursorQuery.getInt(6);
                                cursorQuery.getLong(7);
                                try {
                                    cursor = cursorQuery;
                                    try {
                                        c5289h4M7861x = c5326o2.m7861x(string, j12, blob, string2, string3, i11, i12, cursorQuery.getLong(8), cursorQuery.getLong(9));
                                        cursor.close();
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                        cursorQuery = cursor;
                                        try {
                                            c5326o2.mo7589j().f18224f.m7869c("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j12), e);
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            c5289h4M7861x = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursorQuery;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor2 = cursor;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    c5326o2.mo7589j().f18224f.m7869c("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j12), e);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    c5289h4M7861x = null;
                                    j10 = c5278g.f18068a;
                                    if (c5289h4M7861x == null) {
                                        c5259c4.mo7589j().f18227j.m7869c("[sgtm] Queued batch doesn't exist. appId, rowId", str2, Long.valueOf(j10));
                                        return;
                                    }
                                    iM7423a = EnumC5126C2.SUCCESS.m7423a();
                                    map = c5259c4.f17999g0;
                                    str = c5289h4M7861x.f18091c;
                                    i10 = c5278g.f18069b;
                                    if (i10 == iM7423a) {
                                        if (i10 == EnumC5126C2.BACKOFF.m7423a()) {
                                            cVar = (C5259c4.c) map.get(str);
                                            if (cVar == null) {
                                                cVar = new C5259c4.c(c5259c4);
                                                map.put(str, cVar);
                                            } else {
                                                cVar.f18019b++;
                                                cVar.f18020c = cVar.m7713a();
                                            }
                                            long j13 = cVar.f18020c;
                                            c5259c4.mo7586b().getClass();
                                            long jCurrentTimeMillis = (j13 - System.currentTimeMillis()) / 1000;
                                            c5259c4.mo7589j().f18220H.m7870d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str2, str, Long.valueOf(jCurrentTimeMillis));
                                        }
                                        C5326o c5326o3 = c5259c4.f17990c;
                                        C5259c4.m7656t(c5326o3);
                                        c5326o3.m7831b0(Long.valueOf(j10));
                                        c5259c4.mo7589j().f18220H.m7869c("[sgtm] increased batch retry count after failed client upload. appId, rowId", str2, Long.valueOf(j10));
                                        return;
                                    }
                                    if (map.containsKey(str)) {
                                        map.remove(str);
                                    }
                                    C5326o c5326o4 = c5259c4.f17990c;
                                    C5259c4.m7656t(c5326o4);
                                    c5326o4.m7812H(Long.valueOf(j10));
                                    c5259c4.mo7589j().f18220H.m7869c("[sgtm] queued batch deleted after successful client upload. appId, rowId", str2, Long.valueOf(j10));
                                    j11 = c5278g.f18070c;
                                    if (j11 > 0) {
                                        c5326o = c5259c4.f17990c;
                                        C5259c4.m7656t(c5326o);
                                        c5198r0 = c5326o.f18376a;
                                        if (c5198r0.f17823g.m7745r(null, C5153I.f17546O0)) {
                                            c5326o.mo7517g();
                                            c5326o.m7639m();
                                            contentValues = new ContentValues();
                                            contentValues.put("upload_type", Integer.valueOf(EnumC5121B2.GOOGLE_SIGNAL.m7417a()));
                                            c5198r0.f17800H.getClass();
                                            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                            try {
                                                if (c5326o.m7845p().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j11), str2, String.valueOf(EnumC5121B2.GOOGLE_SIGNAL_PENDING.m7417a())}) != 1) {
                                                    c5326o.mo7589j().f18227j.m7869c("Google Signal pending batch not updated. appId, rowId", str2, Long.valueOf(j11));
                                                }
                                            } catch (SQLiteException e12) {
                                                c5326o.mo7589j().f18224f.m7870d("Failed to update google Signal pending batch. appid, rowId", str2, Long.valueOf(j11), e12);
                                                throw e12;
                                            }
                                        }
                                        c5259c4.mo7589j().f18220H.m7869c("[sgtm] queued Google Signal batch updated. appId, signalRowId", str2, Long.valueOf(j11));
                                        c5259c4.m7684Z(str2);
                                    }
                                }
                            } else {
                                cursorQuery.close();
                                c5289h4M7861x = null;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursor = cursorQuery;
                    }
                } catch (SQLiteException e14) {
                    e = e14;
                    cursorQuery = null;
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                c5289h4M7861x = null;
            }
            j10 = c5278g.f18068a;
            if (c5289h4M7861x == null) {
                c5259c4.mo7589j().f18227j.m7869c("[sgtm] Queued batch doesn't exist. appId, rowId", str2, Long.valueOf(j10));
                return;
            }
            iM7423a = EnumC5126C2.SUCCESS.m7423a();
            map = c5259c4.f17999g0;
            str = c5289h4M7861x.f18091c;
            i10 = c5278g.f18069b;
            if (i10 == iM7423a) {
                if (i10 == EnumC5126C2.BACKOFF.m7423a()) {
                    cVar = (C5259c4.c) map.get(str);
                    if (cVar == null) {
                        cVar = new C5259c4.c(c5259c4);
                        map.put(str, cVar);
                    } else {
                        cVar.f18019b++;
                        cVar.f18020c = cVar.m7713a();
                    }
                    long j14 = cVar.f18020c;
                    c5259c4.mo7586b().getClass();
                    long jCurrentTimeMillis2 = (j14 - System.currentTimeMillis()) / 1000;
                    c5259c4.mo7589j().f18220H.m7870d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str2, str, Long.valueOf(jCurrentTimeMillis2));
                }
                C5326o c5326o5 = c5259c4.f17990c;
                C5259c4.m7656t(c5326o5);
                c5326o5.m7831b0(Long.valueOf(j10));
                c5259c4.mo7589j().f18220H.m7869c("[sgtm] increased batch retry count after failed client upload. appId, rowId", str2, Long.valueOf(j10));
                return;
            }
            if (map.containsKey(str)) {
                map.remove(str);
            }
            C5326o c5326o6 = c5259c4.f17990c;
            C5259c4.m7656t(c5326o6);
            c5326o6.m7812H(Long.valueOf(j10));
            c5259c4.mo7589j().f18220H.m7869c("[sgtm] queued batch deleted after successful client upload. appId, rowId", str2, Long.valueOf(j10));
            j11 = c5278g.f18070c;
            if (j11 > 0) {
                c5326o = c5259c4.f17990c;
                C5259c4.m7656t(c5326o);
                c5198r0 = c5326o.f18376a;
                if (c5198r0.f17823g.m7745r(null, C5153I.f17546O0)) {
                    c5326o.mo7517g();
                    c5326o.m7639m();
                    contentValues = new ContentValues();
                    contentValues.put("upload_type", Integer.valueOf(EnumC5121B2.GOOGLE_SIGNAL.m7417a()));
                    c5198r0.f17800H.getClass();
                    contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                    if (c5326o.m7845p().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j11), str2, String.valueOf(EnumC5121B2.GOOGLE_SIGNAL_PENDING.m7417a())}) != 1) {
                        c5326o.mo7589j().f18227j.m7869c("Google Signal pending batch not updated. appId, rowId", str2, Long.valueOf(j11));
                    }
                }
                c5259c4.mo7589j().f18220H.m7869c("[sgtm] queued Google Signal batch updated. appId, signalRowId", str2, Long.valueOf(j11));
                c5259c4.m7684Z(str2);
            }
        }
    }
}
