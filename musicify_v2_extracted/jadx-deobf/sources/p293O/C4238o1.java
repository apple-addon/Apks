package p293O;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p683i1.C19081x;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.isFollowButtonInactive}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4238o1 extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super C19081x>, Object> {

    /* JADX INFO: renamed from: a */
    public long f14335a;

    /* JADX INFO: renamed from: b */
    public int f14336b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14337c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19081x f14338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4238o1(C19081x c19081x, Continuation<? super C4238o1> continuation) {
        super(2, continuation);
        this.f14338d = c19081x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4238o1 c4238o1 = new C4238o1(this.f14338d, continuation);
        c4238o1.f14337c = obj;
        return c4238o1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super C19081x> continuation) {
        return ((C4238o1) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r7.f14336b
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f14335a
            java.lang.Object r1 = r7.f14337c
            i1.c r1 = (p683i1.InterfaceC19060c) r1
            ai.C8541r.m11034b(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            ai.C8541r.m11034b(r8)
            java.lang.Object r8 = r7.f14337c
            i1.c r8 = (p683i1.InterfaceC19060c) r8
            i1.x r1 = r7.f14338d
            p1.p1 r3 = r8.getViewConfiguration()
            r3.getClass()
            r3 = 40
            long r5 = r1.f61094b
            long r3 = r3 + r5
            r1 = r8
        L31:
            r7.f14337c = r1
            r7.f14335a = r3
            r7.f14336b = r2
            r8 = 0
            r5 = 3
            java.lang.Object r8 = p293O.C4235n1.m6397c(r1, r8, r7, r5)
            if (r8 != r0) goto L40
            return r0
        L40:
            i1.x r8 = (p683i1.C19081x) r8
            long r5 = r8.f61094b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L31
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4238o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
