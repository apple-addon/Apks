package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1830e0 implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g[] f16102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16103b;

    /* JADX INFO: renamed from: Qj.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", l = {BR.isTabletPortrait, BR.isTableTopPosture}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<InterfaceC1833h<Object>, Object[], Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f16105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object[] f16106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f16107d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation continuation, p308oi.s sVar) {
            super(3, continuation);
            this.f16107d = (p150gi.i) sVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.s] */
        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Object[] objArr, Continuation<? super Unit> continuation) {
            a aVar = new a(continuation, this.f16107d);
            aVar.f16105b = interfaceC1833h;
            aVar.f16106c = objArr;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r1.emit(r12, r10) == r0) goto L15;
         */
        /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.s] */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f16104a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r12)
                goto L4a
            L10:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L18:
                Qj.h r1 = r11.f16105b
                p020ai.r.b(r12)
                r10 = r11
                goto L3e
            L1f:
                p020ai.r.b(r12)
                Qj.h r1 = r11.f16105b
                java.lang.Object[] r12 = r11.f16106c
                r4 = 0
                r6 = r12[r4]
                r7 = r12[r3]
                r8 = r12[r2]
                r4 = 3
                r9 = r12[r4]
                r11.f16105b = r1
                r11.f16104a = r3
                gi.i r5 = r11.f16107d
                r10 = r11
                java.lang.Object r12 = r5.k(r6, r7, r8, r9, r10)
                if (r12 != r0) goto L3e
                goto L49
            L3e:
                r11 = 0
                r10.f16105b = r11
                r10.f16104a = r2
                java.lang.Object r11 = r1.emit(r12, r10)
                if (r11 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: Qj.C1830e0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1830e0(InterfaceC1832g[] interfaceC1832gArr, p308oi.s sVar) {
        this.f16102a = interfaceC1832gArr;
        this.f16103b = (p150gi.i) sVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.s] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation continuation) {
        Object objA = Rj.n.a(interfaceC1833h, continuation, h0.f16116a, new a(null, this.f16103b), this.f16102a);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
