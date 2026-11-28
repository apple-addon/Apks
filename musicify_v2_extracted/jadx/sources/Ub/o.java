package Ub;

import I.C1231c;
import I.C1255o;
import I.M;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.effects.AnimatedTextEffectsKt$AnimatedTextShimmer$1$1", f = "AnimatedTextEffects.kt", l = {96, 99}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C7015c f22604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f22605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M f22606e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z10, C7015c c7015c, C1231c c1231c, M m10, Continuation continuation) {
        super(2, continuation);
        this.f22603b = z10;
        this.f22604c = c7015c;
        this.f22605d = c1231c;
        this.f22606e = m10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o(this.f22603b, this.f22604c, this.f22605d, this.f22606e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (I.C1231c.c(r11.f22605d, r6, r11.f22606e, null, r11, 12) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
    
        if (r11.f22605d.e(r11, r11) == r0) goto L17;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f22602a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r12)
            goto L73
        L10:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L18:
            p020ai.r.b(r12)
            goto L75
        L1c:
            p020ai.r.b(r12)
            boolean r12 = r11.f22603b
            z1.c r1 = r11.f22604c
            java.lang.String r4 = "ShimmerAnimation"
            if (r12 == 0) goto L50
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "Starting text shimmer animation - text "
            r12.<init>(r2)
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r12)
            java.lang.Float r6 = new java.lang.Float
            r12 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r12)
            r11.f22602a = r3
            r8 = 0
            r10 = 12
            I.c<java.lang.Float, I.o> r5 = r11.f22605d
            I.M r7 = r11.f22606e
            r9 = r11
            java.lang.Object r11 = I.C1231c.c(r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L75
            goto L72
        L50:
            r9 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Stopping text shimmer animation - text "
            r11.<init>(r12)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r11)
            java.lang.Float r11 = new java.lang.Float
            r12 = 0
            r11.<init>(r12)
            r9.f22602a = r2
            I.c<java.lang.Float, I.o> r12 = r9.f22605d
            java.lang.Object r11 = r12.e(r11, r9)
            if (r11 != r0) goto L73
        L72:
            return r0
        L73:
            kotlin.Unit r11 = kotlin.Unit.f62964a
        L75:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Ub.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
