package p430Ub;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25617r0;
import p985z1.C25672c;

/* JADX INFO: renamed from: Ub.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.effects.AnimatedTextEffectsKt$AnimatedTextReveal$1$1", m24904f = "AnimatedTextEffects.kt", m24905l = {C13449BR.isMadeForYou}, m24906m = "invokeSuspend")
public final class C6741l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ float f22869H;

    /* JADX INFO: renamed from: a */
    public int f22870a;

    /* JADX INFO: renamed from: b */
    public int f22871b;

    /* JADX INFO: renamed from: c */
    public int f22872c;

    /* JADX INFO: renamed from: d */
    public float f22873d;

    /* JADX INFO: renamed from: e */
    public List f22874e;

    /* JADX INFO: renamed from: f */
    public InterfaceC21222a f22875f;

    /* JADX INFO: renamed from: g */
    public InterfaceC25617r0 f22876g;

    /* JADX INFO: renamed from: h */
    public Iterator f22877h;

    /* JADX INFO: renamed from: j */
    public int f22878j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f22879k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ List<C25672c> f22880l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC21222a<Unit> f22881x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC25617r0 f22882y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6741l(boolean z10, List<C25672c> list, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25617r0 interfaceC25617r0, float f10, Continuation<? super C6741l> continuation) {
        super(2, continuation);
        this.f22879k = z10;
        this.f22880l = list;
        this.f22881x = interfaceC21222a;
        this.f22882y = interfaceC25617r0;
        this.f22869H = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6741l(this.f22879k, this.f22880l, this.f22881x, this.f22882y, this.f22869H, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6741l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r12.f22878j
            r2 = 1
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            int r1 = r12.f22872c
            int r3 = r12.f22871b
            float r4 = r12.f22873d
            int r5 = r12.f22870a
            java.util.Iterator r6 = r12.f22877h
            z0.r0 r7 = r12.f22876g
            oi.a r8 = r12.f22875f
            java.util.List r9 = r12.f22874e
            java.util.List r9 = (java.util.List) r9
            ai.C8541r.m11034b(r13)
            goto L7c
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L27:
            ai.C8541r.m11034b(r13)
            boolean r13 = r12.f22879k
            oi.a<kotlin.Unit> r1 = r12.f22881x
            java.util.List<z1.c> r3 = r12.f22880l
            z0.r0 r4 = r12.f22882y
            if (r13 == 0) goto L93
            int r13 = r4.mo31950p()
            r5 = r3
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            float r6 = r12.f22869H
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
            z1.c r13 = (p985z1.C25672c) r13
            if (r1 < r5) goto L8c
            r10 = 250(0xfa, double:1.235E-321)
            float r13 = (float) r10
            float r13 = r13 * r4
            long r10 = (long) r13
            r13 = r9
            java.util.List r13 = (java.util.List) r13
            r12.f22874e = r13
            r12.f22875f = r8
            r12.f22876g = r7
            r12.f22877h = r6
            r12.f22870a = r5
            r12.f22873d = r4
            r12.f22871b = r3
            r12.f22872c = r1
            r12.f22878j = r2
            java.lang.Object r13 = p292Nj.C4075S.m6178b(r10, r12)
            if (r13 != r0) goto L7c
            return r0
        L7c:
            int r13 = r1 + 1
            r7.mo31949f(r13)
            int r13 = bi.C10076o.m14389s(r9)
            if (r1 != r13) goto L8c
            if (r8 == 0) goto L8c
            r8.invoke()
        L8c:
            r1 = r3
            goto L49
        L8e:
            bi.C10076o.m14396z()
            r12 = 0
            throw r12
        L93:
            int r12 = r3.size()
            r4.mo31949f(r12)
            if (r1 == 0) goto L9f
            r1.invoke()
        L9f:
            kotlin.Unit r12 = kotlin.Unit.f64582a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p430Ub.C6741l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
