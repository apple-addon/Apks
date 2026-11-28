package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26816d;

    public /* synthetic */ c(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f26813a = r4
            r0.f26814b = r1
            r0.f26815c = r2
            r0.f26816d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f26813a
            switch(r0) {
                case 0: goto Lb6;
                case 1: goto L57;
                case 2: goto L44;
                default: goto L5;
            }
        L5:
            w1.L r7 = (p447w1.L) r7
            java.lang.String r0 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r0 = r6.f26814b
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.getValue()
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " "
            r1.append(r0)
            java.lang.Object r2 = r6.f26815c
            java.lang.String r2 = (java.lang.String) r2
            r1.append(r2)
            r1.append(r0)
            java.lang.Object r6 = r6.f26816d
            java.lang.String r6 = (java.lang.String) r6
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            p447w1.H.h(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L44:
            java.lang.Object r0 = r6.f26816d
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl) r0
            o5.a r7 = (p295o5.a) r7
            java.lang.Object r1 = r6.f26814b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r6 = r6.f26815c
            androidx.room.z r6 = (androidx.room.z) r6
            java.util.List r6 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.f(r1, r6, r0, r7)
            return r6
        L57:
            androidx.lifecycle.C r7 = (androidx.lifecycle.C) r7
            java.lang.Object r0 = r6.f26814b
            androidx.navigation.fragment.FragmentNavigator r0 = (androidx.navigation.fragment.FragmentNavigator) r0
            java.util.ArrayList r1 = r0.f32410f
            java.lang.Object r2 = r6.f26815c
            androidx.fragment.app.o r2 = (androidx.fragment.app.ComponentCallbacksC2867o) r2
            r3 = 0
            if (r1 == 0) goto L6d
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L6d
            goto L8c
        L6d:
            java.util.Iterator r1 = r1.iterator()
        L71:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L8c
            java.lang.Object r4 = r1.next()
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r4 = r4.getFirst()
            java.lang.String r5 = r2.getTag()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L71
            r3 = 1
        L8c:
            if (r7 == 0) goto Lb3
            if (r3 != 0) goto Lb3
            androidx.lifecycle.C r7 = r2.getViewLifecycleOwner()
            androidx.lifecycle.u r7 = r7.getLifecycle()
            androidx.lifecycle.u$b r1 = r7.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto Lb3
            java.lang.Object r6 = r6.f26816d
            O4.s r6 = (O4.C1808s) r6
            S.o1 r0 = r0.f32412h
            java.lang.Object r6 = r0.invoke(r6)
            androidx.lifecycle.B r6 = (androidx.lifecycle.B) r6
            r7.a(r6)
        Lb3:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lb6:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r7 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r7
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r0 = r6.f26815c
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = (com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf) r0
            int r0 = p034ba.a.f(r0)
            java.lang.Object r1 = r6.f26816d
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf) r1
            int r1 = p034ba.a.f(r1)
            java.lang.Object r6 = r6.f26814b
            Y9.f r6 = (Y9.f) r6
            r7.onPlaybackStateChanged(r6, r0, r1)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
