package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p660gk.C18823r;
import p803oi.InterfaceC21233l;
import p950x9.C24996Z1;

/* JADX INFO: renamed from: w9.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMyProfile$apiCall$1", m24904f = "MediaApiImpl.kt", m24905l = {858, 858}, m24906m = "invokeSuspend")
public final class C24539v0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public C24996Z1 f83584a;

    /* JADX INFO: renamed from: b */
    public Long f83585b;

    /* JADX INFO: renamed from: c */
    public String f83586c;

    /* JADX INFO: renamed from: d */
    public int f83587d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83588e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24539v0(C24445Q c24445q, Continuation<? super C24539v0> continuation) {
        super(1, continuation);
        this.f83588e = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24539v0(this.f83588e, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C24539v0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
    
        if (r13 == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C24996Z1 c24996z1;
        String strM30568E0;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83587d;
        C24445Q c24445q = this.f83588e;
        if (i10 != 0) {
            if (i10 == 1) {
                strM30568E0 = this.f83586c;
                Long l10 = this.f83585b;
                c24996z1 = this.f83584a;
                C8541r.m11034b(obj);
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
        c24996z1 = c24445q.f82785l;
        if (c24996z1 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        strM30568E0 = c24445q.m30568E0();
        this.f83584a = c24996z1;
        this.f83585b = l11;
        this.f83586c = strM30568E0;
        this.f83587d = 1;
        Object objM30641w0 = c24445q.m30641w0(this);
        if (objM30641w0 != enumC18475a) {
            l = l11;
            obj = objM30641w0;
        }
        return enumC18475a;
        String str = strM30568E0;
        String str2 = (String) obj;
        C18823r c18823r = C24445Q.f82773x;
        c24445q.getClass();
        String languageTag = Locale.getDefault().toLanguageTag();
        C19981l.m26524f(languageTag, "access$getAccountDefaultLanguage(...)");
        this.f83584a = null;
        this.f83585b = null;
        this.f83586c = null;
        this.f83587d = 2;
        obj = c24996z1.mo31149f(l, str, str2, languageTag, this);
    }
}
