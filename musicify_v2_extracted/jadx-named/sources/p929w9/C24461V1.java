package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p950x9.C24996Z1;

/* JADX INFO: renamed from: w9.V1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$updateSharedPlaylists$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {929, 929}, m24906m = "invokeSuspend")
public final class C24461V1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24996Z1 f82982a;

    /* JADX INFO: renamed from: b */
    public Long f82983b;

    /* JADX INFO: renamed from: c */
    public String f82984c;

    /* JADX INFO: renamed from: d */
    public int f82985d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f82986e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List<String> f82987f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24461V1(C24445Q c24445q, List<String> list, Continuation<? super C24461V1> continuation) {
        super(1, continuation);
        this.f82986e = c24445q;
        this.f82987f = list;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24461V1(this.f82986e, this.f82987f, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24461V1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r13 == r0) goto L18;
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
        int i10 = this.f82985d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f82984c;
                Long l10 = this.f82983b;
                c24996z1 = this.f82982a;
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
        C24445Q c24445q = this.f82986e;
        c24996z1 = c24445q.f82785l;
        if (c24996z1 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f82982a = c24996z1;
        this.f82983b = l11;
        this.f82984c = strM30568E0;
        this.f82985d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f82982a = null;
        this.f82983b = null;
        this.f82984c = null;
        this.f82985d = 2;
        obj = c24996z1.mo31157n(l, str, (String) obj, AppleHeaderName.ContentTypeApplicationJson, this.f82987f, this);
    }
}
