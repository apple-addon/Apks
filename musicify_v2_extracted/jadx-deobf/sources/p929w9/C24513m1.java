package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p950x9.C24996Z1;

/* JADX INFO: renamed from: w9.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialProfile$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {866, 866}, m24906m = "invokeSuspend")
public final class C24513m1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24996Z1 f83379a;

    /* JADX INFO: renamed from: b */
    public Long f83380b;

    /* JADX INFO: renamed from: c */
    public String f83381c;

    /* JADX INFO: renamed from: d */
    public int f83382d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83383e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f83384f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f83385g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f83386h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24513m1(C24445Q c24445q, String str, String str2, String str3, Continuation<? super C24513m1> continuation) {
        super(1, continuation);
        this.f83383e = c24445q;
        this.f83384f = str;
        this.f83385g = str2;
        this.f83386h = str3;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24513m1(this.f83383e, this.f83384f, this.f83385g, this.f83386h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24513m1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        if (r14 == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C24996Z1 c24996z1;
        String str;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83382d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f83381c;
                Long l10 = this.f83380b;
                c24996z1 = this.f83379a;
                C8541r.m11034b(obj);
                str = str2;
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (MediaApiResponse) obj;
        }
        C8541r.m11034b(obj);
        C24445Q c24445q = this.f83383e;
        c24996z1 = c24445q.f82785l;
        if (c24996z1 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f83379a = c24996z1;
        this.f83380b = l11;
        this.f83381c = strM30568E0;
        this.f83382d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f83379a = null;
        this.f83380b = null;
        this.f83381c = null;
        this.f83382d = 2;
        obj = c24996z1.mo31155l(l, str, (String) obj, this.f83384f, this.f83385g, this.f83386h, this);
    }
}
