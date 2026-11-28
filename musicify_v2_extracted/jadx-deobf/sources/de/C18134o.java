package de;

import android.util.SparseIntArray;
import be.C10004n;
import be.C10006p;
import com.google.android.gms.common.api.Status;
import ge.C18745o;
import ge.C18746p;
import ge.C18747q;
import ge.InterfaceC18748r;
import java.util.ArrayList;
import java.util.Locale;
import ne.C20856m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p195J3.C2519q;

/* JADX INFO: renamed from: de.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18134o extends AbstractC18100D {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f58359q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f58360r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C18127h f58361s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18134o(C18127h c18127h, int i10, int i11) {
        super(c18127h, false);
        this.f58359q = i10;
        this.f58360r = i11;
        this.f58361s = c18127h;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    @Override // de.AbstractC18100D
    /* JADX INFO: renamed from: l */
    public final void mo24083l() throws C18746p {
        C20856m.m27423d("Must be called from the main thread.");
        C18127h c18127h = this.f58361s;
        C18123d c18123dM24131f = c18127h.m24131f();
        c18123dM24131f.getClass();
        C20856m.m27423d("Must be called from the main thread.");
        SparseIntArray sparseIntArray = c18123dM24131f.f58289e;
        int i10 = this.f58359q;
        int i11 = sparseIntArray.get(i10, -1);
        C10004n c10004n = null;
        if (i11 == -1) {
            C10006p c10006pM24132g = c18127h.m24132g();
            C20856m.m27427h(c10006pM24132g);
            int i12 = 0;
            while (true) {
                ArrayList arrayList = c10006pM24132g.f36616Q;
                if (i12 >= arrayList.size()) {
                    i11 = -1;
                    break;
                }
                C10004n c10004n2 = (i12 < 0 || i12 >= arrayList.size()) ? null : (C10004n) arrayList.get(i12);
                C20856m.m27427h(c10004n2);
                if (c10004n2.f36601b == i10) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        int i13 = this.f58360r;
        if (i13 < 0) {
            Locale locale = Locale.ROOT;
            m20344a(new C18099C(this, new Status(2001, C2519q.m4021d(i13, "Invalid request: Invalid newIndex ", "."), null, null)));
            return;
        }
        if (i11 == i13) {
            m20344a(new C18099C(this, new Status(0, null, null, null)));
            return;
        }
        if (i13 > i11) {
            i13++;
        }
        C20856m.m27423d("Must be called from the main thread.");
        int iM24093d = c18127h.m24131f().m24093d(i13);
        if (iM24093d == 0) {
            C10006p c10006pM24132g2 = c18127h.m24132g();
            if (c10006pM24132g2 != null) {
                if (i13 >= 0) {
                    ArrayList arrayList2 = c10006pM24132g2.f36616Q;
                    if (i13 < arrayList2.size()) {
                        c10004n = (C10004n) arrayList2.get(i13);
                    }
                }
                if (c10004n != null) {
                    iM24093d = c10004n.f36601b;
                } else {
                    iM24093d = 0;
                }
            } else {
                iM24093d = 0;
            }
        }
        InterfaceC18748r interfaceC18748rM24084m = m24084m();
        int[] iArr = {i10};
        C18747q c18747q = c18127h.f58342c;
        c18747q.getClass();
        JSONObject jSONObject = new JSONObject();
        long jM24880c = c18747q.m24880c();
        try {
            jSONObject.put("requestId", jM24880c);
            jSONObject.put("type", "QUEUE_REORDER");
            jSONObject.put("mediaSessionId", c18747q.m24863e());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, iArr[0]);
            jSONObject.put("itemIds", jSONArray);
            if (iM24093d != 0) {
                jSONObject.put("insertBefore", iM24093d);
            }
            int i14 = c18747q.f60357i;
            if (i14 != -1) {
                jSONObject.put("sequenceNumber", i14);
            }
        } catch (JSONException unused) {
        }
        c18747q.m24879b(jM24880c, jSONObject.toString());
        c18747q.f60369u.m24872a(jM24880c, new C18745o(c18747q, interfaceC18748rM24084m));
    }
}
