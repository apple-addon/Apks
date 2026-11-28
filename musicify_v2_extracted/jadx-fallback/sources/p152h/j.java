package p152h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class j implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p152h.j> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.IntentSender f58969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Intent f58970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58972d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<p152h.j> {
        @Override // android.os.Parcelable.Creator
        public final p152h.j createFromParcel(android.os.Parcel r4) {
                r3 = this;
                java.lang.String r3 = "inParcel"
                kotlin.jvm.internal.l.g(r4, r3)
                h.j r3 = new h.j
                java.lang.Class<android.content.IntentSender> r0 = android.content.IntentSender.class
                java.lang.ClassLoader r0 = r0.getClassLoader()
                android.os.Parcelable r0 = r4.readParcelable(r0)
                kotlin.jvm.internal.l.d(r0)
                android.content.IntentSender r0 = (android.content.IntentSender) r0
                java.lang.Class<android.content.Intent> r1 = android.content.Intent.class
                java.lang.ClassLoader r1 = r1.getClassLoader()
                android.os.Parcelable r1 = r4.readParcelable(r1)
                android.content.Intent r1 = (android.content.Intent) r1
                int r2 = r4.readInt()
                int r4 = r4.readInt()
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        @Override // android.os.Parcelable.Creator
        public final p152h.j[] newArray(int r1) {
                r0 = this;
                h.j[] r0 = new p152h.j[r1]
                return r0
        }
    }

    static {
            h.j$a r0 = new h.j$a
            r0.<init>()
            p152h.j.CREATOR = r0
            return
    }

    public j(android.content.IntentSender r2, android.content.Intent r3, int r4, int r5) {
            r1 = this;
            java.lang.String r0 = "intentSender"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f58969a = r2
            r1.f58970b = r3
            r1.f58971c = r4
            r1.f58972d = r5
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.lang.String r0 = "dest"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.IntentSender r0 = r1.f58969a
            r2.writeParcelable(r0, r3)
            android.content.Intent r0 = r1.f58970b
            r2.writeParcelable(r0, r3)
            int r3 = r1.f58971c
            r2.writeInt(r3)
            int r1 = r1.f58972d
            r2.writeInt(r1)
            return
    }
}
