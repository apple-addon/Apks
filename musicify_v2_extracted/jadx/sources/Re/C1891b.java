package Re;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1891b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.J1 f17707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f17708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f17710d;

    public C1891b(s4 s4Var) {
        this.f17710d = s4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.internal.measurement.J1 a(com.google.android.gms.internal.measurement.J1 j10, String str) {
        com.google.android.gms.internal.measurement.J1 j11;
        Pair pair;
        Object obj;
        String strI = j10.I();
        List listJ = j10.J();
        s4 s4Var = this.f17710d;
        s4Var.h();
        Long l = (Long) j4.R(j10, "_eid");
        boolean z10 = l != null;
        if (z10 && strI.equals("_ep")) {
            C5538m.h(l);
            s4Var.h();
            String str2 = (String) j4.R(j10, "_en");
            Cursor cursorRawQuery = null;
            if (TextUtils.isEmpty(str2)) {
                s4Var.j().f17992g.a(l, "Extra parameter without an event name. eventId");
                return null;
            }
            if (this.f17707a == null || this.f17708b == null || l.longValue() != this.f17708b.longValue()) {
                C1956o c1956oI = s4Var.i();
                c1956oI.g();
                c1956oI.m();
                try {
                    try {
                        j11 = null;
                        try {
                            cursorRawQuery = c1956oI.p().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        Pair pairCreate = Pair.create((com.google.android.gms.internal.measurement.J1) ((com.google.android.gms.internal.measurement.J1.a) j4.y(com.google.android.gms.internal.measurement.J1.G(), cursorRawQuery.getBlob(0))).i(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                        pair = pairCreate;
                                    } catch (IOException e10) {
                                        c1956oI.j().f17991f.d("Failed to merge main event. appId, eventId", C1947m0.m(str), l, e10);
                                        cursorRawQuery.close();
                                        pair = j11;
                                    }
                                    if (pair != 0 || (obj = pair.first) == null) {
                                        s4Var.j().f17992g.c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                        return j11;
                                    }
                                    this.f17707a = (com.google.android.gms.internal.measurement.J1) obj;
                                    this.f17709c = ((Long) pair.second).longValue();
                                    s4Var.h();
                                    this.f17708b = (Long) j4.R(this.f17707a, "_eid");
                                } else {
                                    c1956oI.j().f17987H.b("Main event not found");
                                    cursorRawQuery.close();
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                                c1956oI.j().f17991f.a(e, "Error selecting main event");
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                            }
                        } catch (SQLiteException e12) {
                            e = e12;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            cursorRawQuery = null;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (SQLiteException e13) {
                    e = e13;
                    j11 = null;
                } catch (Throwable th4) {
                    th = th4;
                }
                pair = j11;
                if (pair != 0) {
                }
                s4Var.j().f17992g.c("Extra parameter without existing main event. eventName, eventId", str2, l);
                return j11;
            }
            long j12 = this.f17709c - 1;
            this.f17709c = j12;
            if (j12 <= 0) {
                C1956o c1956oI2 = s4Var.i();
                c1956oI2.g();
                c1956oI2.j().f17987H.a(str, "Clearing complex main event info. appId");
                try {
                    c1956oI2.p().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e14) {
                    c1956oI2.j().f17991f.a(e14, "Error clearing complex main event");
                }
            } else {
                s4Var.i().L(str, l, this.f17709c, this.f17707a);
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.L1 l10 : this.f17707a.J()) {
                s4Var.h();
                if (j4.x(j10, l10.J()) == null) {
                    arrayList.add(l10);
                }
            }
            if (arrayList.isEmpty()) {
                s4Var.j().f17992g.a(str2, "No unique parameters in main event. eventName");
            } else {
                arrayList.addAll(listJ);
                listJ = arrayList;
            }
            strI = str2;
        } else if (z10) {
            this.f17708b = l;
            this.f17707a = j10;
            s4Var.h();
            Serializable serializableR = j4.R(j10, "_epc");
            long jLongValue = ((Long) (serializableR != null ? serializableR : 0L)).longValue();
            this.f17709c = jLongValue;
            if (jLongValue <= 0) {
                s4Var.j().f17992g.a(strI, "Complex event with zero extra param count. eventName");
            } else {
                C1956o c1956oI3 = s4Var.i();
                C5538m.h(l);
                c1956oI3.L(str, l, this.f17709c, j10);
            }
        }
        com.google.android.gms.internal.measurement.J1.a aVarP = j10.p();
        aVarP.k();
        com.google.android.gms.internal.measurement.J1.B((com.google.android.gms.internal.measurement.J1) aVarP.f53885b, strI);
        aVarP.k();
        com.google.android.gms.internal.measurement.J1.x((com.google.android.gms.internal.measurement.J1) aVarP.f53885b);
        aVarP.k();
        com.google.android.gms.internal.measurement.J1.A((com.google.android.gms.internal.measurement.J1) aVarP.f53885b, listJ);
        return (com.google.android.gms.internal.measurement.J1) aVarP.i();
    }
}
