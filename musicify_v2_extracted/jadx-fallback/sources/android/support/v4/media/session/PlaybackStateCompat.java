package android.support.v4.media.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.session.PlaybackStateCompat> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f29254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f29255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.CharSequence f29257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f29258h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f29259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f29260k;
    public final android.os.Bundle l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.media.session.PlaybackState f29261x;

    /* JADX INFO: compiled from: MusicApp */
    public static final class CustomAction implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.PlaybackStateCompat.CustomAction> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f29262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.CharSequence f29263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Bundle f29265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.media.session.PlaybackState.CustomAction f29266e;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<android.support.v4.media.session.PlaybackStateCompat.CustomAction> {
            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.PlaybackStateCompat.CustomAction createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    android.support.v4.media.session.PlaybackStateCompat$CustomAction r0 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final android.support.v4.media.session.PlaybackStateCompat.CustomAction[] newArray(int r1) {
                    r0 = this;
                    android.support.v4.media.session.PlaybackStateCompat$CustomAction[] r0 = new android.support.v4.media.session.PlaybackStateCompat.CustomAction[r1]
                    return r0
            }
        }

        static {
                android.support.v4.media.session.PlaybackStateCompat$CustomAction$a r0 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction$a
                r0.<init>()
                android.support.v4.media.session.PlaybackStateCompat.CustomAction.CREATOR = r0
                return
        }

        public CustomAction(android.os.Parcel r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = r2.readString()
                r1.f29262a = r0
                android.os.Parcelable$Creator r0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
                java.lang.Object r0 = r0.createFromParcel(r2)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r1.f29263b = r0
                int r0 = r2.readInt()
                r1.f29264c = r0
                java.lang.Class<android.support.v4.media.session.MediaSessionCompat> r0 = android.support.v4.media.session.MediaSessionCompat.class
                java.lang.ClassLoader r0 = r0.getClassLoader()
                android.os.Bundle r2 = r2.readBundle(r0)
                r1.f29265d = r2
                return
        }

        public CustomAction(java.lang.String r1, java.lang.CharSequence r2, int r3, android.os.Bundle r4) {
                r0 = this;
                r0.<init>()
                r0.f29262a = r1
                r0.f29263b = r2
                r0.f29264c = r3
                r0.f29265d = r4
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Action:mName='"
                r0.<init>(r1)
                java.lang.CharSequence r1 = r2.f29263b
                r0.append(r1)
                java.lang.String r1 = ", mIcon="
                r0.append(r1)
                int r1 = r2.f29264c
                r0.append(r1)
                java.lang.String r1 = ", mExtras="
                r0.append(r1)
                android.os.Bundle r2 = r2.f29265d
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                java.lang.String r0 = r1.f29262a
                r2.writeString(r0)
                java.lang.CharSequence r0 = r1.f29263b
                android.text.TextUtils.writeToParcel(r0, r2, r3)
                int r3 = r1.f29264c
                r2.writeInt(r3)
                android.os.Bundle r1 = r1.f29265d
                r2.writeBundle(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<android.support.v4.media.session.PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.session.PlaybackStateCompat createFromParcel(android.os.Parcel r1) {
                r0 = this;
                android.support.v4.media.session.PlaybackStateCompat r0 = new android.support.v4.media.session.PlaybackStateCompat
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.session.PlaybackStateCompat[] newArray(int r1) {
                r0 = this;
                android.support.v4.media.session.PlaybackStateCompat[] r0 = new android.support.v4.media.session.PlaybackStateCompat[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(android.media.session.PlaybackState.Builder r0, android.media.session.PlaybackState.CustomAction r1) {
                r0.addCustomAction(r1)
                return
        }

        public static android.media.session.PlaybackState.CustomAction b(android.media.session.PlaybackState.CustomAction.Builder r0) {
                android.media.session.PlaybackState$CustomAction r0 = r0.build()
                return r0
        }

        public static android.media.session.PlaybackState c(android.media.session.PlaybackState.Builder r0) {
                android.media.session.PlaybackState r0 = r0.build()
                return r0
        }

        public static android.media.session.PlaybackState.Builder d() {
                android.media.session.PlaybackState$Builder r0 = new android.media.session.PlaybackState$Builder
                r0.<init>()
                return r0
        }

        public static android.media.session.PlaybackState.CustomAction.Builder e(java.lang.String r1, java.lang.CharSequence r2, int r3) {
                android.media.session.PlaybackState$CustomAction$Builder r0 = new android.media.session.PlaybackState$CustomAction$Builder
                r0.<init>(r1, r2, r3)
                return r0
        }

        public static java.lang.String f(android.media.session.PlaybackState.CustomAction r0) {
                java.lang.String r0 = r0.getAction()
                return r0
        }

        public static long g(android.media.session.PlaybackState r2) {
                long r0 = r2.getActions()
                return r0
        }

        public static long h(android.media.session.PlaybackState r2) {
                long r0 = r2.getActiveQueueItemId()
                return r0
        }

        public static long i(android.media.session.PlaybackState r2) {
                long r0 = r2.getBufferedPosition()
                return r0
        }

        public static java.util.List<android.media.session.PlaybackState.CustomAction> j(android.media.session.PlaybackState r0) {
                java.util.List r0 = r0.getCustomActions()
                return r0
        }

        public static java.lang.CharSequence k(android.media.session.PlaybackState r0) {
                java.lang.CharSequence r0 = r0.getErrorMessage()
                return r0
        }

        public static android.os.Bundle l(android.media.session.PlaybackState.CustomAction r0) {
                android.os.Bundle r0 = r0.getExtras()
                return r0
        }

        public static int m(android.media.session.PlaybackState.CustomAction r0) {
                int r0 = r0.getIcon()
                return r0
        }

        public static long n(android.media.session.PlaybackState r2) {
                long r0 = r2.getLastPositionUpdateTime()
                return r0
        }

        public static java.lang.CharSequence o(android.media.session.PlaybackState.CustomAction r0) {
                java.lang.CharSequence r0 = r0.getName()
                return r0
        }

        public static float p(android.media.session.PlaybackState r0) {
                float r0 = r0.getPlaybackSpeed()
                return r0
        }

        public static long q(android.media.session.PlaybackState r2) {
                long r0 = r2.getPosition()
                return r0
        }

        public static int r(android.media.session.PlaybackState r0) {
                int r0 = r0.getState()
                return r0
        }

        public static void s(android.media.session.PlaybackState.Builder r0, long r1) {
                r0.setActions(r1)
                return
        }

        public static void t(android.media.session.PlaybackState.Builder r0, long r1) {
                r0.setActiveQueueItemId(r1)
                return
        }

        public static void u(android.media.session.PlaybackState.Builder r0, long r1) {
                r0.setBufferedPosition(r1)
                return
        }

        public static void v(android.media.session.PlaybackState.Builder r0, java.lang.CharSequence r1) {
                r0.setErrorMessage(r1)
                return
        }

        public static void w(android.media.session.PlaybackState.CustomAction.Builder r0, android.os.Bundle r1) {
                r0.setExtras(r1)
                return
        }

        public static void x(android.media.session.PlaybackState.Builder r0, int r1, long r2, float r4, long r5) {
                r0.setState(r1, r2, r4, r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static android.os.Bundle a(android.media.session.PlaybackState r0) {
                android.os.Bundle r0 = r0.getExtras()
                return r0
        }

        public static void b(android.media.session.PlaybackState.Builder r0, android.os.Bundle r1) {
                r0.setExtras(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f29267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f29269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f29270d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f29271e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f29272f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f29273g;

        public d() {
                r2 = this;
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f29267a = r0
                r0 = -1
                r2.f29273g = r0
                return
        }

        public final android.support.v4.media.session.PlaybackStateCompat a() {
                r17 = this;
                r0 = r17
                android.support.v4.media.session.PlaybackStateCompat r1 = new android.support.v4.media.session.PlaybackStateCompat
                r2 = r1
                int r1 = r0.f29268b
                r4 = r2
                long r2 = r0.f29269c
                float r6 = r0.f29270d
                long r7 = r0.f29271e
                long r11 = r0.f29272f
                java.util.ArrayList r13 = r0.f29267a
                long r14 = r0.f29273g
                r9 = 0
                r10 = 0
                r0 = r4
                r4 = 0
                r16 = 0
                r0.<init>(r1, r2, r4, r6, r7, r9, r10, r11, r13, r14, r16)
                return r0
        }
    }

    static {
            android.support.v4.media.session.PlaybackStateCompat$a r0 = new android.support.v4.media.session.PlaybackStateCompat$a
            r0.<init>()
            android.support.v4.media.session.PlaybackStateCompat.CREATOR = r0
            return
    }

    public PlaybackStateCompat(int r1, long r2, long r4, float r6, long r7, int r9, java.lang.CharSequence r10, long r11, java.util.ArrayList r13, long r14, android.os.Bundle r16) {
            r0 = this;
            r0.<init>()
            r0.f29251a = r1
            r0.f29252b = r2
            r0.f29253c = r4
            r0.f29254d = r6
            r0.f29255e = r7
            r0.f29256f = r9
            r0.f29257g = r10
            r0.f29258h = r11
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r13)
            r0.f29259j = r1
            r0.f29260k = r14
            r1 = r16
            r0.l = r1
            return
    }

    public PlaybackStateCompat(android.os.Parcel r3) {
            r2 = this;
            r2.<init>()
            int r0 = r3.readInt()
            r2.f29251a = r0
            long r0 = r3.readLong()
            r2.f29252b = r0
            float r0 = r3.readFloat()
            r2.f29254d = r0
            long r0 = r3.readLong()
            r2.f29258h = r0
            long r0 = r3.readLong()
            r2.f29253c = r0
            long r0 = r3.readLong()
            r2.f29255e = r0
            android.os.Parcelable$Creator r0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
            java.lang.Object r0 = r0.createFromParcel(r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r2.f29257g = r0
            android.os.Parcelable$Creator<android.support.v4.media.session.PlaybackStateCompat$CustomAction> r0 = android.support.v4.media.session.PlaybackStateCompat.CustomAction.CREATOR
            java.util.ArrayList r0 = r3.createTypedArrayList(r0)
            r2.f29259j = r0
            long r0 = r3.readLong()
            r2.f29260k = r0
            java.lang.Class<android.support.v4.media.session.MediaSessionCompat> r0 = android.support.v4.media.session.MediaSessionCompat.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Bundle r0 = r3.readBundle(r0)
            r2.l = r0
            int r3 = r3.readInt()
            r2.f29256f = r3
            return
    }

    public static android.support.v4.media.session.PlaybackStateCompat a(android.media.session.PlaybackState r24) {
            r0 = r24
            r1 = 0
            if (r0 == 0) goto L7c
            java.util.List r2 = android.support.v4.media.session.PlaybackStateCompat.b.j(r0)
            if (r2 == 0) goto L49
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L18:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L46
            java.lang.Object r4 = r2.next()
            if (r4 == 0) goto L41
            android.media.session.PlaybackState$CustomAction r4 = (android.media.session.PlaybackState.CustomAction) r4
            android.os.Bundle r5 = android.support.v4.media.session.PlaybackStateCompat.b.l(r4)
            android.support.v4.media.session.MediaSessionCompat.a(r5)
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r6 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction
            java.lang.String r7 = android.support.v4.media.session.PlaybackStateCompat.b.f(r4)
            java.lang.CharSequence r8 = android.support.v4.media.session.PlaybackStateCompat.b.o(r4)
            int r9 = android.support.v4.media.session.PlaybackStateCompat.b.m(r4)
            r6.<init>(r7, r8, r9, r5)
            r6.f29266e = r4
            goto L42
        L41:
            r6 = r1
        L42:
            r3.add(r6)
            goto L18
        L46:
            r20 = r3
            goto L4b
        L49:
            r20 = r1
        L4b:
            android.os.Bundle r23 = android.support.v4.media.session.PlaybackStateCompat.c.a(r0)
            android.support.v4.media.session.MediaSessionCompat.a(r23)
            android.support.v4.media.session.PlaybackStateCompat r7 = new android.support.v4.media.session.PlaybackStateCompat
            int r8 = android.support.v4.media.session.PlaybackStateCompat.b.r(r0)
            long r9 = android.support.v4.media.session.PlaybackStateCompat.b.q(r0)
            long r11 = android.support.v4.media.session.PlaybackStateCompat.b.i(r0)
            float r13 = android.support.v4.media.session.PlaybackStateCompat.b.p(r0)
            long r14 = android.support.v4.media.session.PlaybackStateCompat.b.g(r0)
            java.lang.CharSequence r17 = android.support.v4.media.session.PlaybackStateCompat.b.k(r0)
            long r18 = android.support.v4.media.session.PlaybackStateCompat.b.n(r0)
            long r21 = android.support.v4.media.session.PlaybackStateCompat.b.h(r0)
            r16 = 0
            r7.<init>(r8, r9, r11, r13, r14, r16, r17, r18, r20, r21, r23)
            r7.f29261x = r0
            return r7
        L7c:
            return r1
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
            java.lang.String r1 = "PlaybackState {state="
            r0.<init>(r1)
            int r1 = r3.f29251a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f29252b
            r0.append(r1)
            java.lang.String r1 = ", buffered position="
            r0.append(r1)
            long r1 = r3.f29253c
            r0.append(r1)
            java.lang.String r1 = ", speed="
            r0.append(r1)
            float r1 = r3.f29254d
            r0.append(r1)
            java.lang.String r1 = ", updated="
            r0.append(r1)
            long r1 = r3.f29258h
            r0.append(r1)
            java.lang.String r1 = ", actions="
            r0.append(r1)
            long r1 = r3.f29255e
            r0.append(r1)
            java.lang.String r1 = ", error code="
            r0.append(r1)
            int r1 = r3.f29256f
            r0.append(r1)
            java.lang.String r1 = ", error message="
            r0.append(r1)
            java.lang.CharSequence r1 = r3.f29257g
            r0.append(r1)
            java.lang.String r1 = ", custom actions="
            r0.append(r1)
            java.util.ArrayList r1 = r3.f29259j
            r0.append(r1)
            java.lang.String r1 = ", active item id="
            r0.append(r1)
            long r1 = r3.f29260k
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            int r0 = r2.f29251a
            r3.writeInt(r0)
            long r0 = r2.f29252b
            r3.writeLong(r0)
            float r0 = r2.f29254d
            r3.writeFloat(r0)
            long r0 = r2.f29258h
            r3.writeLong(r0)
            long r0 = r2.f29253c
            r3.writeLong(r0)
            long r0 = r2.f29255e
            r3.writeLong(r0)
            java.lang.CharSequence r0 = r2.f29257g
            android.text.TextUtils.writeToParcel(r0, r3, r4)
            java.util.ArrayList r4 = r2.f29259j
            r3.writeTypedList(r4)
            long r0 = r2.f29260k
            r3.writeLong(r0)
            android.os.Bundle r4 = r2.l
            r3.writeBundle(r4)
            int r2 = r2.f29256f
            r3.writeInt(r2)
            return
    }
}
