package Lb;

import G4.C1135c;
import G4.C1138f;
import Gj.C1150b;
import H1.n;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, p150gi.c cVar) throws Exception {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f11653b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f11653b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object objA = aVar.f11652a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f11653b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "revokeMusicSDKAuthorizationSrv";
            aVarB.e(Request.Method.POST);
            aVarB.c("Content-Type", AppleHeaderName.ContentTypeForm);
            p400tb.b bVarD = C1135c.d("musicId=" + str, C1150b.f5517b, "getBytes(...)", aVarB);
            aVar.f11653b = 1;
            objA = p400tb.c.a(bVarD, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        p400tb.f fVar = (p400tb.f) objA;
        n.i(fVar);
        String strBodyAsString = fVar.f76211b.bodyAsString();
        return strBodyAsString == null ? "" : strBodyAsString;
    }
}
