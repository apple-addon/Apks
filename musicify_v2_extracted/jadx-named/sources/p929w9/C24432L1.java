package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;
import p972y9.InterfaceC25343i;

/* JADX INFO: renamed from: w9.L1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$reportAConcern$2", m24904f = "MediaApiImpl.kt", m24905l = {1373, 1374, 1370}, m24906m = "invokeSuspend")
public final class C24432L1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public AbstractC19574C f82680a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25343i f82681b;

    /* JADX INFO: renamed from: c */
    public Long f82682c;

    /* JADX INFO: renamed from: d */
    public String f82683d;

    /* JADX INFO: renamed from: e */
    public String f82684e;

    /* JADX INFO: renamed from: f */
    public int f82685f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f82686g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82687h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24432L1(String str, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f82686g = str;
        this.f82687h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24432L1(this.f82686g, continuation, this.f82687h);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24432L1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a6, code lost:
    
        if (r15 == r0) goto L25;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC25343i interfaceC25343i;
        String str;
        AbstractC19574C abstractC19574C;
        Long l;
        String str2;
        String str3;
        AbstractC19574C abstractC19574C2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82685f;
        C24445Q c24445q = this.f82687h;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(this.f82686g, C19602w.a.m26062a(AppleHeaderName.ContentTypeApplicationJson));
            C24966P0 c24966p0 = c24445q.f82778e;
            if (c24966p0 == null) {
                return null;
            }
            Long l10 = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82680a = c19573bM25972b;
            this.f82681b = c24966p0;
            this.f82682c = l10;
            this.f82683d = strM30568E0;
            this.f82685f = 1;
            Object objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25343i = c24966p0;
                str = strM30568E0;
                abstractC19574C = c19573bM25972b;
                obj = objM30641w0;
                l = l10;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82683d;
            l = this.f82682c;
            interfaceC25343i = this.f82681b;
            abstractC19574C = this.f82680a;
            C8541r.m11034b(obj);
        } else if (i10 == 2) {
            String str4 = this.f82684e;
            String str5 = this.f82683d;
            l = this.f82682c;
            InterfaceC25343i interfaceC25343i2 = this.f82681b;
            AbstractC19574C abstractC19574C3 = this.f82680a;
            C8541r.m11034b(obj);
            str2 = str4;
            str3 = str5;
            abstractC19574C2 = abstractC19574C3;
            interfaceC25343i = interfaceC25343i2;
            Long l11 = l;
            this.f82680a = null;
            this.f82681b = null;
            this.f82682c = null;
            this.f82683d = null;
            this.f82684e = null;
            this.f82685f = 3;
            obj = interfaceC25343i.mo31135s(l11, str3, str2, (String) obj, abstractC19574C2, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return (MediaApiResponse) obj;
        String str6 = (String) obj;
        this.f82680a = abstractC19574C;
        this.f82681b = interfaceC25343i;
        this.f82682c = l;
        this.f82683d = str;
        this.f82684e = str6;
        this.f82685f = 2;
        Object objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            str2 = str6;
            str3 = str;
            obj = objMo30609f0;
            abstractC19574C2 = abstractC19574C;
            Long l12 = l;
            this.f82680a = null;
            this.f82681b = null;
            this.f82682c = null;
            this.f82683d = null;
            this.f82684e = null;
            this.f82685f = 3;
            obj = interfaceC25343i.mo31135s(l12, str3, str2, (String) obj, abstractC19574C2, this);
        }
        return enumC18475a;
    }
}
