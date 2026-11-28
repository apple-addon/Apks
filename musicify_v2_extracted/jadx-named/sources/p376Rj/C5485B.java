package p376Rj;

import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p093E5.C1001c;
import p355Qj.InterfaceC4866h;
import p436Uj.C6868C;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5485B<T> implements InterfaceC4866h<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f18696a;

    /* JADX INFO: renamed from: b */
    public final Object f18697b;

    /* JADX INFO: renamed from: c */
    public final a f18698c;

    /* JADX INFO: renamed from: Rj.B$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", m24904f = "ChannelFlow.kt", m24905l = {C13449BR.isButtonEnabled}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f18699a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f18700b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4866h<T> f18701c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18701c = interfaceC4866h;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f18701c, continuation);
            aVar.f18700b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create(obj, continuation)).invokeSuspend(Unit.f64582a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Rj.B$a for r3v4 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r3.f18699a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                ai.C8541r.m11034b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                ai.C8541r.m11034b(r4)
                java.lang.Object r4 = r3.f18700b
                r3.f18699a = r2
                Qj.h<T> r1 = r3.f18701c
                java.lang.Object r3 = r1.emit(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f64582a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: p376Rj.C5485B.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C5485B(InterfaceC4866h<? super T> interfaceC4866h, InterfaceC18310e interfaceC18310e) {
        this.f18696a = interfaceC18310e;
        this.f18697b = C6868C.m9238b(interfaceC18310e);
        this.f18698c = new a(interfaceC4866h, null);
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objM1722d = C1001c.m1722d(this.f18696a, t9, this.f18697b, this.f18698c, continuation);
        return objM1722d == EnumC18475a.COROUTINE_SUSPENDED ? objM1722d : Unit.f64582a;
    }
}
