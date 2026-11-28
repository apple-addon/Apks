package p929w9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2124k1;
import p732k9.C19860a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAccessToken$2", m24904f = "MediaApiImpl.kt", m24905l = {1523}, m24906m = "invokeSuspend")
public final class C24400B extends AbstractC18781i implements InterfaceC21233l<Continuation<? super C19860a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f82434a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24445Q f82435b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<String, String> f82436c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f82437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24400B(String str, Map map, Continuation continuation, C24445Q c24445q) {
        super(1, continuation);
        this.f82435b = c24445q;
        this.f82436c = map;
        this.f82437d = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24400B(this.f82437d, this.f82436c, continuation, this.f82435b);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super C19860a> continuation) {
        return ((C24400B) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f82434a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2124k1 c2124k1 = this.f82435b.f82788o;
            if (c2124k1 == null) {
                return null;
            }
            this.f82434a = 1;
            obj = c2124k1.m3500a(this, this.f82437d, this.f82436c);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return (C19860a) obj;
    }
}
