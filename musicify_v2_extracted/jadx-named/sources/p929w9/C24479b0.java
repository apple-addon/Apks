package p929w9;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C24929D;
import p972y9.InterfaceC25342h;

/* JADX INFO: renamed from: w9.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEntities$2", m24904f = "MediaApiImpl.kt", m24905l = {C13449BR.topPadding, C13449BR.topTitle, C13449BR.titleResId}, m24906m = "invokeSuspend")
public final class C24479b0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25342h f83096a;

    /* JADX INFO: renamed from: b */
    public Long f83097b;

    /* JADX INFO: renamed from: c */
    public String f83098c;

    /* JADX INFO: renamed from: d */
    public String f83099d;

    /* JADX INFO: renamed from: e */
    public int f83100e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83101f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83102g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ List<String> f83103h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Map<String, String> f83104j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24479b0(C24445Q c24445q, String str, List<String> list, Map<String, String> map, Continuation<? super C24479b0> continuation) {
        super(1, continuation);
        this.f83101f = c24445q;
        this.f83102g = str;
        this.f83103h = list;
        this.f83104j = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24479b0(this.f83101f, this.f83102g, this.f83103h, this.f83104j, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24479b0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00af, code lost:
    
        if (r0 == r9) goto L23;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Long l;
        Object objM30641w0;
        InterfaceC25342h interfaceC25342h;
        String str;
        String str2;
        Object objMo30609f0;
        Object objMo31109c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83100e;
        C24445Q c24445q = this.f83101f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24929D c24929d = c24445q.f82784k;
            if (c24929d == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83096a = c24929d;
            this.f83097b = l;
            this.f83098c = strM30568E0;
            this.f83100e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25342h = c24929d;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83098c;
            Long l10 = this.f83097b;
            interfaceC25342h = this.f83096a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83099d;
            String str4 = this.f83098c;
            Long l11 = this.f83097b;
            interfaceC25342h = this.f83096a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            String str5 = (String) objMo30609f0;
            String strM14454j0 = C10083v.m14454j0(this.f83103h, ",", null, null, null, 62);
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f83104j);
            this.f83096a = null;
            this.f83097b = null;
            this.f83098c = null;
            this.f83099d = null;
            this.f83100e = 3;
            Long l12 = l;
            objMo31109c = interfaceC25342h.mo31109c(l12, str, str2, str5, this.f83102g, strM14454j0, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31109c = obj;
        }
        return (MediaApiResponse) objMo31109c;
        str2 = (String) objM30641w0;
        this.f83096a = interfaceC25342h;
        this.f83097b = l;
        this.f83098c = str;
        this.f83099d = str2;
        this.f83100e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            String str6 = (String) objMo30609f0;
            String strM14454j1 = C10083v.m14454j0(this.f83103h, ",", null, null, null, 62);
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f83104j);
            this.f83096a = null;
            this.f83097b = null;
            this.f83098c = null;
            this.f83099d = null;
            this.f83100e = 3;
            Long l13 = l;
            objMo31109c = interfaceC25342h.mo31109c(l13, str, str2, str6, this.f83102g, strM14454j1, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
