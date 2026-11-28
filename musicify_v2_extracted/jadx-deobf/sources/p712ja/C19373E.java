package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadLocationBlocking$1", m24904f = "DownloadPreferencesManager.kt", m24905l = {129}, m24906m = "invokeSuspend")
public final class C19373E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61988a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f61989b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19373E(String str, Continuation<? super C19373E> continuation) {
        super(2, continuation);
        this.f61989b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19373E(this.f61989b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19373E) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61988a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19383J c19383j = C19383J.f62054a;
            this.f61988a = 1;
            String str = this.f61989b;
            c19383j.getClass();
            if (C19383J.m25693i(str, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
