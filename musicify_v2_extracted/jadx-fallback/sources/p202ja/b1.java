package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$applyMusicStatus$2", f = "SubscriptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class b1 extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ja.a1.a f60704b;

    public b1(ja.a1.a r1, kotlin.coroutines.Continuation<? super p202ja.b1> r2) {
            r0 = this;
            r0.f60704b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.b1 r0 = new ja.b1
            ja.a1$a r1 = r1.f60704b
            r0.<init>(r1, r3)
            r0.f60703a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.b1 r0 = (p202ja.b1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f60703a
            O2.a r4 = (O2.a) r4
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60653D
            ja.a1$a r3 = r3.f60704b
            com.apple.android.music.model.subscription.MusicStatus r1 = r3.f60683a
            java.lang.String r1 = r1.name()
            r4.h(r0, r1)
            com.apple.android.music.model.subscription.MusicReason r0 = r3.f60684b
            if (r0 == 0) goto L24
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60650A
            java.lang.String r0 = r0.name()
            r4.h(r1, r0)
            goto L29
        L24:
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60650A
            r4.g(r0)
        L29:
            com.apple.android.music.model.subscription.MusicSource r0 = r3.f60685c
            if (r0 == 0) goto L37
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60652C
            java.lang.String r0 = r0.name()
            r4.h(r1, r0)
            goto L3c
        L37:
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60652C
            r4.g(r0)
        L3c:
            O2.e$a<java.lang.Boolean> r0 = p202ja.a1.f60666h
            boolean r1 = r3.f60686d
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r4.h(r0, r1)
            java.lang.String r0 = r3.f60687e
            if (r0 == 0) goto L51
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60682z
            r4.h(r1, r0)
            goto L56
        L51:
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60682z
            r4.g(r0)
        L56:
            O2.e$a<java.lang.Boolean> r0 = p202ja.a1.f60669k
            boolean r1 = r3.f60688f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r4.h(r0, r1)
            O2.e$a<java.lang.Boolean> r0 = p202ja.a1.f60680x
            boolean r1 = r3.f60689g
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r4.h(r0, r1)
            java.lang.Boolean r0 = r3.f60690h
            if (r0 == 0) goto L75
            O2.e$a<java.lang.Boolean> r1 = p202ja.a1.f60679v
            r4.h(r1, r0)
        L75:
            java.lang.Boolean r0 = r3.f60691i
            if (r0 == 0) goto L7e
            O2.e$a<java.lang.Boolean> r1 = p202ja.a1.f60678u
            r4.h(r1, r0)
        L7e:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r0 = r3.f60692j
            if (r0 == 0) goto L90
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60677t
            com.google.gson.Gson r2 = new com.google.gson.Gson
            r2.<init>()
            java.lang.String r0 = r2.toJson(r0)
            r4.h(r1, r0)
        L90:
            java.lang.Boolean r3 = r3.f60693k
            if (r3 == 0) goto L99
            O2.e$a<java.lang.Boolean> r0 = p202ja.a1.w
            r4.h(r0, r3)
        L99:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
