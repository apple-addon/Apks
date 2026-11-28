package androidx.lifecycle;

import ai.C8541r;
import android.annotation.SuppressLint;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9140J<T> implements InterfaceC9139I<T> {

    /* JADX INFO: renamed from: a */
    public final CoroutineLiveData<T> f31915a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f31916b;

    /* JADX INFO: renamed from: androidx.lifecycle.J$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", m24904f = "CoroutineLiveData.kt", m24905l = {100}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31917a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9140J<T> f31918b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ T f31919c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C9140J<T> c9140j, T t9, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31918b = c9140j;
            this.f31919c = t9;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f31918b, this.f31919c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31917a;
            C9140J<T> c9140j = this.f31918b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                CoroutineLiveData<T> coroutineLiveData = c9140j.f31915a;
                this.f31917a = 1;
                if (coroutineLiveData.clearSource$lifecycle_livedata(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c9140j.f31915a.setValue(this.f31919c);
            return Unit.f64582a;
        }
    }

    public C9140J(CoroutineLiveData<T> coroutineLiveData, InterfaceC18310e context) {
        C19981l.m26525g(context, "context");
        this.f31915a = coroutineLiveData;
        C7858c c7858c = C4087Y.f13770a;
        this.f31916b = context.plus(C6890q.f23247a.mo6852z0());
    }

    @Override // androidx.lifecycle.InterfaceC9139I
    @SuppressLint({"NullSafeMutableLiveData"})
    public final Object emit(T t9, Continuation<? super Unit> continuation) throws Throwable {
        Object objM6224f = C4101g.m6224f(this.f31916b, new a(this, t9, null), continuation);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }
}
