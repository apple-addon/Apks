package p883tb;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p067D1.C0767v;
import p803oi.InterfaceC21238q;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: tb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23309b extends AbstractC23310c {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC23310c.a f77927g;

    public C23309b(AbstractC23310c.a aVar) {
        this.f77927g = aVar;
    }

    @Override // p883tb.AbstractC23310c
    /* JADX INFO: renamed from: c */
    public final boolean mo29614c(Request request, Response response, List<? extends InterfaceC25084d> protocolActions) {
        C19981l.m26525g(request, "request");
        C19981l.m26525g(response, "response");
        C19981l.m26525g(protocolActions, "protocolActions");
        super.mo29614c(request, response, protocolActions);
        InterfaceC21238q<? super Request, ? super Response, ? super List<? extends InterfaceC25084d>, Boolean> interfaceC21238q = this.f77927g.f77941h;
        if (interfaceC21238q != null) {
            return interfaceC21238q.invoke(request, response, protocolActions).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m29615d(Request.Builder builder, AbstractC18775c abstractC18775c) throws Exception {
        C23308a c23308a;
        C23309b c23309b;
        String str;
        Uri uri;
        if (abstractC18775c instanceof C23308a) {
            c23308a = (C23308a) abstractC18775c;
            int i10 = c23308a.f77926f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23308a.f77926f = i10 - Integer.MIN_VALUE;
            } else {
                c23308a = new C23308a(this, abstractC18775c);
            }
        } else {
            c23308a = new C23308a(this, abstractC18775c);
        }
        Object obj = c23308a.f77924d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23308a.f77926f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            String str2 = this.f77927g.f77934a;
            if (str2 != null) {
                C20307b c20307bM1394e = C0767v.m1394e();
                c23308a.f77921a = this;
                c23308a.f77922b = builder;
                c23308a.f77923c = str2;
                c23308a.f77926f = 1;
                Object objM26789b = C20307b.m26789b(c20307bM1394e, null, c23308a, 3);
                if (objM26789b == enumC18475a) {
                    return enumC18475a;
                }
                c23309b = this;
                str = str2;
                obj = objM26789b;
            } else {
                c23309b = this;
                uri = this.f77927g.f77943j.getUri();
            }
            if (uri != null) {
                c23309b.f77927g.f77943j.setUri(uri);
            }
            builder.assignFrom(c23309b.f77927g.f77943j);
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = c23308a.f77923c;
        builder = c23308a.f77922b;
        c23309b = c23308a.f77921a;
        C8541r.m11034b(obj);
        uri = ((Bag) obj).uriFromPath(str);
        if (uri == null) {
            this = c23309b;
            c23309b = this;
            uri = this.f77927g.f77943j.getUri();
        }
        if (uri != null) {
            c23309b.f77927g.f77943j.setUri(uri);
        }
        builder.assignFrom(c23309b.f77927g.f77943j);
        return Unit.f64582a;
    }
}
