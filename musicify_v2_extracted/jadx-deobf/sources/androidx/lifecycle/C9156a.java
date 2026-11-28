package androidx.lifecycle;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.lifecycle.BlockRunner$cancel$1", m24904f = "CoroutineLiveData.kt", m24905l = {C13449BR.horizontalPadding}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9156a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f31986a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9160c<Object> f31987b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9156a(C9160c<Object> c9160c, Continuation<? super C9156a> continuation) {
        super(2, continuation);
        this.f31987b = c9160c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9156a(this.f31987b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9156a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f31986a;
        C9160c<Object> c9160c = this.f31987b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            long j10 = c9160c.f31996c;
            this.f31986a = 1;
            if (C4075S.m6178b(j10, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (!c9160c.f31994a.hasActiveObservers()) {
            C4059J0 c4059j0 = c9160c.f31999f;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            c9160c.f31999f = null;
        }
        return Unit.f64582a;
    }
}
