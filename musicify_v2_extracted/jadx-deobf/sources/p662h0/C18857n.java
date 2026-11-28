package p662h0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p682i0.InterfaceC19037i;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: h0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", m24904f = "TextContextMenuToolbarHandlerModifier.kt", m24905l = {C13449BR.isAddMusicMode, C13449BR.isAvailable, C13449BR.isButtonEnabled, C13449BR.isButtonEnabled}, m24906m = "invokeSuspend", m24907v = 1)
public final class C18857n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Throwable f60554a;

    /* JADX INFO: renamed from: b */
    public int f60555b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18858o f60556c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC19037i f60557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18857n(C18858o c18858o, InterfaceC19037i interfaceC19037i, Continuation<? super C18857n> continuation) {
        super(2, continuation);
        this.f60556c = c18858o;
        this.f60557d = interfaceC19037i;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18857n(this.f60556c, this.f60557d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C18857n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        if (r8.invoke(r7) == r0) goto L37;
     */
    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.l] */
    /* JADX WARN: Type inference failed for: r8v3, types: [gi.i, oi.l] */
    /* JADX WARN: Type inference failed for: r8v7, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        ?? r10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f60555b;
        C18858o c18858o = this.f60556c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ?? r11 = c18858o.f60559T;
                if (r11 != 0) {
                    this.f60555b = 1;
                    if (r11.invoke(this) == enumC18475a) {
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
                r10 = c18858o.f60560U;
                if (r10 != 0) {
                    this.f60555b = 3;
                }
            } else {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = this.f60554a;
                    C8541r.m11034b(obj);
                    throw th2;
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            InterfaceC19037i interfaceC19037i = this.f60557d;
            this.f60555b = 2;
            if (interfaceC19037i.mo24728a(c18858o, this) != enumC18475a) {
                r10 = c18858o.f60560U;
                if (r10 != 0) {
                    this.f60555b = 3;
                }
                return Unit.f64582a;
            }
        } catch (Throwable th3) {
            ?? r12 = c18858o.f60560U;
            if (r12 == 0) {
                throw th3;
            }
            this.f60554a = th3;
            this.f60555b = 4;
            if (r12.invoke(this) != enumC18475a) {
                th2 = th3;
            }
            return enumC18475a;
        }
        return enumC18475a;
    }
}
