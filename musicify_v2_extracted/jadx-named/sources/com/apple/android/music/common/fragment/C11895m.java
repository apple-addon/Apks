package com.apple.android.music.common.fragment;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9191y;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.common.views.C12079G;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$2", m24904f = "MusicContentFragment.kt", m24905l = {1785, 1924}, m24906m = "invokeSuspend")
public final class C11895m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MusicContentFragment f42765b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MusicContentFragment.C11853c f42766c;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MusicContentFragment.C11853c f42767a;

        public a(MusicContentFragment.C11853c c11853c) {
            this.f42767a = c11853c;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            MusicContentFragment.C11853c.m16032i(this.f42767a);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11895m(MusicContentFragment musicContentFragment, MusicContentFragment.C11853c c11853c, Continuation<? super C11895m> continuation) {
        super(2, continuation);
        this.f42765b = musicContentFragment;
        this.f42766c = c11853c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11895m(this.f42765b, this.f42766c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11895m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (androidx.lifecycle.C9177k0.m12817a(r3, r4, r5, r6, r7, r9) == r0) goto L24;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42764a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f42764a = 1;
            obj = C12079G.m16149i(this.f42765b, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        AbstractC9187u lifecycle = ((InterfaceC9131C) obj).getLifecycle();
        AbstractC9187u.b bVar = AbstractC9187u.b.CREATED;
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
        boolean zMo6126o0 = abstractC4538eMo6852z0.mo6126o0(getContext());
        MusicContentFragment.C11853c c11853c = this.f42766c;
        if (zMo6126o0) {
            a aVar = new a(c11853c);
            this.f42764a = 2;
        } else {
            if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
                throw new C9191y(null);
            }
            if (lifecycle.mo12770b().compareTo(bVar) >= 0) {
                MusicContentFragment.C11853c.m16032i(c11853c);
                Unit unit = Unit.f64582a;
            } else {
                a aVar2 = new a(c11853c);
                this.f42764a = 2;
            }
        }
        return Unit.f64582a;
    }
}
