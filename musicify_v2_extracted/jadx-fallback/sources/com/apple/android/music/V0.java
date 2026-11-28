package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V0 implements p512z6.d {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSBagProvider$getBagValue$1", f = "SSBagProvider.kt", l = {12}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38231b;

        public a(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.V0.a> r2) {
                r0 = this;
                r0.f38231b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.V0$a r1 = new com.apple.android.music.V0$a
                java.lang.String r0 = r0.f38231b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.V0$a r0 = (com.apple.android.music.V0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f38230a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2f
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                lb.b r6 = D1.v.e()
                r5.f38230a = r2
                lb.b$a r1 = lb.b.a.None
                jb.j$a r2 = jb.j.a.f61057V2
                lb.d r3 = new lb.d
                r4 = 0
                r3.<init>(r6, r1, r2, r4)
                java.lang.Object r6 = Pb.e.b(r3, r5)
                if (r6 != r0) goto L2f
                return r0
            L2f:
                com.apple.android.music.storeapi.model.Bag r6 = (com.apple.android.music.storeapi.model.Bag) r6
                if (r6 == 0) goto L3d
                java.lang.String r5 = r5.f38231b
                java.lang.String r5 = r6.urlFromKey(r5)
                if (r5 != 0) goto L3c
                goto L3d
            L3c:
                return r5
            L3d:
                java.lang.String r5 = ""
                return r5
        }
    }

    @Override // p512z6.d
    public final java.lang.String a(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.music.V0$a r1 = new com.apple.android.music.V0$a
            r0 = 0
            r1.<init>(r2, r0)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r1 = Nj.C1699g.d(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }
}
