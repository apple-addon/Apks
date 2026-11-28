package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class D implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<K4.D> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Parcelable f10525c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<K4.D> {
        @Override // android.os.Parcelable.Creator
        public final K4.D createFromParcel(android.os.Parcel r2) {
                r1 = this;
                K4.D r1 = new K4.D
                int r0 = r2.readInt()
                float r2 = r2.readFloat()
                r1.<init>(r0, r2)
                return r1
        }

        @Override // android.os.Parcelable.Creator
        public final K4.D[] newArray(int r1) {
                r0 = this;
                K4.D[] r0 = new K4.D[r1]
                return r0
        }
    }

    static {
            K4.D$a r0 = new K4.D$a
            r0.<init>()
            K4.D.CREATOR = r0
            return
    }

    public D(int r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f10523a = r1
            r0.f10524b = r2
            return
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    public static K4.D a(android.os.Parcelable r5) {
            r0 = 0
            if (r5 == 0) goto L56
            r1 = r5
            android.media.Rating r1 = (android.media.Rating) r1
            int r2 = r1.getRatingStyle()
            boolean r3 = r1.isRated()
            if (r3 == 0) goto L46
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            switch(r2) {
                case 1: goto L38;
                case 2: goto L29;
                case 3: goto L20;
                case 4: goto L20;
                case 5: goto L20;
                case 6: goto L17;
                default: goto L16;
            }
        L16:
            goto L56
        L17:
            float r0 = r1.getPercentRating()
            K4.D r0 = d(r0)
            goto L51
        L20:
            float r0 = r1.getStarRating()
            K4.D r0 = f(r0, r2)
            goto L51
        L29:
            boolean r0 = r1.isThumbUp()
            K4.D r1 = new K4.D
            if (r0 == 0) goto L32
            r3 = r4
        L32:
            r0 = 2
            r1.<init>(r0, r3)
        L36:
            r0 = r1
            goto L51
        L38:
            boolean r0 = r1.hasHeart()
            K4.D r1 = new K4.D
            if (r0 == 0) goto L41
            r3 = r4
        L41:
            r0 = 1
            r1.<init>(r0, r3)
            goto L36
        L46:
            switch(r2) {
                case 1: goto L4a;
                case 2: goto L4a;
                case 3: goto L4a;
                case 4: goto L4a;
                case 5: goto L4a;
                case 6: goto L4a;
                default: goto L49;
            }
        L49:
            goto L51
        L4a:
            K4.D r0 = new K4.D
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.<init>(r2, r1)
        L51:
            r0.getClass()
            r0.f10525c = r5
        L56:
            return r0
    }

    public static K4.D d(float r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L13
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lc
            goto L13
        Lc:
            K4.D r0 = new K4.D
            r1 = 6
            r0.<init>(r1, r2)
            return r0
        L13:
            java.lang.String r2 = "Invalid percentage-based rating value"
            C3.C1005x.d(r2)
            r2 = 0
            return r2
    }

    public static K4.D f(float r3, int r4) {
            r0 = 3
            r1 = 0
            if (r4 == r0) goto L27
            r0 = 4
            if (r4 == r0) goto L24
            r0 = 5
            if (r4 == r0) goto L21
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid rating style ("
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r4 = ") for a star rating"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.d(r3)
            return r1
        L21:
            r0 = 1084227584(0x40a00000, float:5.0)
            goto L29
        L24:
            r0 = 1082130432(0x40800000, float:4.0)
            goto L29
        L27:
            r0 = 1077936128(0x40400000, float:3.0)
        L29:
            r2 = 0
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 < 0) goto L39
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L33
            goto L39
        L33:
            K4.D r0 = new K4.D
            r0.<init>(r4, r3)
            return r0
        L39:
            java.lang.String r3 = "Trying to set out of range star-based rating"
            C3.C1005x.d(r3)
            return r1
    }

    public final float b() {
            r2 = this;
            r0 = 3
            int r1 = r2.f10523a
            if (r1 == r0) goto Lc
            r0 = 4
            if (r1 == r0) goto Lc
            r0 = 5
            if (r1 == r0) goto Lc
            goto L15
        Lc:
            boolean r0 = r2.c()
            if (r0 == 0) goto L15
            float r2 = r2.f10524b
            return r2
        L15:
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r2
    }

    public final boolean c() {
            r1 = this;
            float r1 = r1.f10524b
            r0 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 < 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            int r0 = r0.f10523a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Rating:style="
            r0.<init>(r1)
            int r1 = r2.f10523a
            r0.append(r1)
            java.lang.String r1 = " rating="
            r0.append(r1)
            r1 = 0
            float r2 = r2.f10524b
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 >= 0) goto L1b
            java.lang.String r2 = "unrated"
            goto L1f
        L1b:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        L1f:
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.f10523a
            r1.writeInt(r2)
            float r0 = r0.f10524b
            r1.writeFloat(r0)
            return
    }
}
