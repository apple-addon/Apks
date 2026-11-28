package p402T4;

import ai.C8541r;
import com.apple.android.music.library3.librarypin.C13018p;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", m24904f = "PageFetcherSnapshot.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C6294M extends AbstractC18781i implements InterfaceC21238q<C6355y, C6355y, Continuation<? super C6355y>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C6355y f21133a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C6355y f21134b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC6285D f21135c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6294M(EnumC6285D enumC6285D, Continuation<? super C6294M> continuation) {
        super(3, continuation);
        this.f21135c = enumC6285D;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(C6355y c6355y, C6355y c6355y2, Continuation<? super C6355y> continuation) {
        C6294M c6294m = new C6294M(this.f21135c, continuation);
        c6294m.f21133a = c6355y;
        c6294m.f21134b = c6355y2;
        return c6294m.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        boolean zM16752o;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C6355y previous = this.f21133a;
        C6355y c6355y = this.f21134b;
        C19981l.m26525g(c6355y, "<this>");
        C19981l.m26525g(previous, "previous");
        EnumC6285D loadType = this.f21135c;
        C19981l.m26525g(loadType, "loadType");
        int i10 = c6355y.f21402a;
        int i11 = previous.f21402a;
        if (i10 > i11) {
            zM16752o = true;
        } else {
            zM16752o = i10 < i11 ? false : C13018p.m16752o(c6355y.f21403b, previous.f21403b, loadType);
        }
        return zM16752o ? c6355y : previous;
    }
}
