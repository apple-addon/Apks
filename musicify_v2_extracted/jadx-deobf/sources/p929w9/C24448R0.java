package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C24929D;
import p972y9.InterfaceC25342h;

/* JADX INFO: renamed from: w9.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getResourceTypedEntities$2", m24904f = "MediaApiImpl.kt", m24905l = {336, 337, C13449BR.pointerCenterX}, m24906m = "invokeSuspend")
public final class C24448R0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25342h f82876a;

    /* JADX INFO: renamed from: b */
    public Long f82877b;

    /* JADX INFO: renamed from: c */
    public String f82878c;

    /* JADX INFO: renamed from: d */
    public String f82879d;

    /* JADX INFO: renamed from: e */
    public int f82880e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f82881f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ LinkedHashMap f82882g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map<String, String> f82883h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24448R0(C24445Q c24445q, LinkedHashMap linkedHashMap, Map map, Continuation continuation) {
        super(1, continuation);
        this.f82881f = c24445q;
        this.f82882g = linkedHashMap;
        this.f82883h = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24448R0(this.f82881f, this.f82882g, this.f82883h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24448R0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (r0 == r8) goto L23;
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
        Object objMo31111e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82880e;
        C24445Q c24445q = this.f82881f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24929D c24929d = c24445q.f82784k;
            if (c24929d == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82876a = c24929d;
            this.f82877b = l;
            this.f82878c = strM30568E0;
            this.f82880e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25342h = c24929d;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82878c;
            Long l10 = this.f82877b;
            InterfaceC25342h interfaceC25342h2 = this.f82876a;
            C8541r.m11034b(obj);
            interfaceC25342h = interfaceC25342h2;
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f82879d;
            String str4 = this.f82878c;
            Long l11 = this.f82877b;
            InterfaceC25342h interfaceC25342h3 = this.f82876a;
            C8541r.m11034b(obj);
            interfaceC25342h = interfaceC25342h3;
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f82883h);
            this.f82876a = null;
            this.f82877b = null;
            this.f82878c = null;
            this.f82879d = null;
            this.f82880e = 3;
            String str5 = str;
            InterfaceC25342h interfaceC25342h4 = interfaceC25342h;
            objMo31111e = interfaceC25342h4.mo31111e(l, str5, str2, (String) objMo30609f0, this.f82882g, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31111e = obj;
        }
        return (MediaApiResponse) objMo31111e;
        str2 = (String) objM30641w0;
        this.f82876a = interfaceC25342h;
        this.f82877b = l;
        this.f82878c = str;
        this.f82879d = str2;
        this.f82880e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f82883h);
            this.f82876a = null;
            this.f82877b = null;
            this.f82878c = null;
            this.f82879d = null;
            this.f82880e = 3;
            String str6 = str;
            InterfaceC25342h interfaceC25342h5 = interfaceC25342h;
            objMo31111e = interfaceC25342h5.mo31111e(l, str6, str2, (String) objMo30609f0, this.f82882g, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
