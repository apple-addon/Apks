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

/* JADX INFO: renamed from: w9.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getPlaylistCollaboratorsView$2", m24904f = "MediaApiImpl.kt", m24905l = {554, 555, 551}, m24906m = "invokeSuspend")
public final class C24401B0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public Map f82438a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25343i f82439b;

    /* JADX INFO: renamed from: c */
    public Long f82440c;

    /* JADX INFO: renamed from: d */
    public String f82441d;

    /* JADX INFO: renamed from: e */
    public String f82442e;

    /* JADX INFO: renamed from: f */
    public int f82443f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f82444g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82445h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f82446j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24401B0(boolean z10, C24445Q c24445q, String str, Continuation<? super C24401B0> continuation) {
        super(1, continuation);
        this.f82444g = z10;
        this.f82445h = c24445q;
        this.f82446j = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24401B0(this.f82444g, this.f82445h, this.f82446j, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24401B0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cc, code lost:
    
        if (r0 == r8) goto L28;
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
        Object objMo31141y;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82443f;
        C24445Q c24445q = this.f82445h;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("views", "collaborators");
            linkedHashMap.put("with", "lightProfiles");
            linkedHashMap.put("limit[collaborators]", "100");
            if (this.f82444g) {
                linkedHashMap.put(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "followState,isOnboarded");
            } else {
                linkedHashMap.put(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "isOnboarded");
            }
            interfaceC25343i = c24445q.f82778e;
            if (interfaceC25343i == null) {
                return null;
            }
            l = new Long(C24445Q.m30558v0());
            String strM30568E0 = c24445q.m30568E0();
            this.f82438a = linkedHashMap;
            this.f82439b = interfaceC25343i;
            this.f82440c = l;
            this.f82441d = strM30568E0;
            this.f82443f = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                map = linkedHashMap;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82441d;
            Long l10 = this.f82440c;
            interfaceC25343i = this.f82439b;
            map = this.f82438a;
            C8541r.m11034b(obj);
            l = l10;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            String str3 = this.f82442e;
            String str4 = this.f82441d;
            Long l11 = this.f82440c;
            interfaceC25343i2 = this.f82439b;
            map2 = this.f82438a;
            C8541r.m11034b(obj);
            l = l11;
            str2 = str3;
            str = str4;
            objMo30609f0 = obj;
            this.f82438a = null;
            this.f82439b = null;
            this.f82440c = null;
            this.f82441d = null;
            this.f82442e = null;
            this.f82443f = 3;
            String str5 = str;
            objMo31141y = interfaceC25343i2.mo31141y(l, str5, str2, (String) objMo30609f0, this.f82446j, map2, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objMo31141y = obj;
        }
        return (MediaApiResponse) objMo31141y;
        str2 = (String) objM30641w0;
        this.f82438a = map;
        this.f82439b = interfaceC25343i;
        this.f82440c = l;
        this.f82441d = str;
        this.f82442e = str2;
        this.f82443f = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            interfaceC25343i2 = interfaceC25343i;
            map2 = map;
            this.f82438a = null;
            this.f82439b = null;
            this.f82440c = null;
            this.f82441d = null;
            this.f82442e = null;
            this.f82443f = 3;
            String str6 = str;
            objMo31141y = interfaceC25343i2.mo31141y(l, str6, str2, (String) objMo30609f0, this.f82446j, map2, this);
        }
        return enumC18475a;
    }
}
