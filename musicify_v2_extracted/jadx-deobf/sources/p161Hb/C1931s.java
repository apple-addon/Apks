package p161Hb;

import ai.C8541r;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p134G4.C1521c;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p152H1.C1878n;
import p326Pb.C4603e;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;
import p931wb.EnumC24655f;

/* JADX INFO: renamed from: Hb.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1931s {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3222a(EnumC24655f anisetteVersion, byte[] mid, byte[] srm, AbstractC18775c abstractC18775c) throws C23314g, IOException {
        C1930r c1930r;
        C1932t.a aVar;
        if (abstractC18775c instanceof C1930r) {
            c1930r = (C1930r) abstractC18775c;
            int i10 = c1930r.f6265c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1930r.f6265c = i10 - Integer.MIN_VALUE;
            } else {
                c1930r = new C1930r(abstractC18775c);
            }
        } else {
            c1930r = new C1930r(abstractC18775c);
        }
        Object objM29616a = c1930r.f6264b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1930r.f6265c;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            EnumC24655f enumC24655f = EnumC24655f.f84097V1;
            String str = anisetteVersion == enumC24655f ? "md-sync-machine" : "amd-sync-machine";
            C1932t.a aVar2 = C1932t.f6266a;
            AbstractC23310c.a aVar3 = new AbstractC23310c.a();
            aVar3.m29622e(Request.Method.POST);
            aVar3.f77934a = str;
            aVar3.f77937d = false;
            aVar3.f77941h = new C1929q();
            aVar3.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
            C19981l.m26525g(anisetteVersion, "anisetteVersion");
            C19981l.m26525g(mid, "mid");
            C19981l.m26525g(srm, "srm");
            long jDsid = C0767v.m1394e().m26791a().dsid();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (anisetteVersion == enumC24655f) {
                linkedHashMap.put(CarPlaybackEvent.KEY_DSID, Long.valueOf(jDsid));
            }
            if (mid.length != 0) {
                linkedHashMap.put("machineId", C1732w.m2978w(C15329e.m19205b(mid)));
            }
            if (srm.length != 0) {
                linkedHashMap.put("clientData", C1732w.m2978w(C15329e.m19205b(srm)));
            }
            C15325a c15325a = new C15325a();
            c15325a.m19187a(linkedHashMap);
            String strM19208a = C15333i.m19208a(c15325a);
            C19981l.m26522d(strM19208a);
            C23309b c23309bM2624d = C1521c.m2624d(strM19208a, C1711b.f5563b, "getBytes(...)", aVar3);
            c1930r.f6263a = aVar2;
            c1930r.f6265c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1930r);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = c1930r.f6263a;
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        aVar.getClass();
        Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(C4603e.m6903d(c23313f.f77956b)), (Class<Object>) C1932t.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (C1932t) objFromJson;
    }
}
