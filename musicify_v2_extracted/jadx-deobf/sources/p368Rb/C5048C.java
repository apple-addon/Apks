package p368Rb;

import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p304Oa.C4438o;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rb.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.UtilsKt$copyLibraryFilesToZip$2", m24904f = "Utils.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C5048C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f17183a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5048C(Context context, Continuation<? super C5048C> continuation) {
        super(2, continuation);
        this.f17183a = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5048C(this.f17183a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C5048C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        return C4438o.m6756g(this.f17183a);
    }
}
