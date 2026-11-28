package p483X5;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p729k6.InterfaceC19681a;
import p729k6.InterfaceC19682b;
import p775n6.C20758g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.RealImageLoader$execute$2", m24904f = "RealImageLoader.kt", m24905l = {C13449BR.explanation}, m24906m = "invokeSuspend")
public final class C7671j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC19103h>, Object> {

    /* JADX INFO: renamed from: a */
    public int f26161a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f26162b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19102g f26163c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7675n f26164d;

    /* JADX INFO: renamed from: X5.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "coil.RealImageLoader$execute$2$job$1", m24904f = "RealImageLoader.kt", m24905l = {129}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC19103h>, Object> {

        /* JADX INFO: renamed from: a */
        public int f26165a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7675n f26166b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19102g f26167c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7675n c7675n, C19102g c19102g, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f26166b = c7675n;
            this.f26167c = c19102g;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26166b, this.f26167c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC19103h> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f26165a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f26165a = 1;
            Object objM10208c = C7675n.m10208c(this.f26166b, this.f26167c, 1, this);
            return objM10208c == enumC18475a ? enumC18475a : objM10208c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7671j(C7675n c7675n, C19102g c19102g, Continuation continuation) {
        super(2, continuation);
        this.f26163c = c19102g;
        this.f26164d = c7675n;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C7671j c7671j = new C7671j(this.f26164d, this.f26163c, continuation);
        c7671j.f26162b = obj;
        return c7671j;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC19103h> continuation) {
        return ((C7671j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26161a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f26162b;
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
        C7675n c7675n = this.f26164d;
        C19102g c19102g = this.f26163c;
        C4068O c4068oM6219a = C4101g.m6219a(interfaceC4052G, abstractC4538eMo6852z0, null, new a(c7675n, c19102g, null), 2);
        InterfaceC19681a interfaceC19681a = c19102g.f61155c;
        if (interfaceC19681a instanceof InterfaceC19682b) {
            C20758g.m27351c(((InterfaceC19682b) interfaceC19681a).getView()).m25322a(c4068oM6219a);
        }
        this.f26161a = 1;
        Object objM6278O = c4068oM6219a.m6278O(this);
        return objM6278O == enumC18475a ? enumC18475a : objM6278O;
    }
}
