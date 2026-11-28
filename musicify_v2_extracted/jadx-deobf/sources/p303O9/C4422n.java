package p303O9;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.EditorialElement;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p282N8.C3932d;
import p292Nj.InterfaceC4052G;
import p368Rb.C5054I;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabScreenKt$shelves$1$3", m24904f = "NewTabScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C4422n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EditorialElement f15059a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<String> f15060b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f15061c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f15062d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3932d f15063e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4422n(EditorialElement editorialElement, C19964F<String> c19964f, String str, int i10, C3932d c3932d, Continuation<? super C4422n> continuation) {
        super(2, continuation);
        this.f15059a = editorialElement;
        this.f15060b = c19964f;
        this.f15061c = str;
        this.f15062d = i10;
        this.f15063e = c3932d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4422n(this.f15059a, this.f15060b, this.f15061c, this.f15062d, this.f15063e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4422n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C5054I.m7347c(this.f15061c, this.f15062d, "shelf", 0, null, this.f15059a.getTitle(), null, this.f15060b.f64587a, false, null, this.f15063e, null, null, 7000);
        return Unit.f64582a;
    }
}
