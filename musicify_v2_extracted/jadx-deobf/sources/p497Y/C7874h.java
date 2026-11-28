package p497Y;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.C4245r;
import p293O.C4248s;
import p293O.C4260w;
import p419U0.C6544d;
import p786o1.AbstractC20995d0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p874t1.C23246b;
import p874t1.C23247c;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: Y.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2", m24904f = "BringIntoViewResponder.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7874h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super InterfaceC4124r0>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f26867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7875i f26868b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC20995d0 f26869c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23246b f26870d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7873g f26871e;

    /* JADX INFO: renamed from: Y.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1", m24904f = "BringIntoViewResponder.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f26872a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7875i f26873b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC20995d0 f26874c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C23246b f26875d;

        /* JADX INFO: renamed from: Y.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C26066a extends C19980k implements InterfaceC21222a<C6544d> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7875i f26876a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC20995d0 f26877b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C23246b f26878c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26066a(C7875i c7875i, AbstractC20995d0 abstractC20995d0, C23246b c23246b) {
                super(0, C19981l.a.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                this.f26876a = c7875i;
                this.f26877b = abstractC20995d0;
                this.f26878c = c23246b;
            }

            @Override // p803oi.InterfaceC21222a
            public final C6544d invoke() {
                return C7875i.m10318r2(this.f26876a, this.f26877b, this.f26878c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7875i c7875i, AbstractC20995d0 abstractC20995d0, C23246b c23246b, Continuation continuation) {
            super(2, continuation);
            this.f26873b = c7875i;
            this.f26874c = abstractC20995d0;
            this.f26875d = c23246b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26873b, this.f26874c, this.f26875d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM6244r;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f26872a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7875i c7875i = this.f26873b;
                C4260w c4260w = c7875i.f26882L;
                C26066a c26066a = new C26066a(c7875i, this.f26874c, this.f26875d);
                this.f26872a = 1;
                c4260w.getClass();
                C6544d c6544d = (C6544d) c26066a.invoke();
                if (c6544d == null || C4260w.m6422s2(c4260w, c6544d, 0L, 0L, 3)) {
                    objM6244r = Unit.f64582a;
                } else {
                    C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
                    c4111l.m6245s();
                    C4260w.a aVar = new C4260w.a(c26066a, c4111l);
                    C4248s c4248s = c4260w.f14462V;
                    c4248s.getClass();
                    C6544d c6544d2 = (C6544d) c26066a.invoke();
                    if (c6544d2 == null) {
                        c4111l.resumeWith(Unit.f64582a);
                    } else {
                        c4111l.m6247u(new C4245r(c4248s, 0, aVar));
                        C0212c<C4260w.a> c0212c = c4248s.f14411a;
                        C23535f c23535fM29866n = C23539j.m29866n(0, c0212c.f734c);
                        int i11 = c23535fM29866n.f78732a;
                        int i12 = c23535fM29866n.f78733b;
                        if (i11 > i12) {
                            c0212c.m402d(0, aVar);
                            break;
                        }
                        while (true) {
                            C6544d c6544d3 = (C6544d) c0212c.f732a[i12].f14466a.invoke();
                            if (c6544d3 != null) {
                                C6544d c6544dM8825g = c6544d2.m8825g(c6544d3);
                                if (!c6544dM8825g.equals(c6544d2)) {
                                    if (!c6544dM8825g.equals(c6544d3)) {
                                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                        int i13 = c0212c.f734c - 1;
                                        if (i13 <= i12) {
                                            while (true) {
                                                c0212c.f732a[i12].f14467b.mo6231q(cancellationException);
                                                if (i13 == i12) {
                                                    break;
                                                }
                                                i13++;
                                            }
                                        }
                                    }
                                } else {
                                    c0212c.m402d(i12 + 1, aVar);
                                    break;
                                }
                            }
                            if (i12 == i11) {
                                c0212c.m402d(0, aVar);
                                break;
                            }
                            i12--;
                        }
                        if (!c4260w.f14465Y) {
                            c4260w.m6424t2(0L);
                        }
                    }
                    objM6244r = c4111l.m6244r();
                    if (objM6244r != EnumC18475a.COROUTINE_SUSPENDED) {
                        objM6244r = Unit.f64582a;
                    }
                }
                if (objM6244r == enumC18475a) {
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

    /* JADX INFO: renamed from: Y.h$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2", m24904f = "BringIntoViewResponder.kt", m24905l = {C13449BR.imageUrls}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f26879a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7875i f26880b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C7873g f26881c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C7875i c7875i, C7873g c7873g, Continuation continuation) {
            super(2, continuation);
            this.f26880b = c7875i;
            this.f26881c = c7873g;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f26880b, this.f26881c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f26879a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f26879a = 1;
                if (C23247c.m29548a(this.f26880b, this.f26881c, this) == enumC18475a) {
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
    public C7874h(C7875i c7875i, AbstractC20995d0 abstractC20995d0, C23246b c23246b, C7873g c7873g, Continuation continuation) {
        super(2, continuation);
        this.f26868b = c7875i;
        this.f26869c = abstractC20995d0;
        this.f26870d = c23246b;
        this.f26871e = c7873g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C23246b c23246b = this.f26870d;
        C7873g c7873g = this.f26871e;
        C7874h c7874h = new C7874h(this.f26868b, this.f26869c, c23246b, c7873g, continuation);
        c7874h.f26867a = obj;
        return c7874h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super InterfaceC4124r0> continuation) {
        return ((C7874h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f26867a;
        AbstractC20995d0 abstractC20995d0 = this.f26869c;
        C23246b c23246b = this.f26870d;
        C7875i c7875i = this.f26868b;
        C4101g.m6221c(interfaceC4052G, null, null, new a(c7875i, abstractC20995d0, c23246b, null), 3);
        return C4101g.m6221c(interfaceC4052G, null, null, new b(c7875i, this.f26871e, null), 3);
    }
}
