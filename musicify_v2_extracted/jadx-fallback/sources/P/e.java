package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15207c;

    public /* synthetic */ e(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f15205a = r2
            r0.f15206b = r1
            r0.f15207c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f15205a
            switch(r0) {
                case 0: goto Lca;
                case 1: goto Lb3;
                case 2: goto L88;
                case 3: goto L30;
                case 4: goto L1a;
                default: goto L5;
            }
        L5:
            U0.c r6 = (U0.c) r6
            java.lang.Object r6 = r5.f15206b
            oi.a r6 = (p308oi.a) r6
            r6.invoke()
            r6 = 16
            java.lang.Object r5 = r5.f15207c
            d1.a r5 = (p069d1.a) r5
            r5.a(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L1a:
            E1.L r6 = (E1.L) r6
            java.lang.Object r0 = r5.f15206b
            E1.L r0 = (E1.L) r0
            boolean r0 = kotlin.jvm.internal.l.c(r0, r6)
            if (r0 != 0) goto L2d
            java.lang.Object r5 = r5.f15207c
            oi.l r5 = (p308oi.l) r5
            r5.invoke(r6)
        L2d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L30:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r6 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r6
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r0 = r5.f15206b
            Y9.f r0 = (Y9.f) r0
            r6.onPlaybackStateUpdated(r0)
            java.lang.Object r5 = r5.f15207c
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf) r5
            java.util.List r5 = r5.getContentItemsList()
            java.lang.String r1 = "getContentItemsList(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            java.lang.Object r5 = p042bi.v.b0(r5)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r5 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r5
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r5 = r5.getMetadata()
            java.lang.String r1 = "getMetadata(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            int r5 = p034ba.a.a(r5)
            r1 = 27
            if (r5 == r1) goto L66
            boolean r5 = r0.l
            if (r5 == 0) goto L76
        L66:
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r5 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.newBuilder()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = r5.build()
            java.lang.String r1 = "build(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            r0.e(r5)
        L76:
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r5 = r0.f26824e
            int r1 = r5.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r5 = r5.getItemAtIndex(r1)
            if (r5 == 0) goto L85
            r6.onMetadataUpdated(r0, r5)
        L85:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L88:
            i1.x r6 = (p173i1.x) r6
            long r0 = r6.f59532b
            java.lang.Object r2 = r5.f15206b
            Wi.v r2 = (Wi.v) r2
            java.lang.Object r2 = r2.f25150c
            j1.b r2 = (p193j1.b) r2
            long r3 = r6.f59533c
            r2.a(r0, r3)
            r0 = 0
            long r0 = Oc.c.m(r6, r0)
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.Object r5 = r5.f15207c
            Wb.A r5 = (Wb.A) r5
            r5.b(r0)
            r6.a()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lb3:
            o5.a r6 = (p295o5.a) r6
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r0 = r5.f15206b
            U5.W r0 = (U5.W) r0
            U5.W$a r0 = r0.f22123b
            java.lang.Object r5 = r5.f15207c
            U5.T r5 = (U5.T) r5
            r0.insert(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lca:
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            java.lang.Object r0 = r5.f15206b
            kotlin.jvm.internal.C r0 = (kotlin.jvm.internal.C) r0
            float r1 = r0.f62966a
            float r1 = r1 - r6
            r0.f62966a = r1
            java.lang.Float r6 = java.lang.Float.valueOf(r1)
            java.lang.Object r5 = r5.f15207c
            oi.l r5 = (p308oi.l) r5
            r5.invoke(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
