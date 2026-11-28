package p400tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends p400tb.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tb.c.a f76182g;

    public b(tb.c.a r1) {
            r0 = this;
            r0.f76182g = r1
            r0.<init>()
            return
    }

    @Override // p400tb.c
    public final boolean c(com.apple.android.music.storeapi.modelprivate.Request r2, com.apple.android.music.storeapi.modelprivate.Response r3, java.util.List<? extends p476xb.d> r4) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "protocolActions"
            kotlin.jvm.internal.l.g(r4, r0)
            super.c(r2, r3, r4)
            tb.c$a r1 = r1.f76182g
            oi.q<? super com.apple.android.music.storeapi.modelprivate.Request, ? super com.apple.android.music.storeapi.modelprivate.Response, ? super java.util.List<? extends xb.d>, java.lang.Boolean> r1 = r1.f76196h
            if (r1 == 0) goto L23
            java.lang.Object r1 = r1.invoke(r2, r3, r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
        L23:
            r1 = 0
            return r1
    }

    public final java.lang.Object d(com.apple.android.music.storeapi.modelprivate.Request.Builder r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p400tb.a
            if (r0 == 0) goto L13
            r0 = r8
            tb.a r0 = (p400tb.a) r0
            int r1 = r0.f76181f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76181f = r1
            goto L18
        L13:
            tb.a r0 = new tb.a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f76179d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f76181f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.String r6 = r0.f76178c
            com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = r0.f76177b
            tb.b r0 = r0.f76176a
            p020ai.r.b(r8)
            goto L57
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            p020ai.r.b(r8)
            tb.c$a r8 = r6.f76182g
            java.lang.String r8 = r8.f76189a
            if (r8 == 0) goto L60
            lb.b r2 = D1.v.e()
            r0.f76176a = r6
            r0.f76177b = r7
            r0.f76178c = r8
            r0.f76181f = r3
            r3 = 0
            r4 = 3
            java.lang.Object r0 = p243lb.b.b(r2, r3, r0, r4)
            if (r0 != r1) goto L53
            return r1
        L53:
            r5 = r0
            r0 = r6
            r6 = r8
            r8 = r5
        L57:
            com.apple.android.music.storeapi.model.Bag r8 = (com.apple.android.music.storeapi.model.Bag) r8
            android.net.Uri r6 = r8.uriFromPath(r6)
            if (r6 != 0) goto L6a
            r6 = r0
        L60:
            tb.c$a r8 = r6.f76182g
            com.apple.android.music.storeapi.modelprivate.Request$Builder r8 = r8.f76198j
            android.net.Uri r8 = r8.getUri()
            r0 = r6
            r6 = r8
        L6a:
            if (r6 == 0) goto L73
            tb.c$a r8 = r0.f76182g
            com.apple.android.music.storeapi.modelprivate.Request$Builder r8 = r8.f76198j
            r8.setUri(r6)
        L73:
            tb.c$a r6 = r0.f76182g
            com.apple.android.music.storeapi.modelprivate.Request$Builder r6 = r6.f76198j
            r7.assignFrom(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
