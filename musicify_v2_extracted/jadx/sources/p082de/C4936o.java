package p082de;

import J3.C1358q;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3125n;
import p038be.C3127p;
import p146ge.o;
import p146ge.p;
import p146ge.q;
import p146ge.r;
import p283ne.C5538m;

/* JADX INFO: renamed from: de.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4936o extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f56850q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f56851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C4929h f56852s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4936o(C4929h c4929h, int i10, int i11) {
        super(c4929h, false);
        this.f56850q = i10;
        this.f56851r = i11;
        this.f56852s = c4929h;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    @Override // p082de.D
    public final void l() throws p {
        C5538m.d("Must be called from the main thread.");
        C4929h c4929h = this.f56852s;
        C4925d c4925dF = c4929h.f();
        c4925dF.getClass();
        C5538m.d("Must be called from the main thread.");
        SparseIntArray sparseIntArray = c4925dF.f56783e;
        int i10 = this.f56850q;
        int i11 = sparseIntArray.get(i10, -1);
        C3125n c3125n = null;
        if (i11 == -1) {
            C3127p c3127pG = c4929h.g();
            C5538m.h(c3127pG);
            int i12 = 0;
            while (true) {
                ArrayList arrayList = c3127pG.f36057Q;
                if (i12 >= arrayList.size()) {
                    i11 = -1;
                    break;
                }
                C3125n c3125n2 = (i12 < 0 || i12 >= arrayList.size()) ? null : (C3125n) arrayList.get(i12);
                C5538m.h(c3125n2);
                if (c3125n2.f36042b == i10) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        int i13 = this.f56851r;
        if (i13 < 0) {
            Locale locale = Locale.ROOT;
            a(new C(this, new Status(2001, C1358q.d(i13, "Invalid request: Invalid newIndex ", "."), null, null)));
            return;
        }
        if (i11 == i13) {
            a(new C(this, new Status(0, null, null, null)));
            return;
        }
        if (i13 > i11) {
            i13++;
        }
        C5538m.d("Must be called from the main thread.");
        int iD = c4929h.f().d(i13);
        if (iD == 0) {
            C3127p c3127pG2 = c4929h.g();
            if (c3127pG2 != null) {
                if (i13 >= 0) {
                    ArrayList arrayList2 = c3127pG2.f36057Q;
                    if (i13 < arrayList2.size()) {
                        c3125n = (C3125n) arrayList2.get(i13);
                    }
                }
                if (c3125n != null) {
                    iD = c3125n.f36042b;
                } else {
                    iD = 0;
                }
            } else {
                iD = 0;
            }
        }
        r rVarM = m();
        int[] iArr = {i10};
        q qVar = c4929h.f56834c;
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        long jC = qVar.c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "QUEUE_REORDER");
            jSONObject.put("mediaSessionId", qVar.e());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, iArr[0]);
            jSONObject.put("itemIds", jSONArray);
            if (iD != 0) {
                jSONObject.put("insertBefore", iD);
            }
            int i14 = qVar.f58799i;
            if (i14 != -1) {
                jSONObject.put("sequenceNumber", i14);
            }
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.f58810u.a(jC, new o(qVar, rVarM));
    }
}
