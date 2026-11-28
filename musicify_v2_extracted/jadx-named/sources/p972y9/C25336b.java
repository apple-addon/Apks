package p972y9;

import ai.C8541r;
import com.apple.android.music.storeapi.bplist.C15329e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1711b;
import p292Nj.InterfaceC4052G;
import p796ob.C21172e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: y9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.retrofit.FootHillMInterceptor$sign$1", m24904f = "FootHillMInterceptor.kt", m24905l = {70}, m24906m = "invokeSuspend")
public final class C25336b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f86994a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f86995b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25336b(String str, Continuation<? super C25336b> continuation) {
        super(2, continuation);
        this.f86995b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25336b(this.f86995b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C25336b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f86994a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21172e c21172e = new C21172e(C0767v.m1394e().m26796h().f65953b);
            byte[] bytes = this.f86995b.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            this.f86994a = 1;
            obj = c21172e.m27873g(bytes, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            return new String(C15329e.m19205b(bArr), C1711b.f5563b);
        }
        return null;
    }
}
