package p400tb;

import D1.v;
import android.net.Uri;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p308oi.q;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c.a f76182g;

    public b(c.a aVar) {
        this.f76182g = aVar;
    }

    @Override // p400tb.c
    public final boolean c(Request request, Response response, List<? extends d> protocolActions) {
        l.g(request, "request");
        l.g(response, "response");
        l.g(protocolActions, "protocolActions");
        super.c(request, response, protocolActions);
        q<? super Request, ? super Response, ? super List<? extends d>, Boolean> qVar = this.f76182g.f76196h;
        if (qVar != null) {
            return qVar.invoke(request, response, protocolActions).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Request.Builder builder, c cVar) throws Exception {
        a aVar;
        b bVar;
        String str;
        Uri uri;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f76181f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f76181f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object obj = aVar.f76179d;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i11 = aVar.f76181f;
        if (i11 == 0) {
            r.b(obj);
            String str2 = this.f76182g.f76189a;
            if (str2 != null) {
                p243lb.b bVarE = v.e();
                aVar.f76176a = this;
                aVar.f76177b = builder;
                aVar.f76178c = str2;
                aVar.f76181f = 1;
                Object objB = p243lb.b.b(bVarE, null, aVar, 3);
                if (objB == aVar2) {
                    return aVar2;
                }
                bVar = this;
                str = str2;
                obj = objB;
            } else {
                bVar = this;
                uri = this.f76182g.f76198j.getUri();
            }
            if (uri != null) {
                bVar.f76182g.f76198j.setUri(uri);
            }
            builder.assignFrom(bVar.f76182g.f76198j);
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = aVar.f76178c;
        builder = aVar.f76177b;
        bVar = aVar.f76176a;
        r.b(obj);
        uri = ((Bag) obj).uriFromPath(str);
        if (uri == null) {
            this = bVar;
            bVar = this;
            uri = this.f76182g.f76198j.getUri();
        }
        if (uri != null) {
            bVar.f76182g.f76198j.setUri(uri);
        }
        builder.assignFrom(bVar.f76182g.f76198j);
        return Unit.f62964a;
    }
}
