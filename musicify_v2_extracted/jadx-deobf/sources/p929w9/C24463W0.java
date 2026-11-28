package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p096E8.C1036g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRoomById$3", m24904f = "MediaApiImpl.kt", m24905l = {1360, 1361, 1358}, m24906m = "invokeSuspend")
public final class C24463W0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C1036g f82997a;

    /* JADX INFO: renamed from: b */
    public String f82998b;

    /* JADX INFO: renamed from: c */
    public String f82999c;

    /* JADX INFO: renamed from: d */
    public int f83000d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83001e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f83002f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Map<String, String> f83003g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24463W0(String str, Map map, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f83001e = c24445q;
        this.f83002f = str;
        this.f83003g = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24463W0(this.f83002f, this.f83003g, continuation, this.f83001e);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24463W0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        if (r0 == r7) goto L24;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM30641w0;
        C1036g c1036g;
        String str;
        Object objMo30609f0;
        String str2;
        String str3;
        Object objM1756g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83000d;
        C24445Q c24445q = this.f83001e;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C1036g c1036g2 = c24445q.f82787n;
            if (c1036g2 == null) {
                return null;
            }
            String strM30568E0 = c24445q.m30568E0();
            this.f82997a = c1036g2;
            this.f82998b = strM30568E0;
            this.f83000d = 1;
            objM30641w0 = c24445q.m30641w0(this);
            if (objM30641w0 != enumC18475a) {
                c1036g = c1036g2;
                str = strM30568E0;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            str = this.f82998b;
            C1036g c1036g3 = this.f82997a;
            C8541r.m11034b(obj);
            c1036g = c1036g3;
            objM30641w0 = obj;
        } else if (i10 == 2) {
            str3 = this.f82999c;
            String str4 = this.f82998b;
            C1036g c1036g4 = this.f82997a;
            C8541r.m11034b(obj);
            c1036g = c1036g4;
            str2 = str4;
            objMo30609f0 = obj;
            this.f82997a = null;
            this.f82998b = null;
            this.f82999c = null;
            this.f83000d = 3;
            String str5 = str3;
            C1036g c1036g5 = c1036g;
            objM1756g = c1036g5.m1756g(str2, str5, (String) objMo30609f0, this.f83002f, this.f83003g, this);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            objM1756g = obj;
        }
        return (MediaApiResponse) objM1756g;
        String str6 = (String) objM30641w0;
        this.f82997a = c1036g;
        this.f82998b = str;
        this.f82999c = str6;
        this.f83000d = 2;
        objMo30609f0 = c24445q.mo30609f0(this);
        if (objMo30609f0 != enumC18475a) {
            str2 = str;
            str3 = str6;
            this.f82997a = null;
            this.f82998b = null;
            this.f82999c = null;
            this.f83000d = 3;
            String str7 = str3;
            C1036g c1036g6 = c1036g;
            objM1756g = c1036g6.m1756g(str2, str7, (String) objMo30609f0, this.f83002f, this.f83003g, this);
        }
        return enumC18475a;
    }
}
