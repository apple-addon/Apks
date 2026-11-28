package p929w9;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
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

/* JADX INFO: renamed from: w9.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSyllableLyrics$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {C13449BR.subtitle, C13449BR.subtitle2, C13449BR.subImageUrl}, m24906m = "invokeSuspend")
public final class C24537u1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public Map f83568a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25343i f83569b;

    /* JADX INFO: renamed from: c */
    public Long f83570c;

    /* JADX INFO: renamed from: d */
    public String f83571d;

    /* JADX INFO: renamed from: e */
    public String f83572e;

    /* JADX INFO: renamed from: f */
    public int f83573f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String[] f83574g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String[] f83575h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C24445Q f83576j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f83577k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24537u1(String[] strArr, String[] strArr2, C24445Q c24445q, String str, Continuation<? super C24537u1> continuation) {
        super(1, continuation);
        this.f83574g = strArr;
        this.f83575h = strArr2;
        this.f83576j = c24445q;
        this.f83577k = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24537u1(this.f83574g, this.f83575h, this.f83576j, this.f83577k, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24537u1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e3, code lost:
    
        if (r0 == r8) goto L34;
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
        Object objMo31140x;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83573f;
        C24445Q c24445q = this.f83576j;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String[] strArr = this.f83574g;
            if (strArr.length != 0) {
                linkedHashMap.put("l[lyrics]", C10075n.m14368b0(strArr, ",", null, null, null, 62));
            }
            String[] strArr2 = this.f83575h;
            if (strArr2 != null && strArr2.length != 0) {
                linkedHashMap.put(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "ttmlLocalizations");
                linkedHashMap.put("l[script]", C10075n.m14368b0(this.f83575h, ",", null, null, null, 62));
            }
            interfaceC25343i = c24445q.f82778e;
            if (interfaceC25343i == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f83568a = linkedHashMap;
            this.f83569b = interfaceC25343i;
            this.f83570c = l;
            this.f83571d = strM30568E0;
            this.f83573f = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                map = linkedHashMap;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f83571d;
            Long l10 = this.f83570c;
            interfaceC25343i = this.f83569b;
            map = this.f83568a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f83572e;
            String str4 = this.f83571d;
            Long l11 = this.f83570c;
            interfaceC25343i2 = this.f83569b;
            map2 = this.f83568a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            this.f83568a = null;
            this.f83569b = null;
            this.f83570c = null;
            this.f83571d = null;
            this.f83572e = null;
            this.f83573f = 3;
            String str5 = str;
            objMo31140x = interfaceC25343i2.mo31140x(l, str5, str2, (String) objMo30609f0, this.f83577k, map2, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31140x = obj;
        }
        return (MediaApiResponse) objMo31140x;
        str2 = (String) objM30641w0;
        this.f83568a = map;
        this.f83569b = interfaceC25343i;
        this.f83570c = l;
        this.f83571d = str;
        this.f83572e = str2;
        this.f83573f = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            interfaceC25343i2 = interfaceC25343i;
            map2 = map;
            this.f83568a = null;
            this.f83569b = null;
            this.f83570c = null;
            this.f83571d = null;
            this.f83572e = null;
            this.f83573f = 3;
            String str6 = str;
            objMo31140x = interfaceC25343i2.mo31140x(l, str6, str2, (String) objMo30609f0, this.f83577k, map2, this);
        }
        return enumC18475a;
    }
}
