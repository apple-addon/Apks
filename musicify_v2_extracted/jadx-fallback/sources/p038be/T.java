package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r11) {
            r10 = this;
            int r10 = p304oe.b.v(r11)
            r0 = 0
            r1 = 0
            r4 = r0
            r7 = r4
            r8 = r7
        La:
            r5 = r1
        Lb:
            int r1 = r11.dataPosition()
            if (r1 >= r10) goto L45
            int r1 = r11.readInt()
            char r2 = (char) r1
            r3 = 2
            if (r2 == r3) goto L3f
            r3 = 3
            if (r2 == r3) goto L3a
            r3 = 4
            if (r2 == r3) goto L34
            r3 = 5
            if (r2 == r3) goto L2e
            r3 = 6
            if (r2 == r3) goto L29
            p304oe.b.u(r11, r1)
            goto Lb
        L29:
            java.lang.String r0 = p304oe.b.g(r11, r1)
            goto Lb
        L2e:
            java.lang.String r1 = p304oe.b.g(r11, r1)
            r8 = r1
            goto Lb
        L34:
            java.lang.Integer r1 = p304oe.b.r(r11, r1)
            r7 = r1
            goto Lb
        L3a:
            long r1 = p304oe.b.s(r11, r1)
            goto La
        L3f:
            java.lang.String r1 = p304oe.b.g(r11, r1)
            r4 = r1
            goto Lb
        L45:
            p304oe.b.k(r11, r10)
            com.google.android.gms.cast.MediaError r3 = new com.google.android.gms.cast.MediaError
            org.json.JSONObject r9 = p146ge.C4992a.a(r0)
            r3.<init>(r4, r5, r7, r8, r9)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.cast.MediaError[] r0 = new com.google.android.gms.cast.MediaError[r1]
            return r0
    }
}
