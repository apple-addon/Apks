package androidx.paging;

import ai.C8541r;
import android.os.Build;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p355Qj.InterfaceC4866h;
import p402T4.InterfaceC6358z0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.paging.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PagingDataPresenter$collectFrom$2", m24904f = "PagingDataPresenter.kt", m24905l = {121}, m24906m = "invokeSuspend")
public final class C9307a0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f33182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9304Y<Object> f33183b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9302W<Object> f33184c;

    /* JADX INFO: renamed from: androidx.paging.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9304Y<T> f33185a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9302W<T> f33186b;

        public a(AbstractC9304Y<T> abstractC9304Y, C9302W<T> c9302w) {
            this.f33185a = abstractC9304Y;
            this.f33186b = c9302w;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            AbstractC9281C abstractC9281C = (AbstractC9281C) obj;
            if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                String message = "Collected " + abstractC9281C;
                C19981l.m26525g(message, "message");
            }
            AbstractC9304Y<T> abstractC9304Y = this.f33185a;
            Object objM6224f = C4101g.m6224f(abstractC9304Y.f33154a, new C9305Z(abstractC9281C, abstractC9304Y, this.f33186b, null), continuation);
            return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9307a0(AbstractC9304Y<Object> abstractC9304Y, C9302W<Object> c9302w, Continuation<? super C9307a0> continuation) {
        super(1, continuation);
        this.f33183b = abstractC9304Y;
        this.f33184c = c9302w;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C9307a0(this.f33183b, this.f33184c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C9307a0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f33182a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C9302W<Object> c9302w = this.f33184c;
            C9284F.c cVar = c9302w.f33135b;
            AbstractC9304Y<Object> abstractC9304Y = this.f33183b;
            InterfaceC6358z0 interfaceC6358z0 = abstractC9304Y.f33156c;
            abstractC9304Y.f33156c = cVar;
            if (interfaceC6358z0 instanceof AbstractC9304Y.b) {
                ((AbstractC9304Y.b) interfaceC6358z0).getClass();
            }
            a aVar = new a(abstractC9304Y, c9302w);
            this.f33182a = 1;
            if (c9302w.f33134a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
