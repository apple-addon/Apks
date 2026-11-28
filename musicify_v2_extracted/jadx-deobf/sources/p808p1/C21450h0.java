package p808p1;

import ai.C8531h;
import ai.C8541r;
import android.view.View;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p294O0.C4283l;
import p294O0.C4284m;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", m24904f = "PlatformTextInputModifierNode.kt", m24905l = {C13449BR.isProfileEditMode}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21450h0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC21419V0, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69604a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69605b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18781i f69606c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21453i0 f69607d;

    /* JADX INFO: renamed from: p1.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21419V0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21419V0 f69608a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21419V0 f69609b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AtomicReference<C4283l<Unit>> f69610c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C21453i0 f69611d;

        public a(InterfaceC21419V0 interfaceC21419V0, AtomicReference<C4283l<Unit>> atomicReference, C21453i0 c21453i0) {
            this.f69609b = interfaceC21419V0;
            this.f69610c = atomicReference;
            this.f69611d = c21453i0;
            this.f69608a = interfaceC21419V0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p808p1.InterfaceC21417U0
        /* JADX INFO: renamed from: a */
        public final EnumC18475a mo28154a(InterfaceC21408P0 interfaceC21408P0, AbstractC18775c abstractC18775c) {
            C21441e0 c21441e0;
            if (abstractC18775c instanceof C21441e0) {
                c21441e0 = (C21441e0) abstractC18775c;
                int i10 = c21441e0.f69590c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c21441e0.f69590c = i10 - Integer.MIN_VALUE;
                } else {
                    c21441e0 = new C21441e0(this, abstractC18775c);
                }
            } else {
                c21441e0 = new C21441e0(this, abstractC18775c);
            }
            Object obj = c21441e0.f69588a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c21441e0.f69590c;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C21447g0 c21447g0 = new C21447g0(this.f69611d, interfaceC21408P0, this.f69609b, null);
                c21441e0.f69590c = 1;
                if (C4054H.m6146e(new C4284m(C21444f0.f69593a, this.f69610c, c21447g0, null), c21441e0) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }

        @Override // p292Nj.InterfaceC4052G
        public final InterfaceC18310e getCoroutineContext() {
            return this.f69608a.getCoroutineContext();
        }

        @Override // p808p1.InterfaceC21417U0
        public final View getView() {
            return this.f69608a.getView();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21450h0(InterfaceC21237p<? super InterfaceC21419V0, ? super Continuation<?>, ? extends Object> interfaceC21237p, C21453i0 c21453i0, Continuation<? super C21450h0> continuation) {
        super(2, continuation);
        this.f69606c = (AbstractC18781i) interfaceC21237p;
        this.f69607d = c21453i0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21450h0 c21450h0 = new C21450h0(this.f69606c, this.f69607d, continuation);
        c21450h0.f69605b = obj;
        return c21450h0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC21419V0 interfaceC21419V0, Continuation<?> continuation) {
        return ((C21450h0) create(interfaceC21419V0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69604a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a((InterfaceC21419V0) this.f69605b, new AtomicReference(null), this.f69607d);
            this.f69604a = 1;
            if (this.f69606c.invoke(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
