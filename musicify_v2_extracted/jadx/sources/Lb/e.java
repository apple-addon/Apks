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
public final class e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p150gi.c cVar) throws Exception {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f11655b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f11655b = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.f11654a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f11655b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "invoiceReductionSrv";
            aVarB.e(Request.Method.GET);
            p400tb.b bVarA = aVarB.a();
            cVar2.f11655b = 1;
            objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(String str, p150gi.c cVar) throws Exception {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f11657b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f11657b = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object objA = dVar.f11656a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f11657b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "invoiceReductionSrv";
            aVarB.e(Request.Method.POST);
            aVarB.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            p400tb.b bVarD = C1135c.d(str, C1150b.f5517b, "getBytes(...)", aVarB);
            dVar.f11657b = 1;
            objA = p400tb.c.a(bVarD, dVar);
            if (objA == aVar) {
                return aVar;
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
