package p371Re;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C16995J1;
import com.google.android.gms.internal.measurement.C17009L1;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import ne.C20856m;

/* JADX INFO: renamed from: Re.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5248b {

    /* JADX INFO: renamed from: a */
    public C16995J1 f17936a;

    /* JADX INFO: renamed from: b */
    public Long f17937b;

    /* JADX INFO: renamed from: c */
    public long f17938c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5355s4 f17939d;

    public C5248b(C5355s4 c5355s4) {
        this.f17939d = c5355s4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final C16995J1 m7641a(C16995J1 c16995j1, String str) {
        C16995J1 c16995j2;
        Pair pair;
        Object obj;
        String strM20864I = c16995j1.m20864I();
        List listM20865J = c16995j1.m20865J();
        C5355s4 c5355s4 = this.f17939d;
        c5355s4.m7604h();
        Long l = (Long) C5301j4.m7762R(c16995j1, "_eid");
        boolean z10 = l != null;
        if (z10 && strM20864I.equals("_ep")) {
            C20856m.m27427h(l);
            c5355s4.m7604h();
            String str2 = (String) C5301j4.m7762R(c16995j1, "_en");
            Cursor cursorRawQuery = null;
            if (TextUtils.isEmpty(str2)) {
                c5355s4.mo7589j().f18225g.m7867a(l, "Extra parameter without an event name. eventId");
                return null;
            }
            if (this.f17936a == null || this.f17937b == null || l.longValue() != this.f17937b.longValue()) {
                C5326o c5326oM7605i = c5355s4.m7605i();
                c5326oM7605i.mo7517g();
                c5326oM7605i.m7639m();
                try {
                    try {
                        c16995j2 = null;
                        try {
                            cursorRawQuery = c5326oM7605i.m7845p().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        Pair pairCreate = Pair.create((C16995J1) ((C16995J1.a) C5301j4.m7770y(C16995J1.m20854G(), cursorRawQuery.getBlob(0))).m21725i(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                        pair = pairCreate;
                                    } catch (IOException e10) {
                                        c5326oM7605i.mo7589j().f18224f.m7870d("Failed to merge main event. appId, eventId", C5315m0.m7789m(str), l, e10);
                                        cursorRawQuery.close();
                                        pair = c16995j2;
                                    }
                                    if (pair != 0 || (obj = pair.first) == null) {
                                        c5355s4.mo7589j().f18225g.m7869c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                        return c16995j2;
                                    }
                                    this.f17936a = (C16995J1) obj;
                                    this.f17938c = ((Long) pair.second).longValue();
                                    c5355s4.m7604h();
                                    this.f17937b = (Long) C5301j4.m7762R(this.f17936a, "_eid");
                                } else {
                                    c5326oM7605i.mo7589j().f18220H.m7868b("Main event not found");
                                    cursorRawQuery.close();
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                                c5326oM7605i.mo7589j().f18224f.m7867a(e, "Error selecting main event");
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
                    c16995j2 = null;
                } catch (Throwable th4) {
                    th = th4;
                }
                pair = c16995j2;
                if (pair != 0) {
                }
                c5355s4.mo7589j().f18225g.m7869c("Extra parameter without existing main event. eventName, eventId", str2, l);
                return c16995j2;
            }
            long j10 = this.f17938c - 1;
            this.f17938c = j10;
            if (j10 <= 0) {
                C5326o c5326oM7605i2 = c5355s4.m7605i();
                c5326oM7605i2.mo7517g();
                c5326oM7605i2.mo7589j().f18220H.m7867a(str, "Clearing complex main event info. appId");
                try {
                    c5326oM7605i2.m7845p().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e14) {
                    c5326oM7605i2.mo7589j().f18224f.m7867a(e14, "Error clearing complex main event");
                }
            } else {
                c5355s4.m7605i().m7816L(str, l, this.f17938c, this.f17936a);
            }
            ArrayList arrayList = new ArrayList();
            for (C17009L1 c17009l1 : this.f17936a.m20865J()) {
                c5355s4.m7604h();
                if (C5301j4.m7769x(c16995j1, c17009l1.m20973J()) == null) {
                    arrayList.add(c17009l1);
                }
            }
            if (arrayList.isEmpty()) {
                c5355s4.mo7589j().f18225g.m7867a(str2, "No unique parameters in main event. eventName");
            } else {
                arrayList.addAll(listM20865J);
                listM20865J = arrayList;
            }
            strM20864I = str2;
        } else if (z10) {
            this.f17937b = l;
            this.f17936a = c16995j1;
            c5355s4.m7604h();
            Serializable serializableM7762R = C5301j4.m7762R(c16995j1, "_epc");
            long jLongValue = ((Long) (serializableM7762R != null ? serializableM7762R : 0L)).longValue();
            this.f17938c = jLongValue;
            if (jLongValue <= 0) {
                c5355s4.mo7589j().f18225g.m7867a(strM20864I, "Complex event with zero extra param count. eventName");
            } else {
                C5326o c5326oM7605i3 = c5355s4.m7605i();
                C20856m.m27427h(l);
                c5326oM7605i3.m7816L(str, l, this.f17938c, c16995j1);
            }
        }
        C16995J1.a aVarM21720p = c16995j1.m21720p();
        aVarM21720p.m21727k();
        C16995J1.m20852B((C16995J1) aVarM21720p.f55330b, strM20864I);
        aVarM21720p.m21727k();
        C16995J1.m20858x((C16995J1) aVarM21720p.f55330b);
        aVarM21720p.m21727k();
        C16995J1.m20851A((C16995J1) aVarM21720p.f55330b, listM20865J);
        return (C16995J1) aVarM21720p.m21725i();
    }
}
