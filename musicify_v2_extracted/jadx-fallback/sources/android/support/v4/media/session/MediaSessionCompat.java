package android.support.v4.media.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f29220d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.support.v4.media.session.MediaSessionCompat.f f29221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.support.v4.media.session.MediaControllerCompat f29222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList<android.support.v4.media.session.MediaSessionCompat.g> f29223c;

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.QueueItem> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.support.v4.media.MediaDescriptionCompat f29224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29225b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.QueueItem> {
            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.MediaSessionCompat.QueueItem createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$QueueItem r0 = new android.support.v4.media.session.MediaSessionCompat$QueueItem
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.MediaSessionCompat.QueueItem[] newArray(int r1) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$QueueItem[] r0 = new android.support.v4.media.session.MediaSessionCompat.QueueItem[r1]
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b {
            public static android.media.session.MediaSession.QueueItem a(android.media.MediaDescription r1, long r2) {
                    android.media.session.MediaSession$QueueItem r0 = new android.media.session.MediaSession$QueueItem
                    r0.<init>(r1, r2)
                    return r0
            }

            public static android.media.MediaDescription b(android.media.session.MediaSession.QueueItem r0) {
                    android.media.MediaDescription r0 = r0.getDescription()
                    return r0
            }

            public static long c(android.media.session.MediaSession.QueueItem r2) {
                    long r0 = r2.getQueueId()
                    return r0
            }
        }

        static {
                android.support.v4.media.session.MediaSessionCompat$QueueItem$a r0 = new android.support.v4.media.session.MediaSessionCompat$QueueItem$a
                r0.<init>()
                android.support.v4.media.session.MediaSessionCompat.QueueItem.CREATOR = r0
                return
        }

        public QueueItem(android.os.Parcel r3) {
                r2 = this;
                r2.<init>()
                android.os.Parcelable$Creator<android.support.v4.media.MediaDescriptionCompat> r0 = android.support.v4.media.MediaDescriptionCompat.CREATOR
                java.lang.Object r0 = r0.createFromParcel(r3)
                android.support.v4.media.MediaDescriptionCompat r0 = (android.support.v4.media.MediaDescriptionCompat) r0
                r2.f29224a = r0
                long r0 = r3.readLong()
                r2.f29225b = r0
                return
        }

        public QueueItem(android.support.v4.media.MediaDescriptionCompat r3, long r4) {
                r2 = this;
                r2.<init>()
                if (r3 == 0) goto L18
                r0 = -1
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 == 0) goto L10
                r2.f29224a = r3
                r2.f29225b = r4
                return
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Id cannot be QueueItem.UNKNOWN_ID"
                r2.<init>(r3)
                throw r2
            L18:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Description cannot be null"
                r2.<init>(r3)
                throw r2
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MediaSession.QueueItem {Description="
                r0.<init>(r1)
                android.support.v4.media.MediaDescriptionCompat r1 = r3.f29224a
                r0.append(r1)
                java.lang.String r1 = ", Id="
                r0.append(r1)
                long r1 = r3.f29225b
                java.lang.String r3 = " }"
                java.lang.String r3 = F9.k.b(r1, r3, r0)
                return r3
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r3, int r4) {
                r2 = this;
                android.support.v4.media.MediaDescriptionCompat r0 = r2.f29224a
                r0.writeToParcel(r3, r4)
                long r0 = r2.f29225b
                r3.writeLong(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.os.ResultReceiver f29226a;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper r1 = new android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper
                    r1.<init>()
                    android.os.Parcelable$Creator r0 = android.os.ResultReceiver.CREATOR
                    java.lang.Object r2 = r0.createFromParcel(r2)
                    android.os.ResultReceiver r2 = (android.os.ResultReceiver) r2
                    r1.f29226a = r2
                    return r1
            }

            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper[] newArray(int r1) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper[] r0 = new android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper[r1]
                    return r0
            }
        }

        static {
                android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a r0 = new android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a
                r0.<init>()
                android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper.CREATOR = r0
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                android.os.ResultReceiver r0 = r0.f29226a
                r0.writeToParcel(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static final class Token implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.Token> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f29227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f29228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.support.v4.media.session.b f29229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p471x5.d f29230d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.Token> {
            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.MediaSessionCompat.Token createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    r1 = 0
                    android.os.Parcelable r2 = r2.readParcelable(r1)
                    android.support.v4.media.session.MediaSessionCompat$Token r0 = new android.support.v4.media.session.MediaSessionCompat$Token
                    r0.<init>(r2, r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.MediaSessionCompat.Token[] newArray(int r1) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$Token[] r0 = new android.support.v4.media.session.MediaSessionCompat.Token[r1]
                    return r0
            }
        }

        static {
                android.support.v4.media.session.MediaSessionCompat$Token$a r0 = new android.support.v4.media.session.MediaSessionCompat$Token$a
                r0.<init>()
                android.support.v4.media.session.MediaSessionCompat.Token.CREATOR = r0
                return
        }

        public Token(java.lang.Object r2, android.support.v4.media.session.MediaSessionCompat.c.a r3) {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.f29227a = r0
                r1.f29228b = r2
                r1.f29229c = r3
                r2 = 0
                r1.f29230d = r2
                return
        }

        public final android.support.v4.media.session.b a() {
                r1 = this;
                java.lang.Object r0 = r1.f29227a
                monitor-enter(r0)
                android.support.v4.media.session.b r1 = r1.f29229c     // Catch: java.lang.Throwable -> L7
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                return r1
            L7:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                throw r1
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof android.support.v4.media.session.MediaSessionCompat.Token
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                android.support.v4.media.session.MediaSessionCompat$Token r4 = (android.support.v4.media.session.MediaSessionCompat.Token) r4
                java.lang.Object r3 = r3.f29228b
                if (r3 != 0) goto L16
                java.lang.Object r3 = r4.f29228b
                if (r3 != 0) goto L15
                return r0
            L15:
                return r2
            L16:
                java.lang.Object r4 = r4.f29228b
                if (r4 != 0) goto L1b
                return r2
            L1b:
                boolean r3 = r3.equals(r4)
                return r3
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Object r0 = r0.f29228b
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                int r0 = r0.hashCode()
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                java.lang.Object r0 = r0.f29228b
                android.os.Parcelable r0 = (android.os.Parcelable) r0
                r1.writeParcelable(r0, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f29231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.support.v4.media.session.MediaSessionCompat.a.b f29232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.ref.WeakReference<android.support.v4.media.session.MediaSessionCompat.b> f29233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.support.v4.media.session.MediaSessionCompat.a.HandlerC0338a f29234d;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class HandlerC0338a extends android.os.Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.support.v4.media.session.MediaSessionCompat.a f29235a;

            public HandlerC0338a(android.support.v4.media.session.MediaSessionCompat.a r1, android.os.Looper r2) {
                    r0 = this;
                    r0.f29235a = r1
                    r0.<init>(r2)
                    return
            }

            @Override // android.os.Handler
            public final void handleMessage(android.os.Message r5) {
                    r4 = this;
                    int r0 = r5.what
                    r1 = 1
                    if (r0 != r1) goto L38
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r4.f29235a
                    java.lang.Object r0 = r0.f29231a
                    monitor-enter(r0)
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r4.f29235a     // Catch: java.lang.Throwable -> L35
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaSessionCompat$b> r1 = r1.f29233c     // Catch: java.lang.Throwable -> L35
                    java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L35
                    android.support.v4.media.session.MediaSessionCompat$b r1 = (android.support.v4.media.session.MediaSessionCompat.b) r1     // Catch: java.lang.Throwable -> L35
                    android.support.v4.media.session.MediaSessionCompat$a r2 = r4.f29235a     // Catch: java.lang.Throwable -> L35
                    android.support.v4.media.session.MediaSessionCompat$a$a r3 = r2.f29234d     // Catch: java.lang.Throwable -> L35
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
                    if (r1 == 0) goto L38
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r1.getCallback()
                    if (r2 != r0) goto L38
                    if (r3 != 0) goto L24
                    goto L38
                L24:
                    java.lang.Object r5 = r5.obj
                    w3.a r5 = (p449w3.a) r5
                    r1.a(r5)
                    android.support.v4.media.session.MediaSessionCompat$a r4 = r4.f29235a
                    r4.getClass()
                    r4 = 0
                    r1.a(r4)
                    return
                L35:
                    r4 = move-exception
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
                    throw r4
                L38:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b extends android.media.session.MediaSession.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.support.v4.media.session.MediaSessionCompat.a f29236a;

            public b(android.support.v4.media.session.MediaSessionCompat.a r1) {
                    r0 = this;
                    r0.f29236a = r1
                    r0.<init>()
                    return
            }

            public final android.support.v4.media.session.MediaSessionCompat.c a() {
                    r2 = this;
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r2.f29236a
                    java.lang.Object r0 = r0.f29231a
                    monitor-enter(r0)
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r2.f29236a     // Catch: java.lang.Throwable -> L1d
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaSessionCompat$b> r1 = r1.f29233c     // Catch: java.lang.Throwable -> L1d
                    java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L1d
                    android.support.v4.media.session.MediaSessionCompat$c r1 = (android.support.v4.media.session.MediaSessionCompat.c) r1     // Catch: java.lang.Throwable -> L1d
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                    if (r1 == 0) goto L1b
                    android.support.v4.media.session.MediaSessionCompat$a r2 = r2.f29236a
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r1.getCallback()
                    if (r2 != r0) goto L1b
                    return r1
                L1b:
                    r2 = 0
                    return r2
                L1d:
                    r2 = move-exception
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                    throw r2
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(java.lang.String r4, android.os.Bundle r5, android.os.ResultReceiver r6) {
                    r3 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r3.a()
                    if (r0 != 0) goto L8
                    goto L95
                L8:
                    android.support.v4.media.session.MediaSessionCompat.a(r5)
                    r1 = 0
                    java.lang.String r2 = "android.support.v4.media.session.command.GET_EXTRA_BINDER"
                    boolean r2 = r4.equals(r2)     // Catch: android.os.BadParcelableException -> L92
                    if (r2 == 0) goto L3d
                    android.os.Bundle r3 = new android.os.Bundle     // Catch: android.os.BadParcelableException -> L92
                    r3.<init>()     // Catch: android.os.BadParcelableException -> L92
                    android.support.v4.media.session.MediaSessionCompat$Token r4 = r0.f29238b     // Catch: android.os.BadParcelableException -> L92
                    android.support.v4.media.session.b r5 = r4.a()     // Catch: android.os.BadParcelableException -> L92
                    java.lang.String r2 = "android.support.v4.media.session.EXTRA_BINDER"
                    if (r5 != 0) goto L25
                    r5 = r1
                    goto L29
                L25:
                    android.os.IBinder r5 = r5.asBinder()     // Catch: android.os.BadParcelableException -> L92
                L29:
                    r3.putBinder(r2, r5)     // Catch: android.os.BadParcelableException -> L92
                    java.lang.Object r5 = r4.f29227a     // Catch: android.os.BadParcelableException -> L92
                    monitor-enter(r5)     // Catch: android.os.BadParcelableException -> L92
                    x5.d r4 = r4.f29230d     // Catch: java.lang.Throwable -> L3a
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L3a
                    p471x5.a.b(r3, r4)     // Catch: android.os.BadParcelableException -> L92
                    r4 = 0
                    r6.send(r4, r3)     // Catch: android.os.BadParcelableException -> L92
                    goto L92
                L3a:
                    r3 = move-exception
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L3a
                    throw r3     // Catch: android.os.BadParcelableException -> L92
                L3d:
                    java.lang.String r6 = "android.support.v4.media.session.command.ADD_QUEUE_ITEM"
                    boolean r6 = r4.equals(r6)     // Catch: android.os.BadParcelableException -> L92
                    if (r6 == 0) goto L53
                    android.support.v4.media.session.MediaSessionCompat$a r3 = r3.f29236a     // Catch: android.os.BadParcelableException -> L92
                    java.lang.String r4 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
                    android.os.Parcelable r4 = r5.getParcelable(r4)     // Catch: android.os.BadParcelableException -> L92
                    android.support.v4.media.MediaDescriptionCompat r4 = (android.support.v4.media.MediaDescriptionCompat) r4     // Catch: android.os.BadParcelableException -> L92
                    r3.getClass()     // Catch: android.os.BadParcelableException -> L92
                    goto L92
                L53:
                    java.lang.String r6 = "android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT"
                    boolean r6 = r4.equals(r6)     // Catch: android.os.BadParcelableException -> L92
                    if (r6 == 0) goto L6e
                    android.support.v4.media.session.MediaSessionCompat$a r3 = r3.f29236a     // Catch: android.os.BadParcelableException -> L92
                    java.lang.String r4 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
                    android.os.Parcelable r4 = r5.getParcelable(r4)     // Catch: android.os.BadParcelableException -> L92
                    android.support.v4.media.MediaDescriptionCompat r4 = (android.support.v4.media.MediaDescriptionCompat) r4     // Catch: android.os.BadParcelableException -> L92
                    java.lang.String r4 = "android.support.v4.media.session.command.ARGUMENT_INDEX"
                    r5.getInt(r4)     // Catch: android.os.BadParcelableException -> L92
                    r3.getClass()     // Catch: android.os.BadParcelableException -> L92
                    goto L92
                L6e:
                    java.lang.String r6 = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM"
                    boolean r6 = r4.equals(r6)     // Catch: android.os.BadParcelableException -> L92
                    if (r6 == 0) goto L84
                    android.support.v4.media.session.MediaSessionCompat$a r3 = r3.f29236a     // Catch: android.os.BadParcelableException -> L92
                    java.lang.String r4 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
                    android.os.Parcelable r4 = r5.getParcelable(r4)     // Catch: android.os.BadParcelableException -> L92
                    android.support.v4.media.MediaDescriptionCompat r4 = (android.support.v4.media.MediaDescriptionCompat) r4     // Catch: android.os.BadParcelableException -> L92
                    r3.getClass()     // Catch: android.os.BadParcelableException -> L92
                    goto L92
                L84:
                    java.lang.String r5 = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT"
                    boolean r4 = r4.equals(r5)     // Catch: android.os.BadParcelableException -> L92
                    if (r4 == 0) goto L8d
                    goto L92
                L8d:
                    android.support.v4.media.session.MediaSessionCompat$a r3 = r3.f29236a     // Catch: android.os.BadParcelableException -> L92
                    r3.getClass()     // Catch: android.os.BadParcelableException -> L92
                L92:
                    r0.a(r1)
                L95:
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(java.lang.String r5, android.os.Bundle r6) {
                    r4 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r4.a()
                    if (r0 != 0) goto L8
                    goto Leb
                L8:
                    android.support.v4.media.session.MediaSessionCompat.a(r6)
                    java.lang.String r1 = "android.support.v4.media.session.action.PLAY_FROM_URI"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    java.lang.String r2 = "android.support.v4.media.session.action.ARGUMENT_URI"
                    java.lang.String r3 = "android.support.v4.media.session.action.ARGUMENT_EXTRAS"
                    android.support.v4.media.session.MediaSessionCompat$a r4 = r4.f29236a
                    if (r1 == 0) goto L2b
                    android.os.Parcelable r5 = r6.getParcelable(r2)     // Catch: android.os.BadParcelableException -> Le7
                    android.net.Uri r5 = (android.net.Uri) r5     // Catch: android.os.BadParcelableException -> Le7
                    android.os.Bundle r5 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> Le7
                    android.support.v4.media.session.MediaSessionCompat.a(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                L2b:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto L38
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                L38:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto L51
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"
                    r6.getString(r5)     // Catch: android.os.BadParcelableException -> Le7
                    android.os.Bundle r5 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> Le7
                    android.support.v4.media.session.MediaSessionCompat.a(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                L51:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE_FROM_SEARCH"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto L6a
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_QUERY"
                    r6.getString(r5)     // Catch: android.os.BadParcelableException -> Le7
                    android.os.Bundle r5 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> Le7
                    android.support.v4.media.session.MediaSessionCompat.a(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                L6a:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE_FROM_URI"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto L83
                    android.os.Parcelable r5 = r6.getParcelable(r2)     // Catch: android.os.BadParcelableException -> Le7
                    android.net.Uri r5 = (android.net.Uri) r5     // Catch: android.os.BadParcelableException -> Le7
                    android.os.Bundle r5 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> Le7
                    android.support.v4.media.session.MediaSessionCompat.a(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                L83:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_CAPTIONING_ENABLED"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto L94
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"
                    r6.getBoolean(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                L94:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_REPEAT_MODE"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto La5
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"
                    r6.getInt(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                La5:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_SHUFFLE_MODE"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto Lb6
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"
                    r6.getInt(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                Lb6:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_RATING"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto Ld1
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_RATING"
                    android.os.Parcelable r5 = r6.getParcelable(r5)     // Catch: android.os.BadParcelableException -> Le7
                    android.support.v4.media.RatingCompat r5 = (android.support.v4.media.RatingCompat) r5     // Catch: android.os.BadParcelableException -> Le7
                    android.os.Bundle r5 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> Le7
                    android.support.v4.media.session.MediaSessionCompat.a(r5)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                Ld1:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_PLAYBACK_SPEED"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> Le7
                    if (r1 == 0) goto Le4
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED"
                    r1 = 1065353216(0x3f800000, float:1.0)
                    r6.getFloat(r5, r1)     // Catch: android.os.BadParcelableException -> Le7
                    r4.getClass()     // Catch: android.os.BadParcelableException -> Le7
                    goto Le7
                Le4:
                    r4.a(r5)     // Catch: android.os.BadParcelableException -> Le7
                Le7:
                    r4 = 0
                    r0.a(r4)
                Leb:
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.getClass()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(android.content.Intent r4) {
                    r3 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r3.a()
                    if (r0 != 0) goto L7
                    goto L1a
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r3.f29236a
                    boolean r1 = r1.b(r4)
                    r2 = 0
                    r0.a(r2)
                    if (r1 != 0) goto L1c
                    boolean r3 = super.onMediaButtonEvent(r4)
                    if (r3 == 0) goto L1a
                    goto L1c
                L1a:
                    r3 = 0
                    return r3
                L1c:
                    r3 = 1
                    return r3
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.c()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.d()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(java.lang.String r1, android.os.Bundle r2) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(java.lang.String r1, android.os.Bundle r2) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromUri(android.net.Uri r1, android.os.Bundle r2) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepare() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.getClass()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromMediaId(java.lang.String r1, android.os.Bundle r2) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromSearch(java.lang.String r1, android.os.Bundle r2) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromUri(android.net.Uri r1, android.os.Bundle r2) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.getClass()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long r2) {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.e(r2)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetPlaybackSpeed(float r1) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(android.media.Rating r6) {
                    r5 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r5.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    r1 = 0
                    if (r6 == 0) goto L83
                    int r2 = android.support.v4.media.RatingCompat.b.b(r6)
                    boolean r3 = android.support.v4.media.RatingCompat.b.e(r6)
                    if (r3 == 0) goto L75
                    r3 = 1065353216(0x3f800000, float:1.0)
                    r4 = 0
                    switch(r2) {
                        case 1: goto L66;
                        case 2: goto L57;
                        case 3: goto L32;
                        case 4: goto L32;
                        case 5: goto L32;
                        case 6: goto L1c;
                        default: goto L1a;
                    }
                L1a:
                    goto L83
                L1c:
                    float r6 = android.support.v4.media.RatingCompat.b.a(r6)
                    int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                    if (r2 < 0) goto L80
                    r2 = 1120403456(0x42c80000, float:100.0)
                    int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                    if (r2 <= 0) goto L2b
                    goto L80
                L2b:
                    android.support.v4.media.RatingCompat r1 = new android.support.v4.media.RatingCompat
                    r2 = 6
                    r1.<init>(r2, r6)
                    goto L80
                L32:
                    float r6 = android.support.v4.media.RatingCompat.b.c(r6)
                    r3 = 3
                    if (r2 == r3) goto L46
                    r3 = 4
                    if (r2 == r3) goto L43
                    r3 = 5
                    if (r2 == r3) goto L40
                    goto L80
                L40:
                    r3 = 1084227584(0x40a00000, float:5.0)
                    goto L48
                L43:
                    r3 = 1082130432(0x40800000, float:4.0)
                    goto L48
                L46:
                    r3 = 1077936128(0x40400000, float:3.0)
                L48:
                    int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                    if (r4 < 0) goto L80
                    int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                    if (r3 <= 0) goto L51
                    goto L80
                L51:
                    android.support.v4.media.RatingCompat r1 = new android.support.v4.media.RatingCompat
                    r1.<init>(r2, r6)
                    goto L80
                L57:
                    boolean r6 = android.support.v4.media.RatingCompat.b.f(r6)
                    android.support.v4.media.RatingCompat r1 = new android.support.v4.media.RatingCompat
                    if (r6 == 0) goto L60
                    goto L61
                L60:
                    r3 = r4
                L61:
                    r6 = 2
                    r1.<init>(r6, r3)
                    goto L80
                L66:
                    boolean r6 = android.support.v4.media.RatingCompat.b.d(r6)
                    android.support.v4.media.RatingCompat r1 = new android.support.v4.media.RatingCompat
                    if (r6 == 0) goto L6f
                    goto L70
                L6f:
                    r3 = r4
                L70:
                    r6 = 1
                    r1.<init>(r6, r3)
                    goto L80
                L75:
                    switch(r2) {
                        case 1: goto L79;
                        case 2: goto L79;
                        case 3: goto L79;
                        case 4: goto L79;
                        case 5: goto L79;
                        case 6: goto L79;
                        default: goto L78;
                    }
                L78:
                    goto L80
                L79:
                    android.support.v4.media.RatingCompat r1 = new android.support.v4.media.RatingCompat
                    r6 = -1082130432(0xffffffffbf800000, float:-1.0)
                    r1.<init>(r2, r6)
                L80:
                    r1.getClass()
                L83:
                    android.support.v4.media.session.MediaSessionCompat$a r5 = r5.f29236a
                    r5.getClass()
                    r5 = 0
                    r0.a(r5)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.f()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.g()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long r1) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r1 = r0.a()
                    if (r1 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r0 = r0.f29236a
                    r0.getClass()
                    r0 = 0
                    r1.a(r0)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$c r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29236a
                    r1.getClass()
                    r1 = 0
                    r0.a(r1)
                    return
            }
        }

        public a() {
                r2 = this;
                r2.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r2.f29231a = r0
                android.support.v4.media.session.MediaSessionCompat$a$b r0 = new android.support.v4.media.session.MediaSessionCompat$a$b
                r0.<init>(r2)
                r2.f29232b = r0
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r1 = 0
                r0.<init>(r1)
                r2.f29233c = r0
                return
        }

        public void a(java.lang.String r1) {
                r0 = this;
                return
        }

        public boolean b(android.content.Intent r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        public void c() {
                r0 = this;
                return
        }

        public void d() {
                r0 = this;
                return
        }

        public void e(long r1) {
                r0 = this;
                return
        }

        public void f() {
                r0 = this;
                return
        }

        public void g() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(p449w3.a r1);

        android.support.v4.media.session.MediaSessionCompat.a getCallback();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements android.support.v4.media.session.MediaSessionCompat.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.session.MediaSession f29237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.support.v4.media.session.MediaSessionCompat.Token f29238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Object f29239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.os.RemoteCallbackList<android.support.v4.media.session.a> f29241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.support.v4.media.session.PlaybackStateCompat f29242f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.support.v4.media.MediaMetadataCompat f29243g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public android.support.v4.media.session.MediaSessionCompat.a f29244h;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.support.v4.media.session.b.a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ android.support.v4.media.session.MediaSessionCompat.d f29245g;

            public a(android.support.v4.media.session.MediaSessionCompat.d r1) {
                    r0 = this;
                    r0.f29245g = r1
                    r0.<init>()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaSession"
                    r0.attachInterface(r0, r1)
                    return
            }

            @Override // android.support.v4.media.session.b
            public final long D() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void D2(int r1, int r2) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void F2() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void K(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void N(android.net.Uri r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final boolean S0(android.view.KeyEvent r1) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void X0(android.support.v4.media.RatingCompat r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void X1(android.support.v4.media.session.a r5) {
                    r4 = this;
                    android.support.v4.media.session.MediaSessionCompat$d r0 = r4.f29245g
                    boolean r0 = r0.f29240d
                    if (r0 == 0) goto L7
                    return
                L7:
                    int r0 = android.os.Binder.getCallingPid()
                    int r1 = android.os.Binder.getCallingUid()
                    w3.a r2 = new w3.a
                    java.lang.String r3 = "android.media.session.MediaController"
                    r2.<init>(r3, r0, r1)
                    android.support.v4.media.session.MediaSessionCompat$d r0 = r4.f29245g
                    android.os.RemoteCallbackList<android.support.v4.media.session.a> r0 = r0.f29241e
                    r0.register(r5, r2)
                    android.support.v4.media.session.MediaSessionCompat$d r4 = r4.f29245g
                    java.lang.Object r4 = r4.f29239c
                    monitor-enter(r4)
                    monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
                    return
                L24:
                    r5 = move-exception
                    monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
                    throw r5
            }

            @Override // android.support.v4.media.session.b
            public final android.app.PendingIntent Z() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void Z0(android.support.v4.media.MediaDescriptionCompat r1, int r2) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void a3(boolean r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void b2(android.support.v4.media.RatingCompat r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void c0() {
                    r0 = this;
                    return
            }

            @Override // android.support.v4.media.session.b
            public final void f2(android.support.v4.media.MediaDescriptionCompat r1) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final boolean g2() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final android.support.v4.media.MediaMetadataCompat getMetadata() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final android.support.v4.media.session.PlaybackStateCompat getPlaybackState() {
                    r28 = this;
                    r0 = r28
                    android.support.v4.media.session.MediaSessionCompat$d r0 = r0.f29245g
                    android.support.v4.media.session.PlaybackStateCompat r1 = r0.f29242f
                    android.support.v4.media.MediaMetadataCompat r0 = r0.f29243g
                    if (r1 == 0) goto L85
                    long r2 = r1.f29252b
                    r4 = -1
                    int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r6 != 0) goto L14
                    goto L85
                L14:
                    r6 = 3
                    int r7 = r1.f29251a
                    if (r7 == r6) goto L1f
                    r6 = 4
                    if (r7 == r6) goto L1f
                    r6 = 5
                    if (r7 != r6) goto L85
                L1f:
                    long r6 = r1.f29258h
                    r8 = 0
                    int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    if (r10 <= 0) goto L85
                    long r22 = android.os.SystemClock.elapsedRealtime()
                    long r6 = r22 - r6
                    float r6 = (float) r6
                    float r7 = r1.f29254d
                    float r7 = r7 * r6
                    long r6 = (long) r7
                    long r6 = r6 + r2
                    if (r0 == 0) goto L43
                    android.os.Bundle r0 = r0.f29199a
                    java.lang.String r2 = "android.media.metadata.DURATION"
                    boolean r3 = r0.containsKey(r2)
                    if (r3 == 0) goto L43
                    long r4 = r0.getLong(r2, r8)
                L43:
                    int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                    if (r0 < 0) goto L4d
                    int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                    if (r0 <= 0) goto L4d
                    r13 = r4
                    goto L54
                L4d:
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    if (r0 >= 0) goto L53
                    r13 = r8
                    goto L54
                L53:
                    r13 = r6
                L54:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    java.util.ArrayList r2 = r1.f29259j
                    if (r2 == 0) goto L60
                    r0.addAll(r2)
                L60:
                    android.support.v4.media.session.PlaybackStateCompat r11 = new android.support.v4.media.session.PlaybackStateCompat
                    long r2 = r1.f29260k
                    android.os.Bundle r4 = r1.l
                    int r12 = r1.f29251a
                    long r5 = r1.f29253c
                    float r7 = r1.f29254d
                    long r8 = r1.f29255e
                    int r10 = r1.f29256f
                    java.lang.CharSequence r1 = r1.f29257g
                    r24 = r0
                    r21 = r1
                    r25 = r2
                    r27 = r4
                    r15 = r5
                    r17 = r7
                    r18 = r8
                    r20 = r10
                    r11.<init>(r12, r13, r15, r17, r18, r20, r21, r22, r24, r25, r27)
                    r1 = r11
                L85:
                    return r1
            }

            @Override // android.support.v4.media.session.b
            public final void getRepeatMode() {
                    r0 = this;
                    return
            }

            @Override // android.support.v4.media.session.b
            public final void getShuffleMode() {
                    r0 = this;
                    return
            }

            @Override // android.support.v4.media.session.b
            public final java.lang.String getTag() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void h2(android.support.v4.media.MediaDescriptionCompat r1) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void i1(int r1) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void j(float r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void j2(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void next() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void o1(java.lang.String r1, android.os.Bundle r2, android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper r3) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void pause() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void play() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void prepare() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void previous() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void q0(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void q2(int r1, int r2) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void q3() {
                    r0 = this;
                    return
            }

            @Override // android.support.v4.media.session.b
            public final void r() {
                    r0 = this;
                    return
            }

            @Override // android.support.v4.media.session.b
            public final android.os.Bundle r0() {
                    r0 = this;
                    r0 = 0
                    return r0
            }

            @Override // android.support.v4.media.session.b
            public final void seekTo(long r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void setRepeatMode(int r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void setShuffleMode(int r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void stop() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void t() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final android.os.Bundle u() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void u0(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final java.lang.String v() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void v0(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final java.lang.CharSequence v2() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final android.support.v4.media.session.ParcelableVolumeInfo v3() {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void w2(android.support.v4.media.session.a r2) {
                    r1 = this;
                    android.support.v4.media.session.MediaSessionCompat$d r0 = r1.f29245g
                    android.os.RemoteCallbackList<android.support.v4.media.session.a> r0 = r0.f29241e
                    r0.unregister(r2)
                    android.os.Binder.getCallingPid()
                    android.os.Binder.getCallingUid()
                    android.support.v4.media.session.MediaSessionCompat$d r1 = r1.f29245g
                    java.lang.Object r1 = r1.f29239c
                    monitor-enter(r1)
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                    return
                L14:
                    r2 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                    throw r2
            }

            @Override // android.support.v4.media.session.b
            public final void x1(long r1) {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final void z0(android.net.Uri r1, android.os.Bundle r2) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }
        }

        public c(android.content.Context r5) {
                r4 = this;
                r4.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r4.f29239c = r0
                r0 = 0
                r4.f29240d = r0
                android.os.RemoteCallbackList r0 = new android.os.RemoteCallbackList
                r0.<init>()
                r4.f29241e = r0
                android.media.session.MediaSession r5 = r4.b(r5)
                r4.f29237a = r5
                android.support.v4.media.session.MediaSessionCompat$Token r0 = new android.support.v4.media.session.MediaSessionCompat$Token
                android.media.session.MediaSession$Token r1 = r5.getSessionToken()
                android.support.v4.media.session.MediaSessionCompat$c$a r2 = new android.support.v4.media.session.MediaSessionCompat$c$a
                r3 = r4
                android.support.v4.media.session.MediaSessionCompat$d r3 = (android.support.v4.media.session.MediaSessionCompat.d) r3
                r2.<init>(r3)
                r0.<init>(r1, r2)
                r4.f29238b = r0
                r4 = 3
                r5.setFlags(r4)
                return
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void a(p449w3.a r1) {
                r0 = this;
                java.lang.Object r0 = r0.f29239c
                monitor-enter(r0)
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
                return
            L5:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
                throw r1
        }

        public android.media.session.MediaSession b(android.content.Context r2) {
                r1 = this;
                android.media.session.MediaSession r1 = new android.media.session.MediaSession
                java.lang.String r0 = "CastMediaSession"
                r1.<init>(r2, r0)
                return r1
        }

        public final void c(android.support.v4.media.session.MediaSessionCompat.a r4, android.os.Handler r5) {
                r3 = this;
                java.lang.Object r0 = r3.f29239c
                monitor-enter(r0)
                r3.f29244h = r4     // Catch: java.lang.Throwable -> L3b
                android.media.session.MediaSession r1 = r3.f29237a     // Catch: java.lang.Throwable -> L3b
                if (r4 != 0) goto Lb
                r2 = 0
                goto Ld
            Lb:
                android.support.v4.media.session.MediaSessionCompat$a$b r2 = r4.f29232b     // Catch: java.lang.Throwable -> L3b
            Ld:
                r1.setCallback(r2, r5)     // Catch: java.lang.Throwable -> L3b
                if (r4 == 0) goto L39
                java.lang.Object r1 = r4.f29231a     // Catch: java.lang.Throwable -> L3b
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L3b
                java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L25
                r2.<init>(r3)     // Catch: java.lang.Throwable -> L25
                r4.f29233c = r2     // Catch: java.lang.Throwable -> L25
                android.support.v4.media.session.MediaSessionCompat$a$a r3 = r4.f29234d     // Catch: java.lang.Throwable -> L25
                r2 = 0
                if (r3 == 0) goto L27
                r3.removeCallbacksAndMessages(r2)     // Catch: java.lang.Throwable -> L25
                goto L27
            L25:
                r3 = move-exception
                goto L37
            L27:
                if (r5 != 0) goto L2a
                goto L33
            L2a:
                android.support.v4.media.session.MediaSessionCompat$a$a r2 = new android.support.v4.media.session.MediaSessionCompat$a$a     // Catch: java.lang.Throwable -> L25
                android.os.Looper r3 = r5.getLooper()     // Catch: java.lang.Throwable -> L25
                r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L25
            L33:
                r4.f29234d = r2     // Catch: java.lang.Throwable -> L25
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L25
                goto L39
            L37:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L25
                throw r3     // Catch: java.lang.Throwable -> L3b
            L39:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
                return
            L3b:
                r3 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
                throw r3
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final android.support.v4.media.session.MediaSessionCompat.a getCallback() {
                r1 = this;
                java.lang.Object r0 = r1.f29239c
                monitor-enter(r0)
                android.support.v4.media.session.MediaSessionCompat$a r1 = r1.f29244h     // Catch: java.lang.Throwable -> L7
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                return r1
            L7:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends android.support.v4.media.session.MediaSessionCompat.c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends android.support.v4.media.session.MediaSessionCompat.d {
        @Override // android.support.v4.media.session.MediaSessionCompat.c, android.support.v4.media.session.MediaSessionCompat.b
        public final void a(p449w3.a r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends android.support.v4.media.session.MediaSessionCompat.e {
        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public final android.media.session.MediaSession b(android.content.Context r3) {
                r2 = this;
                android.media.session.MediaSession r2 = new android.media.session.MediaSession
                java.lang.String r0 = "CastMediaSession"
                r1 = 0
                r2.<init>(r3, r0, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a();
    }

    public MediaSessionCompat(android.content.Context r6, android.content.ComponentName r7, android.app.PendingIntent r8) {
            r5 = this;
            r5.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f29223c = r0
            if (r6 == 0) goto Lb7
            java.lang.String r0 = "CastMediaSession"
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Laf
            r0 = 1
            java.lang.String r1 = "android.intent.action.MEDIA_BUTTON"
            r2 = 0
            if (r7 != 0) goto L4d
            int r7 = p489y3.a.f84823a
            android.content.Intent r7 = new android.content.Intent
            r7.<init>(r1)
            java.lang.String r3 = r6.getPackageName()
            r7.setPackage(r3)
            android.content.pm.PackageManager r3 = r6.getPackageManager()
            java.util.List r7 = r3.queryBroadcastReceivers(r7, r2)
            int r3 = r7.size()
            if (r3 != r0) goto L49
            java.lang.Object r7 = r7.get(r2)
            android.content.pm.ResolveInfo r7 = (android.content.pm.ResolveInfo) r7
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.pm.ActivityInfo r7 = r7.activityInfo
            java.lang.String r4 = r7.packageName
            java.lang.String r7 = r7.name
            r3.<init>(r4, r7)
            r7 = r3
            goto L4d
        L49:
            r7.size()
            r7 = 0
        L4d:
            if (r7 == 0) goto L67
            if (r8 != 0) goto L67
            android.content.Intent r8 = new android.content.Intent
            r8.<init>(r1)
            r8.setComponent(r7)
            int r7 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r7 < r1) goto L62
            r7 = 33554432(0x2000000, float:9.403955E-38)
            goto L63
        L62:
            r7 = r2
        L63:
            android.app.PendingIntent r8 = android.app.PendingIntent.getBroadcast(r6, r2, r8, r7)
        L67:
            android.support.v4.media.session.MediaSessionCompat$f r7 = new android.support.v4.media.session.MediaSessionCompat$f
            r7.<init>(r6)
            r5.f29221a = r7
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 == 0) goto L7b
            android.os.Looper r2 = android.os.Looper.myLooper()
            goto L7f
        L7b:
            android.os.Looper r2 = android.os.Looper.getMainLooper()
        L7f:
            r1.<init>(r2)
            android.support.v4.media.session.c r2 = new android.support.v4.media.session.c
            r2.<init>()
            r5.c(r2, r1)
            android.media.session.MediaSession r7 = r7.f29237a
            r7.setMediaButtonReceiver(r8)
            android.support.v4.media.session.MediaControllerCompat r7 = new android.support.v4.media.session.MediaControllerCompat
            r7.<init>(r6, r5)
            r5.f29222b = r7
            int r5 = android.support.v4.media.session.MediaSessionCompat.f29220d
            if (r5 != 0) goto Lae
            android.content.res.Resources r5 = r6.getResources()
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            r6 = 1134559232(0x43a00000, float:320.0)
            float r5 = android.util.TypedValue.applyDimension(r0, r6, r5)
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 + r6
            int r5 = (int) r5
            android.support.v4.media.session.MediaSessionCompat.f29220d = r5
        Lae:
            return
        Laf:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "tag must not be null or empty"
            r5.<init>(r6)
            throw r5
        Lb7:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "context must not be null"
            r5.<init>(r6)
            throw r5
    }

    public static void a(android.os.Bundle r1) {
            if (r1 == 0) goto Lb
            java.lang.Class<android.support.v4.media.session.MediaSessionCompat> r0 = android.support.v4.media.session.MediaSessionCompat.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1.setClassLoader(r0)
        Lb:
            return
    }

    public final void b(boolean r2) {
            r1 = this;
            android.support.v4.media.session.MediaSessionCompat$f r0 = r1.f29221a
            android.media.session.MediaSession r0 = r0.f29237a
            r0.setActive(r2)
            java.util.ArrayList<android.support.v4.media.session.MediaSessionCompat$g> r1 = r1.f29223c
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r1.next()
            android.support.v4.media.session.MediaSessionCompat$g r2 = (android.support.v4.media.session.MediaSessionCompat.g) r2
            r2.a()
            goto Ld
        L1d:
            return
    }

    public final void c(android.support.v4.media.session.MediaSessionCompat.a r1, android.os.Handler r2) {
            r0 = this;
            android.support.v4.media.session.MediaSessionCompat$f r0 = r0.f29221a
            if (r1 != 0) goto L9
            r1 = 0
            r0.c(r1, r1)
            return
        L9:
            if (r2 == 0) goto Lc
            goto L11
        Lc:
            android.os.Handler r2 = new android.os.Handler
            r2.<init>()
        L11:
            r0.c(r1, r2)
            return
    }

    public final void d(android.support.v4.media.MediaMetadataCompat r3) {
            r2 = this;
            android.support.v4.media.session.MediaSessionCompat$f r2 = r2.f29221a
            r2.f29243g = r3
            android.media.MediaMetadata r0 = r3.f29200b
            if (r0 != 0) goto L20
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1 = 0
            r3.writeToParcel(r0, r1)
            r0.setDataPosition(r1)
            android.os.Parcelable$Creator r1 = android.media.MediaMetadata.CREATOR
            java.lang.Object r1 = r1.createFromParcel(r0)
            android.media.MediaMetadata r1 = (android.media.MediaMetadata) r1
            r3.f29200b = r1
            r0.recycle()
        L20:
            android.media.MediaMetadata r3 = r3.f29200b
            android.media.session.MediaSession r2 = r2.f29237a
            r2.setMetadata(r3)
            return
    }
}
