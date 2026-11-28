package p324P9;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.viewmodel.InterfaceC15619f;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4873k0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p436Uj.C6877d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: P9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4594f {

    /* JADX INFO: renamed from: a */
    public static final C4594f f15522a = new C4594f();

    /* JADX INFO: renamed from: b */
    public static final String f15523b = C4594f.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static final C4881o0 f15524c;

    /* JADX INFO: renamed from: d */
    public static final C6877d f15525d;

    /* JADX INFO: renamed from: e */
    public static final C4881o0 f15526e;

    /* JADX INFO: renamed from: f */
    public static final C4881o0 f15527f;

    /* JADX INFO: renamed from: g */
    public static final C4881o0 f15528g;

    /* JADX INFO: renamed from: h */
    public static final C4881o0 f15529h;

    /* JADX INFO: renamed from: i */
    public static final C4873k0 f15530i;

    /* JADX INFO: renamed from: j */
    public static final C4873k0 f15531j;

    /* JADX INFO: renamed from: k */
    public static final C4873k0 f15532k;

    /* JADX INFO: renamed from: l */
    public static final C4873k0 f15533l;

    /* JADX INFO: renamed from: P9.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.notifications.NotificationCenter$notify$1", m24904f = "NotificationCenter.kt", m24905l = {44, 49, 54, 59, 64}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f15534a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC15619f f15535b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC15619f interfaceC15619f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15535b = interfaceC15619f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15535b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
        
            return r0;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f15534a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC15619f interfaceC15619f = this.f15535b;
                if (interfaceC15619f instanceof C4593e) {
                    C4594f c4594f = C4594f.f15522a;
                    Objects.toString(((C4593e) interfaceC15619f).f15521a);
                    C4881o0 c4881o0 = C4594f.f15524c;
                    this.f15534a = 1;
                } else if (interfaceC15619f instanceof C4589a) {
                    C4594f c4594f2 = C4594f.f15522a;
                    Objects.toString(((C4589a) interfaceC15619f).f15516a);
                    C4881o0 c4881o1 = C4594f.f15527f;
                    this.f15534a = 2;
                } else if (interfaceC15619f instanceof C4592d) {
                    C4594f c4594f3 = C4594f.f15522a;
                    C4881o0 c4881o2 = C4594f.f15526e;
                    this.f15534a = 3;
                } else if (interfaceC15619f instanceof C4590b) {
                    C4594f c4594f4 = C4594f.f15522a;
                    C4881o0 c4881o3 = C4594f.f15528g;
                    this.f15534a = 4;
                } else if (interfaceC15619f instanceof C4591c) {
                    C4594f c4594f5 = C4594f.f15522a;
                    C4881o0 c4881o4 = C4594f.f15529h;
                    this.f15534a = 5;
                } else {
                    C4060K.m6151c(Log.w(C4594f.f15523b, "Ignoring unknown event " + interfaceC15619f));
                }
            } else {
                if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    static {
        C4881o0 c4881o0M7125b = C4885q0.m7125b(0, 0, null, 6);
        f15524c = c4881o0M7125b;
        f15525d = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), C4087Y.f13770a));
        C4881o0 c4881o0M7125b2 = C4885q0.m7125b(0, 0, null, 6);
        f15526e = c4881o0M7125b2;
        C4881o0 c4881o0M7125b3 = C4885q0.m7125b(0, 0, null, 6);
        f15527f = c4881o0M7125b3;
        f15528g = C4885q0.m7125b(0, 0, null, 6);
        C4881o0 c4881o0M7125b4 = C4885q0.m7125b(0, 0, null, 6);
        f15529h = c4881o0M7125b4;
        f15530i = C12947Q0.m16675e(c4881o0M7125b);
        f15531j = C12947Q0.m16675e(c4881o0M7125b3);
        f15532k = C12947Q0.m16675e(c4881o0M7125b2);
        f15533l = C12947Q0.m16675e(c4881o0M7125b4);
    }

    /* JADX INFO: renamed from: a */
    public static final void m6896a(InterfaceC15619f interfaceC15619f) {
        C4101g.m6221c(f15525d, null, null, new a(interfaceC15619f, null), 3);
    }

    /* JADX INFO: renamed from: b */
    public static final C4059J0 m6897b(InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l) {
        return C4101g.m6221c(interfaceC4052G, null, null, new C4595g(interfaceC21233l, null), 3);
    }
}
