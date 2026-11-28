package p477X;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p293O.C4219i0;
import p683i1.C19081x;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7545h implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7541d f25645a;

    /* JADX INFO: renamed from: X.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", m24904f = "LazyLayoutPager.kt", m24905l = {C13449BR.maskShapeAppearanceOverlayResource}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f25646a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC19043E f25647b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C7541d f25648c;

        /* JADX INFO: renamed from: X.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", m24904f = "LazyLayoutPager.kt", m24905l = {C13449BR.memoryUsageString, C13449BR.message}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26058a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public C19081x f25649a;

            /* JADX INFO: renamed from: b */
            public C19081x f25650b;

            /* JADX INFO: renamed from: c */
            public int f25651c;

            /* JADX INFO: renamed from: d */
            public /* synthetic */ Object f25652d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7541d f25653e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26058a(C7541d c7541d, Continuation continuation) {
                super(2, continuation);
                this.f25653e = c7541d;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26058a c26058a = new C26058a(this.f25653e, continuation);
                c26058a.f25652d = obj;
                return c26058a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
                return ((C26058a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0076  */
            /* JADX WARN: Code duplicated, block: B:23:0x0083 A[LOOP:0: B:19:0x0074->B:23:0x0083, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:27:0x0086 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:28:0x0055 A[EDGE_INSN: B:28:0x0055->B:14:0x0055 BREAK  A[LOOP:0: B:19:0x0074->B:23:0x0083], SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:18:0x0068). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // gi.AbstractC18773a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                    int r1 = r11.f25651c
                    r2 = 1
                    X.d r3 = r11.f25653e
                    r4 = 2
                    r5 = 0
                    if (r1 == 0) goto L2b
                    if (r1 == r2) goto L23
                    if (r1 != r4) goto L1b
                    i1.x r1 = r11.f25650b
                    i1.x r2 = r11.f25649a
                    java.lang.Object r6 = r11.f25652d
                    i1.c r6 = (p683i1.InterfaceC19060c) r6
                    ai.C8541r.m11034b(r12)
                    goto L68
                L1b:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L23:
                    java.lang.Object r1 = r11.f25652d
                    i1.c r1 = (p683i1.InterfaceC19060c) r1
                    ai.C8541r.m11034b(r12)
                    goto L40
                L2b:
                    ai.C8541r.m11034b(r12)
                    java.lang.Object r12 = r11.f25652d
                    r1 = r12
                    i1.c r1 = (p683i1.InterfaceC19060c) r1
                    i1.p r12 = p683i1.EnumC19073p.Initial
                    r11.f25652d = r1
                    r11.f25651c = r2
                    java.lang.Object r12 = p293O.C4235n1.m6396b(r1, r5, r12, r11)
                    if (r12 != r0) goto L40
                    goto L67
                L40:
                    i1.x r12 = (p683i1.C19081x) r12
                    r3.getClass()
                    U0.c r2 = new U0.c
                    r6 = 0
                    r2.<init>(r6)
                    z0.C0 r6 = r3.f25572c
                    r6.setValue(r2)
                    r2 = 0
                    r6 = r1
                    r1 = r2
                    r2 = r12
                L55:
                    if (r1 != 0) goto L90
                    i1.p r12 = p683i1.EnumC19073p.Initial
                    r11.f25652d = r6
                    r11.f25649a = r2
                    r11.f25650b = r1
                    r11.f25651c = r4
                    java.lang.Object r12 = r6.mo25269H1(r12, r11)
                    if (r12 != r0) goto L68
                L67:
                    return r0
                L68:
                    i1.o r12 = (p683i1.C19072o) r12
                    java.lang.Object r7 = r12.f61080a
                    r8 = r7
                    java.util.Collection r8 = (java.util.Collection) r8
                    int r8 = r8.size()
                    r9 = r5
                L74:
                    if (r9 >= r8) goto L86
                    java.lang.Object r10 = r7.get(r9)
                    i1.x r10 = (p683i1.C19081x) r10
                    boolean r10 = p306Oc.C4446c.m6768f(r10)
                    if (r10 != 0) goto L83
                    goto L55
                L83:
                    int r9 = r9 + 1
                    goto L74
                L86:
                    java.lang.Object r12 = r12.f61080a
                    java.lang.Object r12 = r12.get(r5)
                    r1 = r12
                    i1.x r1 = (p683i1.C19081x) r1
                    goto L55
                L90:
                    long r11 = r2.f61095c
                    long r0 = r1.f61095c
                    long r11 = p419U0.C6543c.m8815e(r0, r11)
                    r3.getClass()
                    U0.c r0 = new U0.c
                    r0.<init>(r11)
                    z0.C0 r11 = r3.f25572c
                    r11.setValue(r0)
                    kotlin.Unit r11 = kotlin.Unit.f64582a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: p477X.C7545h.a.C26058a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC19043E interfaceC19043E, C7541d c7541d, Continuation continuation) {
            super(2, continuation);
            this.f25647b = interfaceC19043E;
            this.f25648c = c7541d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25647b, this.f25648c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f25646a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26058a c26058a = new C26058a(this.f25648c, null);
                this.f25646a = 1;
                if (C4219i0.m6373b(this.f25647b, c26058a, this) == enumC18475a) {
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

    public C7545h(C7541d c7541d) {
        this.f25645a = c7541d;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new a(interfaceC19043E, this.f25645a, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }
}
