package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15714c;

    public /* synthetic */ j(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f15712a = r2
            r0.f15713b = r1
            r0.f15714c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f15713b
            java.lang.Object r1 = r2.f15714c
            int r2 = r2.f15712a
            switch(r2) {
                case 0: goto L90;
                case 1: goto L64;
                case 2: goto L59;
                case 3: goto L2f;
                case 4: goto L1c;
                default: goto L9;
            }
        L9:
            S.t1 r3 = (S.t1) r3
            S.H r2 = new S.H
            S.k1 r1 = (S.k1) r1
            r2.<init>(r1, r3)
            x0.i0 r0 = (p466x0.C6739i0) r0
            z0.C0 r3 = r0.f82616a
            r3.setValue(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1c:
            o5.a r3 = (p295o5.a) r3
            java.lang.String r2 = "_connection"
            kotlin.jvm.internal.l.g(r3, r2)
            o9.c r0 = (p299o9.c) r0
            o9.c$b r2 = r0.f67102c
            o9.f r1 = (p299o9.f) r1
            r2.handle(r3, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2f:
            o1.L0 r3 = (p291o1.L0) r3
            boolean r2 = r3 instanceof p153h0.a
            if (r2 == 0) goto L3f
            h0.a r3 = (p153h0.a) r3
            Ck.W r2 = r3.f58975L
            K.F r0 = (K.F) r0
            r0.invoke(r2)
            goto L4e
        L3f:
            boolean r2 = r3 instanceof p153h0.d
            if (r2 == 0) goto L51
            h0.d r3 = (p153h0.d) r3
            r3.getClass()
            h0.j$a r1 = (h0.j.a) r1
            r2 = 0
            r1.invoke(r2)
        L4e:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L51:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode."
            r2.<init>(r3)
            throw r2
        L59:
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r1
            o5.a r3 = (p295o5.a) r3
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl) r0
            kotlin.Unit r2 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.k(r0, r1, r3)
            return r2
        L64:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r3 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.playback.model.MediaPlayerException r2 = new com.apple.android.music.playback.model.MediaPlayerException
            java.lang.Exception r0 = (java.lang.Exception) r0
            r3 = 3
            r2.<init>(r3, r0)
            Y9.f r1 = (Y9.f) r1
            java.lang.String r3 = r1.f26820a
            java.util.AbstractSet r3 = r1.f26822c
            java.util.Iterator r3 = r3.iterator()
        L7d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r3.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            r0.onPlaybackError(r1, r2)
            goto L7d
        L8d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L90:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            Q7.n$a r2 = Q7.n.f15730a
            java.util.Objects.toString(r3)
            boolean r2 = r3 instanceof java.util.concurrent.CancellationException
            if (r2 == 0) goto Lb1
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof Q7.n.b
            if (r2 == 0) goto Lb1
            Q7.n$a r2 = Q7.n.f15730a
            android.content.Context r1 = (android.content.Context) r1
            r2.getClass()
            R7.a r0 = (R7.a) r0
            Q7.n.a.a(r0, r1)
        Lb1:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
