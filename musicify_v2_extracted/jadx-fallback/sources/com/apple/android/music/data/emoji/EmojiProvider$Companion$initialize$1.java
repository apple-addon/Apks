package com.apple.android.music.data.emoji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1", f = "EmojiProvider.kt", l = {166, 168, 169, 172, 174, 177}, m = "invokeSuspend")
public final class EmojiProvider$Companion$initialize$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepository $emojiRepository;
    boolean Z$0;
    int label;

    public EmojiProvider$Companion$initialize$1(com.apple.android.music.data.emoji.repository.EmojiRepository r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1> r2) {
            r0 = this;
            r0.$emojiRepository = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1 r1 = new com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1
            com.apple.android.music.data.emoji.repository.EmojiRepository r0 = r0.$emojiRepository
            r1.<init>(r0, r2)
            return r1
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1 r0 = (com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            switch(r1) {
                case 0: goto L2b;
                case 1: goto L27;
                case 2: goto L23;
                case 3: goto L1f;
                case 4: goto L1b;
                case 5: goto L16;
                case 6: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L11:
            p020ai.r.b(r5)
            goto Laf
        L16:
            p020ai.r.b(r5)
            goto L97
        L1b:
            p020ai.r.b(r5)
            goto L81
        L1f:
            p020ai.r.b(r5)
            goto L75
        L23:
            p020ai.r.b(r5)
            goto L59
        L27:
            p020ai.r.b(r5)
            goto L43
        L2b:
            p020ai.r.b(r5)
            ja.c r5 = p202ja.C5107c.f60731a
            r4.label = r3
            r5.getClass()
            ja.E0 r5 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5107c.f60710F
            java.lang.Object r5 = r5.f(r1, r4)
            if (r5 != r0) goto L43
            goto Lae
        L43:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.l.c(r5, r1)
            if (r5 != 0) goto L75
            com.apple.android.music.data.emoji.EmojiProvider.access$getTAG$cp()
            com.apple.android.music.data.emoji.repository.EmojiRepository r5 = r4.$emojiRepository
            r4.label = r2
            java.lang.Object r5 = r5.importEmojis(r3, r4)
            if (r5 != r0) goto L59
            goto Lae
        L59:
            ja.c r5 = p202ja.C5107c.f60731a
            r1 = 3
            r4.label = r1
            r5.getClass()
            ja.E0 r5 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5107c.f60710F
            java.lang.Object r5 = r5.g(r3, r1, r4)
            if (r5 != r0) goto L70
            goto L72
        L70:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L72:
            if (r5 != r0) goto L75
            goto Lae
        L75:
            com.apple.android.music.data.emoji.repository.EmojiRepository r5 = r4.$emojiRepository
            r1 = 4
            r4.label = r1
            java.lang.Object r5 = r5.isLastEmojiFetchComplete(r4)
            if (r5 != r0) goto L81
            goto Lae
        L81:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L9f
            com.apple.android.music.data.emoji.repository.EmojiRepository r1 = r4.$emojiRepository
            r4.Z$0 = r5
            r5 = 5
            r4.label = r5
            java.lang.Object r5 = r1.isEmojiAvailableLocally(r4)
            if (r5 != r0) goto L97
            goto Lae
        L97:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Laf
        L9f:
            com.apple.android.music.data.emoji.EmojiProvider.access$getTAG$cp()
            com.apple.android.music.data.emoji.repository.EmojiRepository r5 = r4.$emojiRepository
            r1 = 6
            r4.label = r1
            r1 = 0
            java.lang.Object r5 = r5.importEmojis(r1, r4)
            if (r5 != r0) goto Laf
        Lae:
            return r0
        Laf:
            com.apple.android.music.data.emoji.repository.EmojiRepository r4 = r4.$emojiRepository
            r4.ensureEmojiWorkerIsRunning()
            androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.data.emoji.EmojiProvider.access$getProviderStatus$cp()
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r2)
            r4.postValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
