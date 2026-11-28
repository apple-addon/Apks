package p067d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public class b implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p067d.b> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K4.C1624d.a f56502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p067d.a f56503c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<p067d.b> {
        @Override // android.os.Parcelable.Creator
        public final p067d.b createFromParcel(android.os.Parcel r1) {
                r0 = this;
                d.b r0 = new d.b
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p067d.b[] newArray(int r1) {
                r0 = this;
                d.b[] r0 = new p067d.b[r1]
                return r0
        }
    }

    /* JADX INFO: renamed from: d.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class BinderC0657b extends p067d.a.AbstractBinderC0655a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p067d.b f56504g;

        public BinderC0657b(p067d.b r1) {
                r0 = this;
                r0.f56504g = r1
                r0.<init>()
                java.lang.String r1 = p067d.a.f56498e
                r0.attachInterface(r0, r1)
                return
        }

        @Override // p067d.a
        public final void M1(int r3, android.os.Bundle r4) {
                r2 = this;
                d.b r2 = r2.f56504g
                K4.d$a r0 = r2.f56502b
                if (r0 == 0) goto Lf
                d.b$c r1 = new d.b$c
                r1.<init>(r2, r3, r4)
                r0.post(r1)
                return
            Lf:
                r2.a(r3, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.Bundle f56506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p067d.b f56507c;

        public c(p067d.b r1, int r2, android.os.Bundle r3) {
                r0 = this;
                r0.<init>()
                r0.f56507c = r1
                r0.f56505a = r2
                r0.f56506b = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                int r0 = r2.f56505a
                android.os.Bundle r1 = r2.f56506b
                d.b r2 = r2.f56507c
                r2.a(r0, r1)
                return
        }
    }

    static {
            d.b$a r0 = new d.b$a
            r0.<init>()
            p067d.b.CREATOR = r0
            return
    }

    public b(K4.C1624d.a r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f56501a = r0
            r1.f56502b = r2
            return
    }

    public b(android.os.Parcel r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f56501a = r0
            r0 = 0
            r2.f56502b = r0
            android.os.IBinder r3 = r3.readStrongBinder()
            int r1 = p067d.a.AbstractBinderC0655a.f56499f
            if (r3 != 0) goto L12
            goto L28
        L12:
            java.lang.String r0 = p067d.a.f56498e
            android.os.IInterface r0 = r3.queryLocalInterface(r0)
            if (r0 == 0) goto L21
            boolean r1 = r0 instanceof p067d.a
            if (r1 == 0) goto L21
            d.a r0 = (p067d.a) r0
            goto L28
        L21:
            d.a$a$a r0 = new d.a$a$a
            r0.<init>()
            r0.f56500f = r3
        L28:
            r2.f56503c = r0
            return
    }

    public void a(int r1, android.os.Bundle r2) {
            r0 = this;
            return
    }

    public final void b(int r3, android.os.Bundle r4) {
            r2 = this;
            boolean r0 = r2.f56501a
            if (r0 == 0) goto L15
            K4.d$a r0 = r2.f56502b
            if (r0 == 0) goto L11
            d.b$c r1 = new d.b$c
            r1.<init>(r2, r3, r4)
            r0.post(r1)
            return
        L11:
            r2.a(r3, r4)
            return
        L15:
            d.a r2 = r2.f56503c
            if (r2 == 0) goto L1c
            r2.M1(r3, r4)     // Catch: android.os.RemoteException -> L1c
        L1c:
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
            monitor-enter(r0)
            d.a r2 = r0.f56503c     // Catch: java.lang.Throwable -> Ld
            if (r2 != 0) goto Lf
            d.b$b r2 = new d.b$b     // Catch: java.lang.Throwable -> Ld
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Ld
            r0.f56503c = r2     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r1 = move-exception
            goto L1a
        Lf:
            d.a r2 = r0.f56503c     // Catch: java.lang.Throwable -> Ld
            android.os.IBinder r2 = r2.asBinder()     // Catch: java.lang.Throwable -> Ld
            r1.writeStrongBinder(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }
}
