package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p972y9.InterfaceC25343i;

/* JADX INFO: renamed from: w9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$canUserJoinPlaylist$2", m24904f = "MediaApiImpl.kt", m24905l = {529, 530, 526}, m24906m = "invokeSuspend")
public final class C24496h extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public Map f83240a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25343i f83241b;

    /* JADX INFO: renamed from: c */
    public Long f83242c;

    /* JADX INFO: renamed from: d */
    public String f83243d;

    /* JADX INFO: renamed from: e */
    public String f83244e;

    /* JADX INFO: renamed from: f */
    public int f83245f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83246g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f83247h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f83248j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24496h(String str, C24445Q c24445q, String str2, Continuation<? super C24496h> continuation) {
        super(1, continuation);
        this.f83246g = str;
        this.f83247h = c24445q;
        this.f83248j = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24496h(this.f83246g, this.f83247h, this.f83248j, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24496h) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b3, code lost:
    
        if (r0 == r8) goto L24;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC25343i interfaceC25343i;
        Long l;
        Object objM30641w0;
        Map map;
        String str;
        String str2;
        Object objMo30609f0;
        InterfaceC25343i interfaceC25343i2;
        Map map2;
        Object objMo31132p;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83245f;
        C24445Q c24445q = this.f83247h;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "joinedStatus");
            linkedHashMap.put("url", this.f83246g);
            interfaceC25343i = c24445q.f82778e;
            if (interfaceC25343i == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83240a = linkedHashMap;
            this.f83241b = interfaceC25343i;
            this.f83242c = l;
            this.f83243d = strM30568E0;
            this.f83245f = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                map = linkedHashMap;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83243d;
            Long l10 = this.f83242c;
            interfaceC25343i = this.f83241b;
            map = this.f83240a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83244e;
            String str4 = this.f83243d;
            Long l11 = this.f83242c;
            interfaceC25343i2 = this.f83241b;
            map2 = this.f83240a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            this.f83240a = null;
            this.f83241b = null;
            this.f83242c = null;
            this.f83243d = null;
            this.f83244e = null;
            this.f83245f = 3;
            String str5 = str;
            objMo31132p = interfaceC25343i2.mo31132p(l, str5, str2, (String) objMo30609f0, this.f83248j, map2, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31132p = obj;
        }
        return (MediaApiResponse) objMo31132p;
        str2 = (String) objM30641w0;
        this.f83240a = map;
        this.f83241b = interfaceC25343i;
        this.f83242c = l;
        this.f83243d = str;
        this.f83244e = str2;
        this.f83245f = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            interfaceC25343i2 = interfaceC25343i;
            map2 = map;
            this.f83240a = null;
            this.f83241b = null;
            this.f83242c = null;
            this.f83243d = null;
            this.f83244e = null;
            this.f83245f = 3;
            String str6 = str;
            objMo31132p = interfaceC25343i2.mo31132p(l, str6, str2, (String) objMo30609f0, this.f83248j, map2, this);
        }
        return enumC18475a;
    }
}
