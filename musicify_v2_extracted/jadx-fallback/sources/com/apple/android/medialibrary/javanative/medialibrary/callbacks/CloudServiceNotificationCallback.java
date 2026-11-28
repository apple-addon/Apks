package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class CloudServiceNotificationCallback extends org.bytedeco.javacpp.FunctionPointer {
    private G6.a handler;

    public CloudServiceNotificationCallback() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public CloudServiceNotificationCallback(G6.a r1) {
            r0 = this;
            r0.<init>()
            r0.handler = r1
            r0.allocate()
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventSRef r11) {
            r10 = this;
            G6.a r0 = r10.handler
            if (r0 == 0) goto L105
            if (r11 == 0) goto L105
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceNotificationEventNative r0 = r11.get()
            if (r0 == 0) goto L105
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceNotificationEventNative r0 = r11.get()
            int r0 = r0.eventType()
            w6.c$a r0 = w6.c.a.a(r0)
            w6.c$a r1 = w6.c.a.REVISION_NUMBER_UPDATE
            if (r0 != r1) goto L43
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef r11 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceRevisionNumberUpdateEventSRef.castToRevisionNumberUpdateEvent(r11)
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent r0 = r11.get()
            int r0 = r0.oldRevisionNumber()
            long r2 = (long) r0
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent r0 = r11.get()
            int r0 = r0.newRevisionNumber()
            long r4 = (long) r0
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent r0 = r11.get()
            long r6 = r0.lastCloudSyncDate()
            w6.a r1 = new w6.a
            r1.<init>(r2, r4, r6)
            r11.deallocate()
            goto L8d
        L43:
            w6.c$a r1 = w6.c.a.ENTITY_CHANGE_EVENT
            if (r0 != r1) goto L69
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef r11 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef.castToEntityChangeEvent(r11)
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceEntityChangeEvent r0 = r11.get()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r0.error()
            r0.getMediaErrorCode()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceEntityChangeEvent r11 = r11.get()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaCloudEntityChangeResult$CloudEntityChangeResult r11 = r11.result()
            long r0 = r11.getCloudCommandID()
            w6.b r11 = new w6.b
            r11.<init>(r0)
        L67:
            r1 = r11
            goto L8d
        L69:
            w6.c$a r1 = w6.c.a.FORCE_REFRESH
            if (r0 != r1) goto L8c
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef r11 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef.castToEntityChangeEvent(r11)
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceEntityChangeEvent r1 = r11.get()
            r1.eventType()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent$CloudServiceEntityChangeEvent r11 = r11.get()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaCloudEntityChangeResult$CloudEntityChangeResult r11 = r11.result()
            long r1 = r11.getCloudCommandID()
            w6.b r11 = new w6.b
            r11.<init>(r1)
            r11.f80338a = r0
            goto L67
        L8c:
            r1 = 0
        L8d:
            if (r1 == 0) goto L105
            G6.a r10 = r10.handler
            A6.i r10 = (A6.i) r10
            java.lang.Object r10 = r10.f342b
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10
            r10.getClass()
            w6.c$a r11 = r1.f80338a
            r11.name()
            w6.c$a r11 = r1.f80338a
            w6.c$a r0 = w6.c.a.ENTITY_CHANGE_EVENT
            Xh.b r2 = r10.f37788r
            if (r11 == r0) goto Lf6
            w6.c$a r0 = w6.c.a.FORCE_REFRESH
            if (r11 != r0) goto Lac
            goto Lf6
        Lac:
            r11 = r1
            w6.a r11 = (p452w6.a) r11
            long r3 = r11.f80335c
            long r5 = r11.f80334b
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lb9
            r0 = 1
            goto Lba
        Lb9:
            r0 = 0
        Lba:
            java.util.concurrent.atomic.AtomicLong r5 = r10.l
            long r6 = r5.get()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto Lc8
            if (r0 == 0) goto Le7
        Lc8:
            r5.set(r3)
            android.content.Context r5 = r10.f37774c
            L6.a r5 = L6.a.d(r5)
            android.content.SharedPreferences r5 = r5.f11624a
            android.content.SharedPreferences$Editor r5 = r5.edit()
            java.lang.String r6 = "cloud_revision"
            android.content.SharedPreferences$Editor r3 = r5.putLong(r6, r3)
            r3.apply()
            java.util.concurrent.atomic.AtomicLong r10 = r10.f37783m
            long r3 = r11.f80336d
            r10.set(r3)
        Le7:
            r2.p()
            if (r0 == 0) goto L105
            boolean r10 = r2.p()
            if (r10 == 0) goto L105
            r2.c(r1)
            return
        Lf6:
            r10 = r1
            w6.b r10 = (p452w6.b) r10
            r2.p()
            boolean r10 = r2.p()
            if (r10 == 0) goto L105
            r2.c(r1)
        L105:
            return
    }
}
