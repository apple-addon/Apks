package p360ra;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf f74894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f74895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf f74896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf f74897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf f74898e;

    public a() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public a(int r6) {
            r5 = this;
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r6 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r1 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r2 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.None
            java.lang.String r3 = "state"
            kotlin.jvm.internal.l.g(r6, r3)
            java.lang.String r3 = "repeatMode"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "shuffleMode"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "autoPlayMode"
            kotlin.jvm.internal.l.g(r2, r3)
            r5.<init>()
            r5.f74894a = r6
            r3 = 0
            r5.f74895b = r3
            r5.f74896c = r0
            r5.f74897d = r1
            r5.f74898e = r2
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p360ra.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ra.a r8 = (p360ra.a) r8
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = r7.f74894a
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r3 = r8.f74894a
            if (r1 == r3) goto L13
            return r2
        L13:
            double r3 = r7.f74895b
            double r5 = r8.f74895b
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L1e
            return r2
        L1e:
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r1 = r7.f74896c
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r3 = r8.f74896c
            if (r1 == r3) goto L25
            return r2
        L25:
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r1 = r7.f74897d
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r3 = r8.f74897d
            if (r1 == r3) goto L2c
            return r2
        L2c:
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r7 = r7.f74898e
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r8 = r8.f74898e
            if (r7 == r8) goto L33
            return r2
        L33:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = r3.f74894a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            double r1 = r3.f74895b
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = r3.f74896c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r1 = r3.f74897d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r3 = r3.f74898e
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = r5.f74894a
            double r1 = r5.f74895b
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r3 = r5.f74896c
            java.lang.String r3 = r3.name()
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r5 = r5.f74897d
            java.lang.String r5 = r5.name()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r0 = " rate:"
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = " repeat:"
            r4.append(r0)
            java.lang.String r0 = " shuffle:"
            java.lang.String r5 = F9.k.c(r4, r3, r0, r5)
            return r5
    }
}
