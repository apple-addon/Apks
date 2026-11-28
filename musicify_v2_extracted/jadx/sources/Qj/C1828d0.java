package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1828d0 implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g[] f16087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16088b;

    /* JADX INFO: renamed from: Qj.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", f = "Zip.kt", l = {BR.isTabletPortrait, BR.isTableTopPosture}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<InterfaceC1833h<Object>, Object[], Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f16090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object[] f16091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f16092d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation continuation, p308oi.r rVar) {
            super(3, continuation);
            this.f16092d = (p150gi.i) rVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.r] */
        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Object[] objArr, Continuation<? super Unit> continuation) {
            a aVar = new a(continuation, this.f16092d);
            aVar.f16090b = interfaceC1833h;
            aVar.f16091c = objArr;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L15;
         */
        /* JADX WARN: Type inference failed for: r3v1, types: [gi.i, oi.r] */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f16089a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L45
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                Qj.h r1 = r6.f16090b
                p020ai.r.b(r7)
                goto L39
            L1e:
                p020ai.r.b(r7)
                Qj.h r1 = r6.f16090b
                java.lang.Object[] r7 = r6.f16091c
                r4 = 0
                r4 = r7[r4]
                r5 = r7[r3]
                r7 = r7[r2]
                r6.f16090b = r1
                r6.f16089a = r3
                gi.i r3 = r6.f16092d
                java.lang.Object r7 = r3.invoke(r4, r5, r7, r6)
                if (r7 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r6.f16090b = r3
                r6.f16089a = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Qj.C1828d0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1828d0(InterfaceC1832g[] interfaceC1832gArr, p308oi.r rVar) {
        this.f16087a = interfaceC1832gArr;
        this.f16088b = (p150gi.i) rVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.r] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation continuation) {
        Object objA = Rj.n.a(interfaceC1833h, continuation, h0.f16116a, new a(null, this.f16088b), this.f16087a);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
