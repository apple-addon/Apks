package p927w7;

import ai.C8541r;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p418U.InterfaceC6526l;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w7.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$MainSheetView$reorderableLazyListState$1$1", m24904f = "PlaylistEditMainSheetView.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24322B extends AbstractC18781i implements InterfaceC21239r<InterfaceC4052G, InterfaceC6526l, InterfaceC6526l, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC6526l f82181a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC6526l f82182b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<Integer, Integer, Unit> f82183c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC18030a f82184d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<List<Integer>> f82185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C24322B(InterfaceC21237p<? super Integer, ? super Integer, Unit> interfaceC21237p, InterfaceC18030a interfaceC18030a, InterfaceC25623t0<List<Integer>> interfaceC25623t0, Continuation<? super C24322B> continuation) {
        super(4, continuation);
        this.f82183c = interfaceC21237p;
        this.f82184d = interfaceC18030a;
        this.f82185e = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC4052G interfaceC4052G, InterfaceC6526l interfaceC6526l, InterfaceC6526l interfaceC6526l2, Continuation<? super Unit> continuation) {
        C24322B c24322b = new C24322B(this.f82183c, this.f82184d, this.f82185e, continuation);
        c24322b.f82181a = interfaceC6526l;
        c24322b.f82182b = interfaceC6526l2;
        return c24322b.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC6526l interfaceC6526l = this.f82181a;
        InterfaceC6526l interfaceC6526l2 = this.f82182b;
        int index = interfaceC6526l.getIndex() - 1;
        int index2 = interfaceC6526l2.getIndex() - 1;
        InterfaceC25623t0<List<Integer>> interfaceC25623t0 = this.f82185e;
        ArrayList arrayListM14428O0 = C10083v.m14428O0(interfaceC25623t0.getValue());
        arrayListM14428O0.add(index2, arrayListM14428O0.remove(index));
        interfaceC25623t0.setValue(arrayListM14428O0);
        this.f82183c.invoke(new Integer(index), new Integer(index2));
        this.f82184d.mo24018a(27);
        return Unit.f64582a;
    }
}
