package Re;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1980t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f18114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1956o f18115c;

    public C1980t(C1956o c1956o, String str) {
        this.f18115c = c1956o;
        C5538m.e(str);
        this.f18113a = str;
        this.f18114b = -1L;
    }

    public final List<r> a() {
        C1956o c1956o = this.f18115c;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(this.f18114b);
        String str = this.f18113a;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = c1956o.p().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, strValueOf}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    List<r> list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                do {
                    long j10 = cursorQuery.getLong(0);
                    long j11 = cursorQuery.getLong(3);
                    boolean z10 = cursorQuery.getLong(5) == 1;
                    byte[] blob = cursorQuery.getBlob(4);
                    if (j10 > this.f18114b) {
                        this.f18114b = j10;
                    }
                    try {
                        com.google.android.gms.internal.measurement.J1.a aVar = (com.google.android.gms.internal.measurement.J1.a) j4.y(com.google.android.gms.internal.measurement.J1.G(), blob);
                        String string = cursorQuery.getString(1);
                        if (string == null) {
                            string = "";
                        }
                        aVar.k();
                        com.google.android.gms.internal.measurement.J1.B((com.google.android.gms.internal.measurement.J1) aVar.f53885b, string);
                        long j12 = cursorQuery.getLong(2);
                        aVar.k();
                        com.google.android.gms.internal.measurement.J1.D(j12, (com.google.android.gms.internal.measurement.J1) aVar.f53885b);
                        arrayList.add(new r(j10, j11, z10, (com.google.android.gms.internal.measurement.J1) aVar.i()));
                    } catch (IOException e10) {
                        c1956o.j().f17991f.c("Data loss. Failed to merge raw event. appId", C1947m0.m(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e11) {
                c1956o.j().f17991f.c("Data loss. Error querying raw events batch. appId", C1947m0.m(str), e11);
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    public C1980t(C1956o c1956o, String str, long j10) {
        this.f18115c = c1956o;
        C5538m.e(str);
        this.f18113a = str;
        this.f18114b = c1956o.r(-1L, "select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j10)});
    }
}
