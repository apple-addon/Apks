package p581cb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: cb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.screens.ProfileEditContentKt$ProfileEditContent$1$1", m24904f = "ProfileEditContent.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C10273v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<Boolean, Boolean, Unit> f37735a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f37736b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f37737c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10273v(InterfaceC21237p<? super Boolean, ? super Boolean, Unit> interfaceC21237p, String str, String str2, Continuation<? super C10273v> continuation) {
        super(2, continuation);
        this.f37735a = interfaceC21237p;
        this.f37736b = str;
        this.f37737c = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10273v(this.f37735a, this.f37736b, this.f37737c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10273v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f37735a.invoke(Boolean.valueOf(this.f37736b.length() > 0), Boolean.valueOf(this.f37737c.length() > 0));
        return Unit.f64582a;
    }
}
