package p662h0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p419U0.C6543c;
import p682i0.InterfaceC19037i;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: h0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1", m24904f = "TextContextMenuGesturesModifier.kt", m24905l = {107, 108}, m24906m = "invokeSuspend", m24907v = 1)
public final class C18851h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f60545a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18850g f60546b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f60547c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC19037i f60548d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18850g.b f60549e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18851h(C18850g c18850g, long j10, InterfaceC19037i interfaceC19037i, C18850g.b bVar, Continuation<? super C18851h> continuation) {
        super(2, continuation);
        this.f60546b = c18850g;
        this.f60547c = j10;
        this.f60548d = interfaceC19037i;
        this.f60549e = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18851h(this.f60546b, this.f60547c, this.f60548d, this.f60549e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C18851h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r6.f60548d.mo24728a(r6.f60549e, r6) == r0) goto L17;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f60545a;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        InterfaceC21237p<? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p = this.f60546b.f60540Q;
        if (interfaceC21237p != null) {
            C6543c c6543c = new C6543c(this.f60547c);
            this.f60545a = 1;
            if (interfaceC21237p.invoke(c6543c, this) != enumC18475a) {
            }
        }
        return enumC18475a;
        this.f60545a = 2;
    }
}
