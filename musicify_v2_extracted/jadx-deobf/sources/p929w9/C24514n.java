package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p950x9.C24996Z1;

/* JADX INFO: renamed from: w9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$createLightSocialProfile$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {819, 818}, m24906m = "invokeSuspend")
public final class C24514n extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24996Z1 f83387a;

    /* JADX INFO: renamed from: b */
    public Long f83388b;

    /* JADX INFO: renamed from: c */
    public String f83389c;

    /* JADX INFO: renamed from: d */
    public int f83390d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83391e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ HashMap f83392f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ LinkedHashMap f83393g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24514n(C24445Q c24445q, HashMap map, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f83391e = c24445q;
        this.f83392f = map;
        this.f83393g = linkedHashMap;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24514n(this.f83391e, this.f83392f, this.f83393g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24514n) create(continuation)).invokeSuspend(Unit.f64582a);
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
        int i10 = this.f83390d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f83389c;
                Long l10 = this.f83388b;
                c24996z1 = this.f83387a;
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
        C24445Q c24445q = this.f83391e;
        c24996z1 = c24445q.f82785l;
        if (c24996z1 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f83387a = c24996z1;
        this.f83388b = l11;
        this.f83389c = strM30568E0;
        this.f83390d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f83387a = null;
        this.f83388b = null;
        this.f83389c = null;
        this.f83390d = 2;
        obj = c24996z1.mo31151h(l, str, (String) obj, AppleHeaderName.ContentTypeApplicationJson, this.f83392f, this.f83393g, this);
    }
}
