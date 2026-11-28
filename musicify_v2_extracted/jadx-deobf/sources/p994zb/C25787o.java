package p994zb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p152H1.C1878n;
import p803oi.InterfaceC21233l;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: zb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.UserProfileRequestKt$getUserProfileRequest$2", m24904f = "UserProfileRequest.kt", m24905l = {27}, m24906m = "invokeSuspend")
public final class C25787o extends AbstractC18781i implements InterfaceC21233l<Continuation<? super UserProfile>, Object> {

    /* JADX INFO: renamed from: a */
    public UserProfile.Companion f89282a;

    /* JADX INFO: renamed from: b */
    public int f89283b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f89284c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25787o(long j10, Continuation<? super C25787o> continuation) {
        super(1, continuation);
        this.f89284c = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C25787o(this.f89284c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super UserProfile> continuation) {
        return ((C25787o) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        UserProfile.Companion companion;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f89283b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            UserProfile.Companion companion2 = UserProfile.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicCommon/userProfile";
            aVar.m29624g("user", String.valueOf(this.f89284c));
            C23309b c23309bM29618a = aVar.m29618a();
            this.f89282a = companion2;
            this.f89283b = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, this);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f89282a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toUserProfile(c23313f);
    }
}
