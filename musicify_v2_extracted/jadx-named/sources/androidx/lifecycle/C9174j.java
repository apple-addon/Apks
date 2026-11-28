package androidx.lifecycle;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4090a0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9174j implements InterfaceC4090a0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC9138H<?> f32032a;

    /* JADX INFO: renamed from: b */
    public final CoroutineLiveData f32033b;

    /* JADX INFO: renamed from: c */
    public boolean f32034c;

    /* JADX INFO: renamed from: androidx.lifecycle.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.lifecycle.EmittedSource$dispose$1", m24904f = "CoroutineLiveData.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C9174j.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C9174j c9174j = C9174j.this;
            if (!c9174j.f32034c) {
                c9174j.f32033b.removeSource(c9174j.f32032a);
                c9174j.f32034c = true;
            }
            return Unit.f64582a;
        }
    }

    public C9174j(AbstractC9138H source, CoroutineLiveData coroutineLiveData) {
        C19981l.m26525g(source, "source");
        this.f32032a = source;
        this.f32033b = coroutineLiveData;
    }

    @Override // p292Nj.InterfaceC4090a0
    public final void dispose() {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(C6890q.f23247a.mo6852z0()), null, null, new a(null), 3);
    }
}
