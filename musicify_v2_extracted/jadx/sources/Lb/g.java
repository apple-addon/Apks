package Lb;

import G4.C1138f;
import H1.n;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p150gi.c cVar) throws Exception {
        f fVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f11659b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f11659b = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(cVar);
            }
        } else {
            fVar = new f(cVar);
        }
        Object objA = fVar.f11658a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f11659b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "appLoc";
            aVarB.e(Request.Method.GET);
            aVarB.c("Content-Encoding", AppleHeaderName.ContentTypeGzip);
            p400tb.b bVarA = aVarB.a();
            fVar.f11659b = 1;
            objA = p400tb.c.a(bVarA, fVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        p400tb.f fVar2 = (p400tb.f) objA;
        n.i(fVar2);
        String strBodyAsString = fVar2.f76211b.bodyAsString();
        return strBodyAsString == null ? "" : strBodyAsString;
    }
}
