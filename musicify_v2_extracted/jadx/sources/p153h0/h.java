package p153h0;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1", f = "TextContextMenuGesturesModifier.kt", l = {107, 108}, m = "invokeSuspend", v = 1)
public final class h extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f58986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f58987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p172i0.i f58988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g.b f58989e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, long j10, p172i0.i iVar, g.b bVar, Continuation<? super h> continuation) {
        super(2, continuation);
        this.f58986b = gVar;
        this.f58987c = j10;
        this.f58988d = iVar;
        this.f58989e = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h(this.f58986b, this.f58987c, this.f58988d, this.f58989e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r6.f58988d.a(r6.f58989e, r6) == r0) goto L17;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f58985a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r7)
            goto L42
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            p020ai.r.b(r7)
            goto L35
        L1c:
            p020ai.r.b(r7)
            h0.g r7 = r6.f58986b
            oi.p<? super U0.c, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7 = r7.f58980Q
            if (r7 == 0) goto L35
            U0.c r1 = new U0.c
            long r4 = r6.f58987c
            r1.<init>(r4)
            r6.f58985a = r3
            java.lang.Object r7 = r7.invoke(r1, r6)
            if (r7 != r0) goto L35
            goto L41
        L35:
            r6.f58985a = r2
            i0.i r7 = r6.f58988d
            h0.g$b r1 = r6.f58989e
            java.lang.Object r6 = r7.a(r1, r6)
            if (r6 != r0) goto L42
        L41:
            return r0
        L42:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p153h0.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
