package p516zb;

import Gj.A;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p382sb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Comparable a(Uri uri, c cVar) {
        k kVar;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f87331b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f87331b = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(cVar);
            }
        } else {
            kVar = new k(cVar);
        }
        Object objA = kVar.f87330a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = kVar.f87331b;
        if (i11 == 0) {
            r.b(objA);
            Request requestBuild = new Request.Builder().setUri(uri).setMethod(Request.Method.GET).followRedirects(false).build();
            d.b bVar = d.f75574a;
            p382sb.c cVarA = d.a.a();
            kVar.f87331b = 1;
            objA = cVarA.a(requestBuild, kVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        String str = ((Response) objA).getHeaders().get("location");
        if (str != null && str.length() > 0) {
            return Uri.parse(A.k0(str).toString());
        }
        return null;
    }
}
