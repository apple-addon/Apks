package Jb;

import H1.n;
import com.apple.android.music.storeapi.modelprivate.Request;
import p020ai.r;
import p150gi.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, String str2, c cVar) throws Exception {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f9303b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9303b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object objA = aVar.f9302a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f9303b;
        if (i11 == 0) {
            r.b(objA);
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f(str);
            aVar3.e(Request.Method.GET);
            aVar3.c("authorization", str2);
            p400tb.b bVarA = aVar3.a();
            aVar.f9303b = 1;
            objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        f fVar = (f) objA;
        n.i(fVar);
        return fVar.f76211b.bodyAsString();
    }
}
