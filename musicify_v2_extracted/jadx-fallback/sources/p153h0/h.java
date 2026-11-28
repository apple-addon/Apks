package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1", f = "TextContextMenuGesturesModifier.kt", l = {107, 108}, m = "invokeSuspend", v = 1)
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p153h0.g f58986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f58987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p172i0.i f58988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0.g.b f58989e;

    public h(p153h0.g r1, long r2, p172i0.i r4, h0.g.b r5, kotlin.coroutines.Continuation<? super p153h0.h> r6) {
            r0 = this;
            r0.f58986b = r1
            r0.f58987c = r2
            r0.f58988d = r4
            r0.f58989e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            h0.h r0 = new h0.h
            i0.i r4 = r7.f58988d
            h0.g$b r5 = r7.f58989e
            h0.g r1 = r7.f58986b
            long r2 = r7.f58987c
            r6 = r9
            r0.<init>(r1, r2, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            h0.h r0 = (p153h0.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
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
    }
}
