package p469Wb;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p137G7.C1578f;
import p170I.C2098c;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2134o;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Wb.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2", m24904f = "SwipeActionsState.kt", m24905l = {C13449BR.tileTitle}, m24906m = "invokeSuspend")
public final class C7462y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f25309a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f25310b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7435A f25311c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f25312d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f25313e;

    /* JADX INFO: renamed from: Wb.y$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2$job$1", m24904f = "SwipeActionsState.kt", m24905l = {C13449BR.subtitleResId, C13449BR.symbolImageRes}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f25314a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7435A f25315b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f25316c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ float f25317d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7435A c7435a, float f10, float f11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25315b = c7435a;
            this.f25316c = f10;
            this.f25317d = f11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25315b, this.f25316c, this.f25317d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (p170I.C2098c.m3480c(r5, r6, r7, r8, r11, 4) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f25314a;
            C7435A c7435a = this.f25315b;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            C2098c<Float, C2134o> c2098c = c7435a.f25189l;
            Float f10 = new Float(c7435a.f25182e.mo31756a());
            this.f25314a = 1;
            if (c2098c.m3482e(f10, this) != enumC18475a) {
            }
            return enumC18475a;
            C2098c<Float, C2134o> c2098c2 = c7435a.f25189l;
            Float f11 = new Float(this.f25316c);
            C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, this.f25317d, null, 5);
            C1578f c1578f = new C1578f(c7435a, 1);
            this.f25314a = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7462y(C7435A c7435a, float f10, float f11, Continuation<? super C7462y> continuation) {
        super(2, continuation);
        this.f25311c = c7435a;
        this.f25312d = f10;
        this.f25313e = f11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C7462y c7462y = new C7462y(this.f25311c, this.f25312d, this.f25313e, continuation);
        c7462y.f25310b = obj;
        return c7462y;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7462y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC4124r0 interfaceC4124r0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25309a;
        C7435A c7435a = this.f25311c;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4124r0 = (InterfaceC4124r0) this.f25310b;
            try {
                C8541r.m11034b(obj);
                if (c7435a.f25190m == interfaceC4124r0) {
                    c7435a.f25190m = null;
                }
                if (interfaceC4124r0.mo6133e0()) {
                    throw new CancellationException("animateTo(): swipe animation interrupted");
                }
                return Unit.f64582a;
            } catch (Throwable th3) {
                th2 = th3;
                if (c7435a.f25190m == interfaceC4124r0) {
                    c7435a.f25190m = null;
                }
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        C4059J0 c4059j0M6221c = C4101g.m6221c((InterfaceC4052G) this.f25310b, null, null, new a(c7435a, this.f25312d, this.f25313e, null), 3);
        c7435a.f25190m = c4059j0M6221c;
        try {
            this.f25310b = c4059j0M6221c;
            this.f25309a = 1;
            if (c4059j0M6221c.mo6130L(this) == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4124r0 = c4059j0M6221c;
            if (c7435a.f25190m == interfaceC4124r0) {
                c7435a.f25190m = null;
            }
            if (interfaceC4124r0.mo6133e0()) {
                return Unit.f64582a;
            }
            throw new CancellationException("animateTo(): swipe animation interrupted");
        } catch (Throwable th4) {
            th2 = th4;
            interfaceC4124r0 = c4059j0M6221c;
            if (c7435a.f25190m == interfaceC4124r0) {
                c7435a.f25190m = null;
            }
            throw th2;
        }
    }
}
