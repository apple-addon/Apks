package p032Ba;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p437V.C6924Z;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ba.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.scaffold.AppBarAware$PrimaryAppBar$3$1", m24904f = "AppBarAware.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend")
public final class C0289L extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f1014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6924Z f1015b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FloatingElementsViewModel f1016c;

    /* JADX INFO: renamed from: Ba.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FloatingElementsViewModel f1017a;

        public a(FloatingElementsViewModel floatingElementsViewModel) {
            this.f1017a = floatingElementsViewModel;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            this.f1017a.setPageTitleVisible(((Number) obj).intValue() == 0);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0289L(C6924Z c6924z, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super C0289L> continuation) {
        super(2, continuation);
        this.f1015b = c6924z;
        this.f1016c = floatingElementsViewModel;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0289L(this.f1015b, this.f1016c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0289L) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f1014a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4877m0 c4877m0M1097l = C0558f.m1097l(new C0288K(this.f1015b, 0));
            a aVar = new a(this.f1016c);
            this.f1014a = 1;
            if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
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
