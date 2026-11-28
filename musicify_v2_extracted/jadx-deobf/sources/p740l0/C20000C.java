package p740l0;

import ai.C8531h;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: l0.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", m24904f = "CursorAnimationState.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20000C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f64625a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20002D f64626b;

    /* JADX INFO: renamed from: l0.C$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", m24904f = "CursorAnimationState.kt", m24905l = {72, 77, 79, 81}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64627a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4124r0 f64628b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20002D f64629c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4124r0 interfaceC4124r0, C20002D c20002d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64628b = interfaceC4124r0;
            this.f64629c = c20002d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64628b, this.f64629c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0063  */
        /* JADX WARN: Code duplicated, block: B:33:0x0064 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:8:0x0019, B:36:0x0072, B:30:0x005b, B:33:0x0064, B:14:0x0027, B:15:0x002b, B:28:0x0055, B:29:0x005a, B:23:0x0043, B:25:0x004c), top: B:40:0x000f }] */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
        
            if (p292Nj.C4075S.m6178b(500, r11) == r0) goto L35;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x006f -> B:36:0x0072). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64627a;
            C20002D c20002d = this.f64629c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4124r0 interfaceC4124r0 = this.f64628b;
                    if (interfaceC4124r0 != null) {
                        this.f64627a = 1;
                        if (C4130u0.m6263g(interfaceC4124r0, this) != enumC18475a) {
                        }
                    }
                    return enumC18475a;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        C8541r.m11034b(obj);
                        throw new C8531h();
                    }
                    if (i10 == 3) {
                        C8541r.m11034b(obj);
                        c20002d.f64645c.mo31896o(0.0f);
                        this.f64627a = 4;
                    } else {
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    c20002d.f64645c.mo31896o(1.0f);
                    this.f64627a = 3;
                    if (C4075S.m6178b(500L, this) == enumC18475a) {
                        c20002d.f64645c.mo31896o(0.0f);
                        this.f64627a = 4;
                    }
                    return enumC18475a;
                }
                C8541r.m11034b(obj);
                c20002d.f64645c.mo31896o(1.0f);
                if (!c20002d.f64643a) {
                    this.f64627a = 2;
                    if (C4075S.m6177a(this) == enumC18475a) {
                    }
                    throw new C8531h();
                }
                this.f64627a = 3;
                if (C4075S.m6178b(500L, this) == enumC18475a) {
                    c20002d.f64645c.mo31896o(0.0f);
                    this.f64627a = 4;
                }
                return enumC18475a;
            } catch (Throwable th2) {
                c20002d.f64645c.mo31896o(0.0f);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20000C(C20002D c20002d, Continuation<? super C20000C> continuation) {
        super(2, continuation);
        this.f64626b = c20002d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20000C c20000c = new C20000C(this.f64626b, continuation);
        c20000c.f64625a = obj;
        return c20000c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C20000C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f64625a;
        C20002D c20002d = this.f64626b;
        InterfaceC4124r0 andSet = c20002d.f64644b.getAndSet(null);
        AtomicReference<InterfaceC4124r0> atomicReference = c20002d.f64644b;
        C4059J0 c4059j0M6221c = C4101g.m6221c(interfaceC4052G, null, null, new a(andSet, c20002d, null), 3);
        while (!atomicReference.compareAndSet(null, c4059j0M6221c)) {
            if (atomicReference.get() != null) {
                z10 = false;
                return Boolean.valueOf(z10);
            }
        }
        z10 = true;
        return Boolean.valueOf(z10);
    }
}
