package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p950x9.C24996Z1;

/* JADX INFO: renamed from: w9.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$findRecommendedFriends$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {936, 936}, m24906m = "invokeSuspend")
public final class C24532t extends AbstractC18781i implements InterfaceC21233l<Continuation<? super SocialRecommendedFriendsApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24996Z1 f83523a;

    /* JADX INFO: renamed from: b */
    public Long f83524b;

    /* JADX INFO: renamed from: c */
    public String f83525c;

    /* JADX INFO: renamed from: d */
    public int f83526d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83527e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ byte[] f83528f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24532t(C24445Q c24445q, byte[] bArr, Continuation<? super C24532t> continuation) {
        super(1, continuation);
        this.f83527e = c24445q;
        this.f83528f = bArr;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24532t(this.f83527e, this.f83528f, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super SocialRecommendedFriendsApiResponse> continuation) {
        return ((C24532t) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r12 == r0) goto L18;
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
        int i10 = this.f83526d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f83525c;
                Long l10 = this.f83524b;
                c24996z1 = this.f83523a;
                C8541r.m11034b(obj);
                str = str2;
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (SocialRecommendedFriendsApiResponse) obj;
        }
        C8541r.m11034b(obj);
        C24445Q c24445q = this.f83527e;
        c24996z1 = c24445q.f82785l;
        if (c24996z1 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f83523a = c24996z1;
        this.f83524b = l11;
        this.f83525c = strM30568E0;
        this.f83526d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f83523a = null;
        this.f83524b = null;
        this.f83525c = null;
        this.f83526d = 2;
        obj = c24996z1.mo31154k(l, str, (String) obj, this.f83528f, this);
    }
}
