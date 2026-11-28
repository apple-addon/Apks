package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C25036m1;
import p972y9.InterfaceC25347m;

/* JADX INFO: renamed from: w9.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSearchHints$2", m24904f = "MediaApiImpl.kt", m24905l = {1084, 1085, 1081}, m24906m = "invokeSuspend")
public final class C24476a1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiSearchHintsResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25347m f83081a;

    /* JADX INFO: renamed from: b */
    public Long f83082b;

    /* JADX INFO: renamed from: c */
    public String f83083c;

    /* JADX INFO: renamed from: d */
    public String f83084d;

    /* JADX INFO: renamed from: e */
    public int f83085e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83086f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83087g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map<String, String> f83088h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24476a1(String str, Map map, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f83086f = c24445q;
        this.f83087g = str;
        this.f83088h = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24476a1(this.f83087g, this.f83088h, continuation, this.f83086f);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiSearchHintsResponse> continuation) {
        return ((C24476a1) create(continuation)).invokeSuspend(Unit.f64582a);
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
        InterfaceC25347m interfaceC25347m;
        String str;
        String str2;
        Object objMo30609f0;
        Object objMo31174a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83085e;
        C24445Q c24445q = this.f83086f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C25036m1 c25036m1 = c24445q.f82782i;
            if (c25036m1 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83081a = c25036m1;
            this.f83082b = l;
            this.f83083c = strM30568E0;
            this.f83085e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25347m = c25036m1;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83083c;
            Long l10 = this.f83082b;
            InterfaceC25347m interfaceC25347m2 = this.f83081a;
            C8541r.m11034b(obj);
            interfaceC25347m = interfaceC25347m2;
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83084d;
            String str4 = this.f83083c;
            Long l11 = this.f83082b;
            InterfaceC25347m interfaceC25347m3 = this.f83081a;
            C8541r.m11034b(obj);
            interfaceC25347m = interfaceC25347m3;
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f83088h);
            this.f83081a = null;
            this.f83082b = null;
            this.f83083c = null;
            this.f83084d = null;
            this.f83085e = 3;
            String str5 = str;
            InterfaceC25347m interfaceC25347m4 = interfaceC25347m;
            objMo31174a = interfaceC25347m4.mo31174a(l, str5, str2, (String) objMo30609f0, this.f83087g, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31174a = obj;
        }
        return (MediaApiSearchHintsResponse) objMo31174a;
        str2 = (String) objM30641w0;
        this.f83081a = interfaceC25347m;
        this.f83082b = l;
        this.f83083c = str;
        this.f83084d = str2;
        this.f83085e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f83088h);
            this.f83081a = null;
            this.f83082b = null;
            this.f83083c = null;
            this.f83084d = null;
            this.f83085e = 3;
            String str6 = str;
            InterfaceC25347m interfaceC25347m5 = interfaceC25347m;
            objMo31174a = interfaceC25347m5.mo31174a(l, str6, str2, (String) objMo30609f0, this.f83087g, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
