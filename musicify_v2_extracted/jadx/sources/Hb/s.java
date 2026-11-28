package Hb;

import G4.C1135c;
import Gj.C1150b;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p457wb.f anisetteVersion, byte[] mid, byte[] srm, p150gi.c cVar) throws p400tb.g, IOException {
        r rVar;
        t.a aVar;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i10 = rVar.f6211c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f6211c = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(cVar);
            }
        } else {
            rVar = new r(cVar);
        }
        Object objA = rVar.f6210b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = rVar.f6211c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            p457wb.f fVar = p457wb.f.f82253V1;
            String str = anisetteVersion == fVar ? "md-sync-machine" : "amd-sync-machine";
            t.a aVar3 = t.f6212a;
            tb.c.a aVar4 = new tb.c.a();
            aVar4.e(Request.Method.POST);
            aVar4.f76189a = str;
            aVar4.f76192d = false;
            aVar4.f76196h = new q();
            aVar4.c("Content-Type", AppleHeaderName.ContentTypePlist);
            kotlin.jvm.internal.l.g(anisetteVersion, "anisetteVersion");
            kotlin.jvm.internal.l.g(mid, "mid");
            kotlin.jvm.internal.l.g(srm, "srm");
            long jDsid = D1.v.e().a().dsid();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (anisetteVersion == fVar) {
                linkedHashMap.put(CarPlaybackEvent.KEY_DSID, Long.valueOf(jDsid));
            }
            if (mid.length != 0) {
                linkedHashMap.put("machineId", Gj.w.w(com.apple.android.music.storeapi.bplist.e.b(mid)));
            }
            if (srm.length != 0) {
                linkedHashMap.put("clientData", Gj.w.w(com.apple.android.music.storeapi.bplist.e.b(srm)));
            }
            com.apple.android.music.storeapi.bplist.a aVar5 = new com.apple.android.music.storeapi.bplist.a();
            aVar5.a(linkedHashMap);
            String strA = com.apple.android.music.storeapi.bplist.i.a(aVar5);
            kotlin.jvm.internal.l.d(strA);
            p400tb.b bVarD = C1135c.d(strA, C1150b.f5517b, "getBytes(...)", aVar4);
            rVar.f6209a = aVar3;
            rVar.f6211c = 1;
            objA = p400tb.c.a(bVarD, rVar);
            if (objA == aVar2) {
                return aVar2;
            }
            aVar = aVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = rVar.f6209a;
            p020ai.r.b(objA);
        }
        p400tb.f fVar2 = (p400tb.f) objA;
        H1.n.i(fVar2);
        aVar.getClass();
        Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(Pb.e.d(fVar2.f76211b)), (Class<Object>) t.class);
        kotlin.jvm.internal.l.f(objFromJson, "fromJson(...)");
        return (t) objFromJson;
    }
}
