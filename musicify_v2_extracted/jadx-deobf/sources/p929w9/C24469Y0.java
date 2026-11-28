package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p237L3.C3457p;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSearchByQuery$2", m24904f = "MediaApiImpl.kt", m24905l = {1110, 1110, 1110}, m24906m = "invokeSuspend")
public final class C24469Y0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C3457p f83045a;

    /* JADX INFO: renamed from: b */
    public Long f83046b;

    /* JADX INFO: renamed from: c */
    public String f83047c;

    /* JADX INFO: renamed from: d */
    public String f83048d;

    /* JADX INFO: renamed from: e */
    public int f83049e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83050f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ LinkedHashMap f83051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24469Y0(C24445Q c24445q, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f83050f = c24445q;
        this.f83051g = linkedHashMap;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24469Y0(this.f83050f, this.f83051g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24469Y0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0 == r7) goto L23;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Long l;
        Object objM30641w0;
        C3457p c3457p;
        String str;
        String str2;
        Object objMo30609f0;
        Object objM5388b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83049e;
        C24445Q c24445q = this.f83050f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C3457p c3457p2 = c24445q.f82781h;
            if (c3457p2 == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83045a = c3457p2;
            this.f83046b = l;
            this.f83047c = strM30568E0;
            this.f83049e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                c3457p = c3457p2;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83047c;
            Long l10 = this.f83046b;
            c3457p = this.f83045a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83048d;
            String str4 = this.f83047c;
            Long l11 = this.f83046b;
            c3457p = this.f83045a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            String str5 = (String) objMo30609f0;
            C18823r c18823r = C24445Q.f82773x;
            LinkedHashMap linkedHashMap = this.f83051g;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(linkedHashMap);
            this.f83045a = null;
            this.f83046b = null;
            this.f83047c = null;
            this.f83048d = null;
            this.f83049e = 3;
            String str6 = str;
            objM5388b = c3457p.m5388b(l, str6, str2, str5, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objM5388b = obj;
        }
        return (MediaApiResponse) objM5388b;
        str2 = (String) objM30641w0;
        this.f83045a = c3457p;
        this.f83046b = l;
        this.f83047c = str;
        this.f83048d = str2;
        this.f83049e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            String str7 = (String) objMo30609f0;
            C18823r c18823r2 = C24445Q.f82773x;
            LinkedHashMap linkedHashMap2 = this.f83051g;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(linkedHashMap2);
            this.f83045a = null;
            this.f83046b = null;
            this.f83047c = null;
            this.f83048d = null;
            this.f83049e = 3;
            String str8 = str;
            objM5388b = c3457p.m5388b(l, str8, str2, str7, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
