package p929w9;

import ai.C8541r;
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

/* JADX INFO: renamed from: w9.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEditorialEntities$2", m24904f = "MediaApiImpl.kt", m24905l = {C13449BR.widthPercent, 463, C13449BR.userName}, m24906m = "invokeSuspend")
public final class C24453T extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25342h f82917a;

    /* JADX INFO: renamed from: b */
    public Long f82918b;

    /* JADX INFO: renamed from: c */
    public String f82919c;

    /* JADX INFO: renamed from: d */
    public String f82920d;

    /* JADX INFO: renamed from: e */
    public int f82921e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f82922f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ List<String> f82923g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map<String, String> f82924h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24453T(C24445Q c24445q, List<String> list, Map<String, String> map, Continuation<? super C24453T> continuation) {
        super(1, continuation);
        this.f82922f = c24445q;
        this.f82923g = list;
        this.f82924h = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24453T(this.f82922f, this.f82923g, this.f82924h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24453T) create(continuation)).invokeSuspend(Unit.f64582a);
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
        Object objMo31107a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82921e;
        C24445Q c24445q = this.f82922f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24929D c24929d = c24445q.f82784k;
            if (c24929d == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82917a = c24929d;
            this.f82918b = l;
            this.f82919c = strM30568E0;
            this.f82921e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25342h = c24929d;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82919c;
            Long l10 = this.f82918b;
            InterfaceC25342h interfaceC25342h2 = this.f82917a;
            C8541r.m11034b(obj);
            interfaceC25342h = interfaceC25342h2;
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f82920d;
            String str4 = this.f82919c;
            Long l11 = this.f82918b;
            InterfaceC25342h interfaceC25342h3 = this.f82917a;
            C8541r.m11034b(obj);
            interfaceC25342h = interfaceC25342h3;
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f82924h);
            this.f82917a = null;
            this.f82918b = null;
            this.f82919c = null;
            this.f82920d = null;
            this.f82921e = 3;
            String str5 = str;
            InterfaceC25342h interfaceC25342h4 = interfaceC25342h;
            objMo31107a = interfaceC25342h4.mo31107a(l, str5, str2, (String) objMo30609f0, this.f82923g, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31107a = obj;
        }
        return (MediaApiResponse) objMo31107a;
        str2 = (String) objM30641w0;
        this.f82917a = interfaceC25342h;
        this.f82918b = l;
        this.f82919c = str;
        this.f82920d = str2;
        this.f82921e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f82924h);
            this.f82917a = null;
            this.f82918b = null;
            this.f82919c = null;
            this.f82920d = null;
            this.f82921e = 3;
            String str6 = str;
            InterfaceC25342h interfaceC25342h5 = interfaceC25342h;
            objMo31107a = interfaceC25342h5.mo31107a(l, str6, str2, (String) objMo30609f0, this.f82923g, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
