package androidx.paging;

import ai.C8541r;
import ai.InterfaceC8529f;
import android.os.Build;
import android.util.Log;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import p292Nj.C4130u0;
import p355Qj.C4853a0;
import p355Qj.C4855b0;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p402T4.C6312c0;
import p402T4.C6336o0;
import p402T4.C6339q;
import p402T4.C6349v;
import p402T4.C6351w;
import p402T4.EnumC6324i0;
import p402T4.InterfaceC6338p0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: androidx.paging.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcher$flow$1", m24904f = "PageFetcher.kt", m24905l = {C13449BR.explanation}, m24906m = "invokeSuspend")
public final class C9285G extends AbstractC18781i implements InterfaceC21237p<InterfaceC6338p0<C9302W<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f32994a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f32995b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9284F<Object, Object> f32996c;

    /* JADX INFO: renamed from: androidx.paging.G$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.PageFetcher$flow$1$1", m24904f = "PageFetcher.kt", m24905l = {63, 63}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f32997a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f32998b;

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f32998b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4866h interfaceC4866h;
            EnumC6324i0 enumC6324i0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f32997a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = (InterfaceC4866h) this.f32998b;
                    C8541r.m11034b(obj);
                    enumC6324i0 = (EnumC6324i0) obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f32998b;
            enumC6324i0 = null;
            Boolean boolValueOf = Boolean.valueOf(enumC6324i0 == EnumC6324i0.LAUNCH_INITIAL_REFRESH);
            this.f32998b = null;
            this.f32997a = 2;
            if (interfaceC4866h.emit(boolValueOf, this) == enumC18475a) {
                return enumC18475a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.G$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.PageFetcher$flow$1$2", m24904f = "PageFetcher.kt", m24905l = {73, 77}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21238q<C9284F.a<Object, Object>, Boolean, Continuation<? super C9284F.a<Object, Object>>, Object> {

        /* JADX INFO: renamed from: a */
        public AbstractC9309b0 f32999a;

        /* JADX INFO: renamed from: b */
        public int f33000b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ C9284F.a f33001c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C9284F<Object, Object> f33002d;

        /* JADX INFO: renamed from: androidx.paging.G$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a extends C19980k implements InterfaceC21222a<Unit> {
            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                C9284F c9284f = (C9284F) this.receiver;
                c9284f.f32985c.m1758c(Boolean.TRUE);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C9284F c9284f, Continuation continuation) {
            super(3, continuation);
            this.f33002d = c9284f;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(C9284F.a<Object, Object> aVar, Boolean bool, Continuation<? super C9284F.a<Object, Object>> continuation) {
            bool.booleanValue();
            b bVar = new b(this.f33002d, continuation);
            bVar.f33001c = aVar;
            return bVar.invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061  */
        /* JADX WARN: Code duplicated, block: B:40:0x0080  */
        /* JADX WARN: Code duplicated, block: B:41:0x0083  */
        /* JADX WARN: Code duplicated, block: B:43:0x0086  */
        /* JADX WARN: Code duplicated, block: B:47:0x008f  */
        /* JADX WARN: Code duplicated, block: B:49:0x0092  */
        /* JADX WARN: Code duplicated, block: B:52:0x0097  */
        /* JADX WARN: Code duplicated, block: B:53:0x009c  */
        /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C9284F.a aVar;
            Object objM13126a;
            AbstractC9309b0 abstractC9309b0;
            C9313d0 c9313d0;
            Object obj2;
            C9284F.a aVar2;
            AbstractC9309b0 abstractC9309b1;
            Collection collection;
            Collection collection2;
            C9313d0 c9313d1;
            Integer num;
            C9313d0 c9313d2;
            Object objMo1457b;
            Integer num2;
            C9313d0<Key, Value> c9313d3;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f33000b;
            C9284F<Object, Object> c9284f = this.f33002d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                aVar = this.f33001c;
                AbstractC9309b0 abstractC9309b2 = aVar != null ? aVar.f32988a.f33010b : null;
                this.f33001c = aVar;
                this.f33000b = 1;
                objM13126a = C9284F.m13126a(c9284f, abstractC9309b2, this);
                if (objM13126a != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                aVar = this.f33001c;
                C8541r.m11034b(obj);
                objM13126a = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC9309b0 abstractC9309b3 = this.f32999a;
                aVar2 = this.f33001c;
                C8541r.m11034b(obj);
                abstractC9309b0 = abstractC9309b3;
                obj2 = obj;
            }
            c9313d0 = (C9313d0) obj2;
            aVar = aVar2;
            abstractC9309b1 = abstractC9309b0;
            if (c9313d0 != null) {
                collection = c9313d0.f33203a;
            } else {
                collection = null;
            }
            collection2 = collection;
            if ((collection2 != null || collection2.isEmpty()) && aVar != null && (c9313d1 = aVar.f32989b) != null && (!c9313d1.f33203a.isEmpty())) {
            }
            if (c9313d0 != null) {
                num = c9313d0.f33204b;
            } else {
                num = null;
            }
            if (num == null) {
                if (aVar != null || (c9313d3 = aVar.f32989b) == 0) {
                    num2 = null;
                } else {
                    num2 = c9313d3.f33204b;
                }
                if (num2 != null) {
                    c9313d0 = aVar.f32989b;
                }
            }
            c9313d2 = c9313d0;
            if (c9313d2 == null) {
                c9284f.getClass();
                objMo1457b = null;
            } else {
                objMo1457b = abstractC9309b1.mo1457b(c9313d2);
                if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                    String message = "Refresh key " + objMo1457b + " returned from PagingSource " + abstractC9309b1;
                    C19981l.m26525g(message, "message");
                }
            }
            if (aVar != null) {
                aVar.f32988a.f33017i.mo6132a(null);
            }
            if (aVar != null) {
                aVar.f32990c.mo6132a(null);
            }
            return new C9284F.a(new C9286H(objMo1457b, abstractC9309b1, c9284f.f32984b, (C6339q) c9284f.f32986d.f3292b, c9313d2, new a(0, c9284f, C9284F.class, "refresh", "refresh()V", 0)), c9313d2, C4130u0.m6259c());
            abstractC9309b0 = (AbstractC9309b0) objM13126a;
            if (aVar != null) {
                C9286H<Key, Value> c9286h = aVar.f32988a;
                this.f33001c = aVar;
                this.f32999a = abstractC9309b0;
                this.f33000b = 2;
                Object objM13133e = c9286h.m13133e(this);
                if (objM13133e != enumC18475a) {
                    obj2 = objM13133e;
                    aVar2 = aVar;
                    c9313d0 = (C9313d0) obj2;
                    aVar = aVar2;
                }
                return enumC18475a;
            }
            c9313d0 = null;
            abstractC9309b1 = abstractC9309b0;
            if (c9313d0 != null) {
                collection = c9313d0.f33203a;
            } else {
                collection = null;
            }
            collection2 = collection;
            c9313d0 = collection2 != null ? c9313d1 : c9313d1;
            if (c9313d0 != null) {
                num = c9313d0.f33204b;
            } else {
                num = null;
            }
            if (num == null) {
                if (aVar != null) {
                    num2 = null;
                } else {
                    num2 = null;
                }
                if (num2 != null) {
                    c9313d0 = aVar.f32989b;
                }
            }
            c9313d2 = c9313d0;
            if (c9313d2 == null) {
                c9284f.getClass();
                objMo1457b = null;
            } else {
                objMo1457b = abstractC9309b1.mo1457b(c9313d2);
                if (Build.ID != null) {
                    String message2 = "Refresh key " + objMo1457b + " returned from PagingSource " + abstractC9309b1;
                    C19981l.m26525g(message2, "message");
                }
            }
            if (aVar != null) {
                aVar.f32988a.f33017i.mo6132a(null);
            }
            if (aVar != null) {
                aVar.f32990c.mo6132a(null);
            }
            return new C9284F.a(new C9286H(objMo1457b, abstractC9309b1, c9284f.f32984b, (C6339q) c9284f.f32986d.f3292b, c9313d2, new a(0, c9284f, C9284F.class, "refresh", "refresh()V", 0)), c9313d2, C4130u0.m6259c());
        }
    }

    /* JADX INFO: renamed from: androidx.paging.G$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", m24904f = "PageFetcher.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<AbstractC9281C<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f33003a;

        public c() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(2, continuation);
            cVar.f33003a = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC9281C<Object> abstractC9281C, Continuation<? super Unit> continuation) {
            return ((c) create(abstractC9281C, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            AbstractC9281C abstractC9281C = (AbstractC9281C) this.f33003a;
            if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                String message = "Sent " + abstractC9281C;
                C19981l.m26525g(message, "message");
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.G$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d implements InterfaceC4866h, InterfaceC19977h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC6338p0<C9302W<Object>> f33004a;

        public d(InterfaceC6338p0<C9302W<Object>> interfaceC6338p0) {
            this.f33004a = interfaceC6338p0;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            Object objMo6942I = this.f33004a.mo6942I((C9302W) obj, continuation);
            return objMo6942I == EnumC18475a.COROUTINE_SUSPENDED ? objMo6942I : Unit.f64582a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC4866h) && (obj instanceof InterfaceC19977h)) {
                return getFunctionDelegate().equals(((InterfaceC19977h) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC19977h
        public final InterfaceC8529f<?> getFunctionDelegate() {
            return new C19980k(2, this.f33004a, InterfaceC6338p0.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: renamed from: androidx.paging.G$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", m24904f = "PageFetcher.kt", m24905l = {105}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super C9302W<Object>>, C9284F.a<Object, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f33005a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f33006b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f33007c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C9284F f33008d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C9284F c9284f, Continuation continuation) {
            super(3, continuation);
            this.f33008d = c9284f;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super C9302W<Object>> interfaceC4866h, C9284F.a<Object, Object> aVar, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f33008d, continuation);
            eVar.f33006b = interfaceC4866h;
            eVar.f33007c = aVar;
            return eVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f33005a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f33006b;
                C9284F.a aVar = (C9284F.a) this.f33007c;
                C9286H<Key, Value> c9286h = aVar.f32988a;
                C9284F c9284f = this.f33008d;
                c9284f.getClass();
                C9302W c9302w = new C9302W(new C4855b0(c9286h.f33018j, new c(2, null)), new C9284F.c(c9284f, c9284f.f32986d), new C9284F.b(aVar.f32988a), C6312c0.f21212a);
                this.f33005a = 1;
                if (interfaceC4866h.emit(c9302w, this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9285G(C9284F c9284f, Continuation continuation) {
        super(2, continuation);
        this.f32996c = c9284f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9285G c9285g = new C9285G(this.f32996c, continuation);
        c9285g.f32995b = obj;
        return c9285g;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC6338p0<C9302W<Object>> interfaceC6338p0, Continuation<? super Unit> continuation) {
        return ((C9285G) create(interfaceC6338p0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f32994a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC6338p0 interfaceC6338p0 = (InterfaceC6338p0) this.f32995b;
            C9284F<Object, Object> c9284f = this.f32996c;
            InterfaceC4864g interfaceC4864gM8641a = C6336o0.m8641a(new C6351w(new C4853a0(new C4877m0(new C6349v(new C4900y((C6339q) c9284f.f32985c.f3292b, new a(2, null)), new b(c9284f, null), null))), new e(c9284f, null), null));
            d dVar = new d(interfaceC6338p0);
            this.f32994a = 1;
            if (interfaceC4864gM8641a.collect(dVar, this) == enumC18475a) {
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
