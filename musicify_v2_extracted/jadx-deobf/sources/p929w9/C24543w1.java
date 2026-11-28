package p929w9;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p950x9.C24966P0;

/* JADX INFO: renamed from: w9.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getTransferProgress$2", m24904f = "MediaApiImpl.kt", m24905l = {1387, 1384}, m24906m = "invokeSuspend")
public final class C24543w1 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MliProgress>, Object> {

    /* JADX INFO: renamed from: a */
    public C24966P0 f83616a;

    /* JADX INFO: renamed from: b */
    public Long f83617b;

    /* JADX INFO: renamed from: c */
    public String f83618c;

    /* JADX INFO: renamed from: d */
    public int f83619d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24445Q f83620e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f83621f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ LinkedHashMap f83622g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24543w1(C24445Q c24445q, String str, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f83620e = c24445q;
        this.f83621f = str;
        this.f83622g = linkedHashMap;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24543w1(this.f83620e, this.f83621f, this.f83622g, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super MliProgress> continuation) {
        return ((C24543w1) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r13 == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C24966P0 c24966p0;
        String str;
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83619d;
        if (i10 != 0) {
            if (i10 == 1) {
                String str2 = this.f83618c;
                Long l10 = this.f83617b;
                c24966p0 = this.f83616a;
                C8541r.m11034b(obj);
                str = str2;
                l = l10;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (MliProgress) obj;
        }
        C8541r.m11034b(obj);
        C24445Q c24445q = this.f83620e;
        c24966p0 = c24445q.f82778e;
        if (c24966p0 == null) {
            return null;
        }
        Long l11 = new Long(C24445Q.m30558v0());
        String strM30568E0 = c24445q.m30568E0();
        this.f83616a = c24966p0;
        this.f83617b = l11;
        this.f83618c = strM30568E0;
        this.f83619d = 1;
        obj = c24445q.m30641w0(this);
        if (obj != enumC18475a) {
            str = strM30568E0;
            l = l11;
        }
        return enumC18475a;
        this.f83616a = null;
        this.f83617b = null;
        this.f83618c = null;
        this.f83619d = 2;
        obj = c24966p0.mo31136t(l, str, (String) obj, this.f83621f, this.f83622g, this);
    }
}
