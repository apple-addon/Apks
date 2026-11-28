package p320pa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p381sa.f f68221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f68222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf f68223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f68224d;

    public d(p381sa.f r1, Y9.e r2) {
            r0 = this;
            r0.<init>()
            r0.f68221a = r1
            java.lang.Class<pa.d> r1 = p320pa.d.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f68222b = r1
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.newBuilder()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.build()
            r0.f68223c = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f68224d = r1
            return
    }

    public static void b(java.lang.String r1, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2) {
            java.lang.String r1 = "queue"
            kotlin.jvm.internal.l.g(r2, r1)
            r2.getContentItemCount()
            java.util.List r1 = r2.getContentItemList()
            java.lang.String r2 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r2
            r2.getIdentifier()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r2.getMetadata()
            r0.getTitle()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2 = r2.getMetadata()
            r2.getSubtitle()
            goto L17
        L35:
            return
    }

    public final void a(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r6) {
            r5 = this;
            r6.getIdentifier()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r5.f68223c
            java.util.List r0 = r0.getContentItemList()
            java.lang.String r1 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L35
            java.lang.Object r1 = r0.next()
            r2 = r1
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r2
            java.lang.String r2 = r2.getIdentifier()
            java.lang.String r3 = r6.getIdentifier()
            java.lang.String r4 = "getIdentifier(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            int r2 = r2.compareTo(r3)
            if (r2 != 0) goto L14
            goto L36
        L35:
            r1 = 0
        L36:
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r5.f68223c
            java.util.List r0 = r0.getContentItemList()
            int r0 = r0.indexOf(r1)
            if (r1 == 0) goto L64
            r1.getIdentifier()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = r1.toBuilder()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r6 = r1.mergeFrom(r6)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r6 = r6.build()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r5.f68223c
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = r1.toBuilder()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r6 = r1.setContentItem(r0, r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r6 = r6.build()
            r5.f68223c = r6
            return
        L64:
            r6.getIdentifier()
            monitor-enter(r5)
            java.util.ArrayList r0 = r5.f68224d     // Catch: java.lang.Throwable -> L6f
            r0.add(r6)     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r5)
            return
        L6f:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
    }

    public final java.io.Serializable c(int r18, boolean r19, boolean r20, java.util.ArrayList r21, p150gi.c r22) {
            r17 = this;
            r0 = r22
            boolean r1 = r0 instanceof p320pa.c
            if (r1 == 0) goto L17
            r1 = r0
            pa.c r1 = (p320pa.c) r1
            int r2 = r1.f68220x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f68220x = r2
            r2 = r17
            goto L1e
        L17:
            pa.c r1 = new pa.c
            r2 = r17
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f68219k
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r1.f68220x
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L71
            if (r4 == r6) goto L58
            if (r4 != r5) goto L50
            int r2 = r1.f68218j
            int r4 = r1.f68217h
            int r7 = r1.f68216g
            int r8 = r1.f68215f
            boolean r9 = r1.f68214e
            boolean r10 = r1.f68213d
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r11 = r1.f68212c
            java.util.List r12 = r1.f68211b
            java.util.List r12 = (java.util.List) r12
            pa.d r13 = r1.f68210a
            p020ai.r.b(r0)
        L43:
            r16 = r8
            r8 = r1
            r1 = r9
            r9 = r2
            r2 = r13
            r13 = r4
            r4 = r12
            r12 = r11
            r11 = r16
            goto L150
        L50:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L58:
            int r2 = r1.f68218j
            int r4 = r1.f68217h
            int r7 = r1.f68216g
            int r8 = r1.f68215f
            boolean r9 = r1.f68214e
            boolean r10 = r1.f68213d
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r11 = r1.f68212c
            java.util.List r12 = r1.f68211b
            java.util.List r12 = (java.util.List) r12
            pa.d r13 = r1.f68210a
            p020ai.r.b(r0)
            goto L12f
        L71:
            p020ai.r.b(r0)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.newBuilder()
            r4 = 0
            r7 = r18
            ui.f r4 = p425ui.j.n(r4, r7)
            r7 = 50
            ui.d r4 = p425ui.j.m(r7, r4)
            int r8 = r4.f76976a
            int r9 = r4.f76977b
            int r4 = r4.f76978c
            if (r4 <= 0) goto L8f
            if (r8 <= r9) goto L93
        L8f:
            if (r4 >= 0) goto L193
            if (r9 > r8) goto L193
        L93:
            r10 = r7
            r11 = r8
            r12 = r9
            r7 = r0
            r8 = r1
            r9 = r4
            r0 = r19
            r1 = r20
            r4 = r21
        L9f:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r13 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r14 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r15 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r14, r15)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r13 = r13._create(r14)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r14 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_PlaybackQueueRequest
            r13.setType(r14)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufKt$Dsl$Companion r14 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r5 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r5, r15)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufKt$Dsl r5 = r14._create(r5)
            r5.setLocation(r11)
            r5.setLength(r10)
            r5.setIncludeMetadata(r0)
            r5.setIncludeParticipants(r1)
            r5.setIncludeAvailableArtworkFormats(r6)
            if (r4 == 0) goto Ldb
            dh.a r14 = r5.getContentItemIdentifiers()
            r6 = r4
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r5.addAllContentItemIdentifiers(r14, r6)
        Ldb:
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl$Companion r6 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r14 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r14, r15)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl r6 = r6._create(r14)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r14 = p381sa.e.a()
            r6.setClient(r14)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r6 = r6._build()
            r5.setPlayerPath(r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r5 = r5._build()
            r13.setPlaybackQueueRequest(r5)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5 = r13._build()
            r8.f68210a = r2
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            r8.f68211b = r6
            r8.f68212c = r7
            r8.f68213d = r0
            r8.f68214e = r1
            r8.f68215f = r10
            r8.f68216g = r11
            r8.f68217h = r12
            r8.f68218j = r9
            r6 = 1
            r8.f68220x = r6
            sa.f r13 = r2.f68221a
            java.lang.Object r5 = Gj.f.n(r5, r13, r8)
            if (r5 != r3) goto L122
            goto L14f
        L122:
            r13 = r12
            r12 = r4
            r4 = r13
            r13 = r11
            r11 = r7
            r7 = r13
            r13 = r2
            r2 = r9
            r9 = r1
            r1 = r8
            r8 = r10
            r10 = r0
            r0 = r5
        L12f:
            Nj.N r0 = (Nj.N) r0
            r1.f68210a = r13
            r5 = r12
            java.util.List r5 = (java.util.List) r5
            r1.f68211b = r5
            r1.f68212c = r11
            r1.f68213d = r10
            r1.f68214e = r9
            r1.f68215f = r8
            r1.f68216g = r7
            r1.f68217h = r4
            r1.f68218j = r2
            r5 = 2
            r1.f68220x = r5
            java.lang.Object r0 = r0.l(r1)
            if (r0 != r3) goto L43
        L14f:
            return r3
        L150:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r0
            java.lang.String r14 = r2.f68222b
            java.util.List r14 = r12.getContentItemList()
            r14.size()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r14 = r0.getSetStateMessage()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r14 = r14.getPlaybackQueue()
            r14.getContentItemCount()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r14 = r0.getSetStateMessage()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r14 = r14.getPlaybackQueue()
            r14.getQueueIdentifier()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.getSetStateMessage()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.getPlaybackQueue()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r12.mergeFrom(r0)
            java.util.List r12 = r0.getContentItemList()
            int r12 = r12.size()
            if (r12 >= r11) goto L188
            goto L193
        L188:
            if (r7 == r13) goto L193
            int r7 = r7 + r9
            r12 = r7
            r7 = r0
            r0 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            goto L9f
        L193:
            r0.getContentItemCount()
            r0.getQueueIdentifier()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.build()
            java.lang.String r1 = "build(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    public final java.lang.Object d(int r14, p150gi.c r15) {
            r13 = this;
            r0 = 1
            boolean r1 = r15 instanceof p320pa.b
            if (r1 == 0) goto L15
            r1 = r15
            pa.b r1 = (p320pa.b) r1
            int r2 = r1.f68209f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f68209f = r2
        L13:
            r7 = r1
            goto L1b
        L15:
            pa.b r1 = new pa.b
            r1.<init>(r13, r15)
            goto L13
        L1b:
            java.lang.Object r15 = r7.f68207d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r7.f68209f
            if (r2 == 0) goto L37
            if (r2 != r0) goto L2f
            kotlin.jvm.internal.F r13 = r7.f68206c
            kotlin.jvm.internal.F r14 = r7.f68205b
            pa.d r1 = r7.f68204a
            p020ai.r.b(r15)
            goto L9b
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            p020ai.r.b(r15)
            monitor-enter(r13)
            java.util.ArrayList r15 = r13.f68224d     // Catch: java.lang.Throwable -> L271
            r15.clear()     // Catch: java.lang.Throwable -> L271
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L271
            monitor-exit(r13)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r15 = r13.f68223c
            java.util.List r15 = r15.getContentItemList()
            java.lang.String r2 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r15, r2)
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r15, r2)
            r6.<init>(r2)
            java.util.Iterator r15 = r15.iterator()
        L5f:
            boolean r2 = r15.hasNext()
            if (r2 == 0) goto L73
            java.lang.Object r2 = r15.next()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r2
            java.lang.String r2 = r2.getIdentifier()
            r6.add(r2)
            goto L5f
        L73:
            java.lang.String r15 = "Old queue"
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r13.f68223c
            java.lang.String r3 = "prevQueue"
            kotlin.jvm.internal.l.f(r2, r3)
            b(r15, r2)
            kotlin.jvm.internal.F r15 = new kotlin.jvm.internal.F
            r15.<init>()
            r7.f68204a = r13
            r7.f68205b = r15
            r7.f68206c = r15
            r7.f68209f = r0
            r4 = 1
            r5 = 1
            r2 = r13
            r3 = r14
            java.io.Serializable r13 = r2.c(r3, r4, r5, r6, r7)
            if (r13 != r1) goto L97
            return r1
        L97:
            r14 = r15
            r1 = r2
            r15 = r13
            r13 = r14
        L9b:
            r13.f62969a = r15
            java.lang.String r13 = "Downloaded queue"
            T r15 = r14.f62969a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r15 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r15
            r1.getClass()
            b(r13, r15)
            T r13 = r14.f62969a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r13 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r13
            int r13 = r13.getContentItemCount()
            r15 = 0
            r2 = r15
        Lb3:
            if (r2 >= r13) goto L230
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            T r4 = r14.f62969a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r4 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r4
            java.util.List r4 = r4.getContentItemList()
            java.lang.Object r4 = r4.get(r2)
            r3.f62969a = r4
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r4 = r1.f68223c
            java.util.List r4 = r4.getContentItemList()
            java.lang.String r5 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        Ld9:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lfe
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r6 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r6
            java.lang.String r6 = r6.getIdentifier()
            T r7 = r3.f62969a
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r7 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r7
            java.lang.String r7 = r7.getIdentifier()
            java.lang.String r8 = "getIdentifier(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            int r6 = r6.compareTo(r7)
            if (r6 != 0) goto Ld9
            goto Lff
        Lfe:
            r5 = 0
        Lff:
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r5 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r5
            if (r5 == 0) goto L22d
            T r4 = r3.f62969a
            java.lang.String r6 = "element"
            kotlin.jvm.internal.l.f(r4, r6)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r4
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r5 = r5.toBuilder()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r4 = r5.mergeFrom(r4)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = r4.build()
            java.lang.String r5 = "build(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r3.f62969a = r4
            boolean r5 = r4.hasAssociatedParticipantIdentifier()
            if (r5 != 0) goto L12a
            r4.getIdentifier()
            goto L215
        L12a:
            boolean r5 = r4.hasAssociatedParticipantIdentifier()
            java.lang.String r6 = "newBuilder(...)"
            if (r5 == 0) goto L167
            java.lang.String r5 = r4.getAssociatedParticipantIdentifier()
            java.lang.String r7 = "getAssociatedParticipantIdentifier(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            java.lang.String r7 = "sp."
            boolean r5 = Gj.w.E(r5, r7, r0)
            if (r5 == 0) goto L167
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r5 = r4.toBuilder()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt$Dsl$Companion r7 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder r8 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r8, r6)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt$Dsl r7 = r7._create(r8)
            java.lang.String r4 = r4.getAssociatedParticipantIdentifier()
            r7.setParticipantIdentifier(r4)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r4 = r7._build()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r4 = r5.mergeMetadata(r4)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = r4.build()
        L167:
            sa.f r5 = r1.f68221a
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r5 = r5.l
            java.lang.String r7 = "queueAttributions"
            kotlin.jvm.internal.l.f(r5, r7)
            java.util.List r7 = r5.getParticipantsList()
            java.lang.String r8 = "getParticipantsList(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L184:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L1b5
            java.lang.Object r9 = r7.next()
            r10 = r9
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r10 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r10
            java.lang.String r11 = r10.getIdentifier()
            java.lang.String r12 = r4.getAssociatedParticipantIdentifier()
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 != 0) goto L1b1
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r10 = r10.getIdentity()
            java.lang.String r10 = r10.getIdentifier()
            java.lang.String r11 = r4.getAssociatedParticipantIdentifier()
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L184
        L1b1:
            r8.add(r9)
            goto L184
        L1b5:
            java.lang.Object r7 = p042bi.v.d0(r8)
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r7 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r7
            if (r7 == 0) goto L20c
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r4 = r4.toBuilder()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt$Dsl$Companion r5 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder r8 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r8, r6)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt$Dsl r5 = r5._create(r8)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r6 = r7.getIdentity()
            java.lang.String r6 = r6.getDisplayName()
            if (r6 != 0) goto L1da
            java.lang.String r6 = ""
        L1da:
            r5.setParticipantName(r6)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r6 = r7.getIdentity()
            java.lang.String r6 = r6.getIdentifier()
            r5.setParticipantIdentifier(r6)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r6 = r7.getIdentity()
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r6 = r6.getType()
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r7 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity
            if (r6 != r7) goto L1f6
            r6 = r0
            goto L1f7
        L1f6:
            r6 = r15
        L1f7:
            r5.setIsResolvableParticipant(r6)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r5 = r5._build()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r4 = r4.mergeMetadata(r5)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4 = r4.build()
            java.lang.String r5 = "build(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            goto L215
        L20c:
            r5.getParticipantsCount()
            r4.getIdentifier()
            r4.getAssociatedParticipantIdentifier()
        L215:
            r3.f62969a = r4
            T r4 = r14.f62969a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r4 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r4
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r4 = r4.toBuilder()
            T r3 = r3.f62969a
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r3
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r3 = r4.setContentItem(r2, r3)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r3 = r3.build()
            r14.f62969a = r3
        L22d:
            int r2 = r2 + r0
            goto Lb3
        L230:
            java.lang.String r13 = "Processed queue"
            T r15 = r14.f62969a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r15 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r15
            b(r13, r15)
            T r13 = r14.f62969a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r13 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r13
            r1.f68223c = r13
            monitor-enter(r1)
            java.util.ArrayList r13 = r1.f68224d     // Catch: java.lang.Throwable -> L261
            r13.size()     // Catch: java.lang.Throwable -> L261
            java.util.ArrayList r13 = r1.f68224d     // Catch: java.lang.Throwable -> L261
            java.util.List r13 = p042bi.v.M0(r13)     // Catch: java.lang.Throwable -> L261
            java.lang.Iterable r13 = (java.lang.Iterable) r13     // Catch: java.lang.Throwable -> L261
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Throwable -> L261
        L251:
            boolean r15 = r13.hasNext()     // Catch: java.lang.Throwable -> L261
            if (r15 == 0) goto L264
            java.lang.Object r15 = r13.next()     // Catch: java.lang.Throwable -> L261
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r15 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r15     // Catch: java.lang.Throwable -> L261
            r1.a(r15)     // Catch: java.lang.Throwable -> L261
            goto L251
        L261:
            r0 = move-exception
            r13 = r0
            goto L26f
        L264:
            java.util.ArrayList r13 = r1.f68224d     // Catch: java.lang.Throwable -> L261
            r13.clear()     // Catch: java.lang.Throwable -> L261
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L261
            monitor-exit(r1)
            T r13 = r14.f62969a
            return r13
        L26f:
            monitor-exit(r1)
            throw r13
        L271:
            r0 = move-exception
            r2 = r13
            r13 = r0
            monitor-exit(r2)
            throw r13
    }
}
