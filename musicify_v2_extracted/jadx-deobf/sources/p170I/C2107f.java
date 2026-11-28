package p170I;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p334Pj.InterfaceC4682h;
import p334Pj.InterfaceC4684j;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: I.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", m24904f = "AnimateAsState.kt", m24905l = {C13449BR.statusBarHeight}, m24906m = "invokeSuspend", m24907v = 1)
public final class C2107f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC4684j f6809a;

    /* JADX INFO: renamed from: b */
    public int f6810b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f6811c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4682h<Object> f6812d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2098c<Object, Object> f6813e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f6814f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25623t0 f6815g;

    /* JADX INFO: renamed from: I.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", m24904f = "AnimateAsState.kt", m24905l = {C13449BR.subtitleVisibility}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f6816a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f6817b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2098c<Object, Object> f6818c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f6819d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0 f6820e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, C2098c c2098c, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
            super(2, continuation);
            this.f6817b = obj;
            this.f6818c = c2098c;
            this.f6819d = interfaceC25623t0;
            this.f6820e = interfaceC25623t1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6817b, this.f6818c, this.f6819d, this.f6820e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f6816a;
            C2098c<Object, Object> c2098c = this.f6818c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (!C19981l.m26521c(this.f6817b, c2098c.f6784e.getValue())) {
                    C2126l0<Float> c2126l0 = C2110g.f6830a;
                    InterfaceC2125l interfaceC2125l = (InterfaceC2125l) this.f6819d.getValue();
                    this.f6816a = 1;
                    aVar = this;
                    if (C2098c.m3480c(this.f6818c, this.f6817b, interfaceC2125l, null, aVar, 12) == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            aVar = this;
            C2126l0<Float> c2126l1 = C2110g.f6830a;
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) aVar.f6820e.getValue();
            if (interfaceC21233l != null) {
                interfaceC21233l.invoke(c2098c.m3481d());
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2107f(InterfaceC4682h interfaceC4682h, C2098c c2098c, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
        super(2, continuation);
        this.f6812d = interfaceC4682h;
        this.f6813e = c2098c;
        this.f6814f = interfaceC25623t0;
        this.f6815g = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2107f c2107f = new C2107f(this.f6812d, this.f6813e, this.f6814f, this.f6815g, continuation);
        c2107f.f6811c = obj;
        return c2107f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2107f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0035
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r12.f6810b
            Pj.h<java.lang.Object> r2 = r12.f6812d
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            Pj.j r1 = r12.f6809a
            java.lang.Object r4 = r12.f6811c
            Nj.G r4 = (p292Nj.InterfaceC4052G) r4
            ai.C8541r.m11034b(r13)
            goto L36
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1d:
            ai.C8541r.m11034b(r13)
            java.lang.Object r13 = r12.f6811c
            Nj.G r13 = (p292Nj.InterfaceC4052G) r13
            Pj.j r1 = r2.iterator()
            r4 = r13
        L29:
            r12.f6811c = r4
            r12.f6809a = r1
            r12.f6810b = r3
            java.lang.Object r13 = r1.mo6969a(r12)
            if (r13 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L61
            java.lang.Object r13 = r1.next()
            java.lang.Object r5 = r2.mo6936B()
            java.lang.Object r5 = p334Pj.C4686l.m6973b(r5)
            if (r5 != 0) goto L4e
            r7 = r13
            goto L4f
        L4e:
            r7 = r5
        L4f:
            I.f$a r6 = new I.f$a
            z0.t0 r10 = r12.f6815g
            z0.t0 r9 = r12.f6814f
            I.c<java.lang.Object, java.lang.Object> r8 = r12.f6813e
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r13 = 3
            r5 = 0
            p292Nj.C4101g.m6221c(r4, r5, r5, r6, r13)
            goto L29
        L61:
            kotlin.Unit r12 = kotlin.Unit.f64582a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p170I.C2107f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
