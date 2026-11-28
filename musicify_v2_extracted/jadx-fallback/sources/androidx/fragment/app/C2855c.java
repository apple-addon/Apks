package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class C2855c implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.fragment.app.C2855c> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f31045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f31046b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<androidx.fragment.app.C2855c> {
        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.C2855c createFromParcel(android.os.Parcel r1) {
                r0 = this;
                androidx.fragment.app.c r0 = new androidx.fragment.app.c
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.C2855c[] newArray(int r1) {
                r0 = this;
                androidx.fragment.app.c[] r0 = new androidx.fragment.app.C2855c[r1]
                return r0
        }
    }

    static {
            androidx.fragment.app.c$a r0 = new androidx.fragment.app.c$a
            r0.<init>()
            androidx.fragment.app.C2855c.CREATOR = r0
            return
    }

    public C2855c(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = r2.createStringArrayList()
            r1.f31045a = r0
            android.os.Parcelable$Creator<androidx.fragment.app.b> r0 = androidx.fragment.app.C2854b.CREATOR
            java.util.ArrayList r2 = r2.createTypedArrayList(r0)
            r1.f31046b = r2
            return
    }

    public C2855c(java.util.ArrayList r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f31045a = r1
            r0.f31046b = r2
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
            java.util.ArrayList r2 = r0.f31045a
            r1.writeStringList(r2)
            java.util.ArrayList r0 = r0.f31046b
            r1.writeTypedList(r0)
            return
    }
}
