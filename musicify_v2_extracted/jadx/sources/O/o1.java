package O;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", l = {BR.isFollowButtonInactive}, m = "invokeSuspend", v = 1)
public final class o1 extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super p173i1.x>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f14158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p173i1.x f14159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p173i1.x xVar, Continuation<? super o1> continuation) {
        super(2, continuation);
        this.f14159d = xVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        o1 o1Var = new o1(this.f14159d, continuation);
        o1Var.f14158c = obj;
        return o1Var;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super p173i1.x> continuation) {
        return ((o1) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f14157b
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f14156a
            java.lang.Object r1 = r7.f14158c
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f14158c
            i1.c r8 = (p173i1.InterfaceC5046c) r8
            i1.x r1 = r7.f14159d
            p1.p1 r3 = r8.getViewConfiguration()
            r3.getClass()
            r3 = 40
            long r5 = r1.f59532b
            long r3 = r3 + r5
            r1 = r8
        L31:
            r7.f14158c = r1
            r7.f14156a = r3
            r7.f14157b = r2
            r8 = 0
            r5 = 3
            java.lang.Object r8 = O.n1.c(r1, r8, r7, r5)
            if (r8 != r0) goto L40
            return r0
        L40:
            i1.x r8 = (p173i1.x) r8
            long r5 = r8.f59532b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L31
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: O.o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
