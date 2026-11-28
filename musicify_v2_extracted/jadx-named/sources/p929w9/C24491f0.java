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

/* JADX INFO: renamed from: w9.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEntity$5", m24904f = "MediaApiImpl.kt", m24905l = {C13449BR.shareCount, C13449BR.sharedPlaylist, C13449BR.seekBarHorizontalPadding}, m24906m = "invokeSuspend")
public final class C24491f0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25342h f83195a;

    /* JADX INFO: renamed from: b */
    public Long f83196b;

    /* JADX INFO: renamed from: c */
    public String f83197c;

    /* JADX INFO: renamed from: d */
    public String f83198d;

    /* JADX INFO: renamed from: e */
    public int f83199e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24445Q f83200f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83201g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f83202h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f83203j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Map<String, String> f83204k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24491f0(C24445Q c24445q, String str, String str2, String str3, Map<String, String> map, Continuation<? super C24491f0> continuation) {
        super(1, continuation);
        this.f83200f = c24445q;
        this.f83201g = str;
        this.f83202h = str2;
        this.f83203j = str3;
        this.f83204k = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24491f0(this.f83200f, this.f83201g, this.f83202h, this.f83203j, this.f83204k, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24491f0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r0 == r10) goto L23;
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
        Object objMo31110d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83199e;
        C24445Q c24445q = this.f83200f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24929D c24929d = c24445q.f82784k;
            if (c24929d == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83195a = c24929d;
            this.f83196b = l;
            this.f83197c = strM30568E0;
            this.f83199e = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                interfaceC25342h = c24929d;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83197c;
            Long l10 = this.f83196b;
            interfaceC25342h = this.f83195a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83198d;
            String str4 = this.f83197c;
            Long l11 = this.f83196b;
            interfaceC25342h = this.f83195a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            String str5 = (String) objMo30609f0;
            C18823r c18823r = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q0 = C24445Q.m30557q0(this.f83204k);
            this.f83195a = null;
            this.f83196b = null;
            this.f83197c = null;
            this.f83198d = null;
            this.f83199e = 3;
            String str6 = str;
            objMo31110d = interfaceC25342h.mo31110d(l, str6, str2, str5, this.f83201g, this.f83202h, this.f83203j, linkedHashMapM30557q0, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31110d = obj;
        }
        return (MediaApiResponse) objMo31110d;
        str2 = (String) objM30641w0;
        this.f83195a = interfaceC25342h;
        this.f83196b = l;
        this.f83197c = str;
        this.f83198d = str2;
        this.f83199e = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            String str7 = (String) objMo30609f0;
            C18823r c18823r2 = C24445Q.f82773x;
            c24445q.getClass();
            LinkedHashMap linkedHashMapM30557q1 = C24445Q.m30557q0(this.f83204k);
            this.f83195a = null;
            this.f83196b = null;
            this.f83197c = null;
            this.f83198d = null;
            this.f83199e = 3;
            String str8 = str;
            objMo31110d = interfaceC25342h.mo31110d(l, str8, str2, str7, this.f83201g, this.f83202h, this.f83203j, linkedHashMapM30557q1, this);
        }
        return enumC18475a;
    }
}
