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
import p000A.C0001b;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$1", m24904f = "MusicContentFragment.kt", m24905l = {1774, 1924}, m24906m = "invokeSuspend")
public final class C11894l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MusicContentFragment f42760b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f42761c;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MusicContentFragment f42762a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f42763b;

        public a(MusicContentFragment musicContentFragment, boolean z10) {
            this.f42762a = musicContentFragment;
            this.f42763b = z10;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            MusicContentFragment.m16016j1(this.f42762a, C0001b.m7g() && this.f42763b);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11894l(MusicContentFragment musicContentFragment, boolean z10, Continuation<? super C11894l> continuation) {
        super(2, continuation);
        this.f42760b = musicContentFragment;
        this.f42761c = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11894l(this.f42760b, this.f42761c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11894l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (androidx.lifecycle.C9177k0.m12817a(r5, r6, r7, r8, r9, r11) == r0) goto L29;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42759a;
        MusicContentFragment musicContentFragment = this.f42760b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f42759a = 1;
            obj = C12079G.m16149i(musicContentFragment, this);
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
        boolean z10 = this.f42761c;
        if (zMo6126o0) {
            a aVar = new a(musicContentFragment, z10);
            this.f42759a = 2;
        } else {
            if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
                throw new C9191y(null);
            }
            if (lifecycle.mo12770b().compareTo(bVar) >= 0) {
                MusicContentFragment.m16016j1(musicContentFragment, C0001b.m7g() && z10);
                Unit unit = Unit.f64582a;
            } else {
                a aVar2 = new a(musicContentFragment, z10);
                this.f42759a = 2;
            }
        }
        return Unit.f64582a;
    }
}
