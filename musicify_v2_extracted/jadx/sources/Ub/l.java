package Ub;

import Nj.G;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC6996r0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.effects.AnimatedTextEffectsKt$AnimatedTextReveal$1$1", f = "AnimatedTextEffects.kt", l = {BR.isMadeForYou}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ float f22580H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f22585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p308oi.a f22586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC6996r0 f22587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Iterator f22588h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f22590k;
    public final /* synthetic */ List<C7015c> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f22591x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f22592y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(boolean z10, List<C7015c> list, p308oi.a<Unit> aVar, InterfaceC6996r0 interfaceC6996r0, float f10, Continuation<? super l> continuation) {
        super(2, continuation);
        this.f22590k = z10;
        this.l = list;
        this.f22591x = aVar;
        this.f22592y = interfaceC6996r0;
        this.f22580H = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l(this.f22590k, this.l, this.f22591x, this.f22592y, this.f22580H, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0059 -> B:24:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0079 -> B:20:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f22589j
            r2 = 1
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            int r1 = r12.f22583c
            int r3 = r12.f22582b
            float r4 = r12.f22584d
            int r5 = r12.f22581a
            java.util.Iterator r6 = r12.f22588h
            z0.r0 r7 = r12.f22587g
            oi.a r8 = r12.f22586f
            java.util.List r9 = r12.f22585e
            java.util.List r9 = (java.util.List) r9
            p020ai.r.b(r13)
            goto L7c
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L27:
            p020ai.r.b(r13)
            boolean r13 = r12.f22590k
            oi.a<kotlin.Unit> r1 = r12.f22591x
            java.util.List<z1.c> r3 = r12.l
            z0.r0 r4 = r12.f22592y
            if (r13 == 0) goto L93
            int r13 = r4.p()
            r5 = r3
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            float r6 = r12.f22580H
            r7 = 0
            r8 = r1
            r9 = r3
            r1 = r7
            r7 = r4
            r4 = r6
            r6 = r5
            r5 = r13
        L49:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto L9f
            java.lang.Object r13 = r6.next()
            int r3 = r1 + 1
            if (r1 < 0) goto L8e
            z1.c r13 = (p507z1.C7015c) r13
            if (r1 < r5) goto L8c
            r10 = 250(0xfa, double:1.235E-321)
            float r13 = (float) r10
            float r13 = r13 * r4
            long r10 = (long) r13
            r13 = r9
            java.util.List r13 = (java.util.List) r13
            r12.f22585e = r13
            r12.f22586f = r8
            r12.f22587g = r7
            r12.f22588h = r6
            r12.f22581a = r5
            r12.f22584d = r4
            r12.f22582b = r3
            r12.f22583c = r1
            r12.f22589j = r2
            java.lang.Object r13 = Nj.S.b(r10, r12)
            if (r13 != r0) goto L7c
            return r0
        L7c:
            int r13 = r1 + 1
            r7.f(r13)
            int r13 = p042bi.o.s(r9)
            if (r1 != r13) goto L8c
            if (r8 == 0) goto L8c
            r8.invoke()
        L8c:
            r1 = r3
            goto L49
        L8e:
            p042bi.o.z()
            r12 = 0
            throw r12
        L93:
            int r12 = r3.size()
            r4.f(r12)
            if (r1 == 0) goto L9f
            r1.invoke()
        L9f:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: Ub.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
