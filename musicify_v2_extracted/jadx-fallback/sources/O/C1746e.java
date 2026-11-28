package O;

/* JADX INFO: renamed from: O.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", f = "AnchoredDraggable.kt", l = {1347}, m = "invokeSuspend", v = 1)
public final class C1746e extends p150gi.i implements p308oi.r<O.InterfaceC1739b, O.Y<java.lang.Object>, java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ O.InterfaceC1739b f13986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ O.Y f13987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<java.lang.Object> f13989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I.InterfaceC1249l<java.lang.Float> f13990f;

    public C1746e(O.C1768p<java.lang.Object> r1, I.InterfaceC1249l<java.lang.Float> r2, kotlin.coroutines.Continuation<? super O.C1746e> r3) {
            r0 = this;
            r0.f13989e = r1
            r0.f13990f = r2
            r1 = 4
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(O.InterfaceC1739b r3, O.Y<java.lang.Object> r4, java.lang.Object r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r2 = this;
            O.b r3 = (O.InterfaceC1739b) r3
            O.Y r4 = (O.Y) r4
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            O.e r0 = new O.e
            O.p<java.lang.Object> r1 = r2.f13989e
            I.l<java.lang.Float> r2 = r2.f13990f
            r0.<init>(r1, r2, r6)
            r0.f13986b = r3
            r0.f13987c = r4
            r0.f13988d = r5
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r0.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f13985a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r9)
            goto L38
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L15:
            p020ai.r.b(r9)
            O.b r3 = r8.f13986b
            O.Y r4 = r8.f13987c
            java.lang.Object r5 = r8.f13988d
            O.p<java.lang.Object> r1 = r8.f13989e
            z0.z0 r9 = r1.f14170k
            float r9 = r9.a()
            r6 = 0
            r8.f13986b = r6
            r8.f13987c = r6
            r8.f13985a = r2
            I.l<java.lang.Float> r6 = r8.f13990f
            r7 = r8
            r2 = r9
            java.lang.Object r8 = O.C1758k.a(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L38
            return r0
        L38:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
