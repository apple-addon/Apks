package p734kb;

import ai.C8541r;
import com.apple.android.music.model.AssetUrls;
import com.apple.android.music.model.LookupUrlsResponse;
import com.apple.android.music.model.UrlVariants;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.InputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import p034Bc.C0349b;
import p035Bd.C0354c;
import p067D1.C0767v;
import p122Fd.C1417d;
import p270Mh.C3747a;
import p292Nj.InterfaceC4052G;
import p455Vh.C7220a;
import p660gk.C18824s;
import p803oi.InterfaceC21237p;
import p994zb.C25782j;

/* JADX INFO: renamed from: kb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.LookupRxBridge$lookupItemUrlsById$1$1", m24904f = "LookupRxBridge.kt", m24905l = {78}, m24906m = "invokeSuspend")
public final class C19896j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public UrlVariants f64351a;

    /* JADX INFO: renamed from: b */
    public int f64352b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f64353c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3747a.a f64354d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19896j(C3747a.a aVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f64353c = str;
        this.f64354d = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19896j(this.f64354d, this.f64353c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19896j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        UrlVariants urlVariants;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64352b;
        String str = this.f64353c;
        C3747a.a aVar = this.f64354d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                UrlVariants urlVariants2 = new UrlVariants((AssetUrls) null, (String) null, (String) null, (String) null, 15, (C19976g) null);
                C0767v.m1394e();
                List listM568l = C0354c.m568l(str);
                this.f64351a = urlVariants2;
                this.f64352b = 1;
                obj = C25782j.m32200b(listM568l, "url", this, 8);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                urlVariants = urlVariants2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                urlVariants = this.f64351a;
                C8541r.m11034b(obj);
            }
            Response response = (Response) obj;
            InputStream inputStreamBodyAsInputStream = response != null ? response.bodyAsInputStream() : null;
            if (inputStreamBodyAsInputStream == null) {
                if (!aVar.mo318e()) {
                    aVar.m5758a(urlVariants);
                }
                return Unit.f64582a;
            }
            UrlVariants urlVariants3 = ((LookupUrlsResponse) C1417d.m2440e(C18824s.m25077a(new C0349b(8)), LookupUrlsResponse.INSTANCE.serializer(), inputStreamBodyAsInputStream)).getResults().get(str);
            if (urlVariants3 != null) {
                urlVariants = urlVariants3;
            }
            if (!aVar.mo318e()) {
                aVar.m5758a(urlVariants);
            }
            return Unit.f64582a;
        } catch (Exception e10) {
            if (!aVar.mo318e() && !aVar.m5760c(e10)) {
                C7220a.m9702a(e10);
            }
        }
    }
}
