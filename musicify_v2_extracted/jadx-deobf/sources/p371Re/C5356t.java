package p371Re;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.C16995J1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ne.C20856m;

/* JADX INFO: renamed from: Re.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5356t {

    /* JADX INFO: renamed from: a */
    public final String f18348a;

    /* JADX INFO: renamed from: b */
    public long f18349b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5326o f18350c;

    public C5356t(C5326o c5326o, String str) {
        this.f18350c = c5326o;
        C20856m.m27424e(str);
        this.f18348a = str;
        this.f18349b = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final List<C5344r> m7958a() {
        C5326o c5326o = this.f18350c;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(this.f18349b);
        String str = this.f18348a;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = c5326o.m7845p().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, strValueOf}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    List<C5344r> list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                do {
                    long j10 = cursorQuery.getLong(0);
                    long j11 = cursorQuery.getLong(3);
                    boolean z10 = cursorQuery.getLong(5) == 1;
                    byte[] blob = cursorQuery.getBlob(4);
                    if (j10 > this.f18349b) {
                        this.f18349b = j10;
                    }
                    try {
                        C16995J1.a aVar = (C16995J1.a) C5301j4.m7770y(C16995J1.m20854G(), blob);
                        String string = cursorQuery.getString(1);
                        if (string == null) {
                            string = "";
                        }
                        aVar.m21727k();
                        C16995J1.m20852B((C16995J1) aVar.f55330b, string);
                        long j12 = cursorQuery.getLong(2);
                        aVar.m21727k();
                        C16995J1.m20853D(j12, (C16995J1) aVar.f55330b);
                        arrayList.add(new C5344r(j10, j11, z10, (C16995J1) aVar.m21725i()));
                    } catch (IOException e10) {
                        c5326o.mo7589j().f18224f.m7869c("Data loss. Failed to merge raw event. appId", C5315m0.m7789m(str), e10);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e11) {
                c5326o.mo7589j().f18224f.m7869c("Data loss. Error querying raw events batch. appId", C5315m0.m7789m(str), e11);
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

    public C5356t(C5326o c5326o, String str, long j10) {
        this.f18350c = c5326o;
        C20856m.m27424e(str);
        this.f18348a = str;
        this.f18349b = c5326o.m7849r(-1L, "select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j10)});
    }
}
