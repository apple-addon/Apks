package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r6) {
            r5 = this;
            int r5 = p304oe.b.v(r6)
            r0 = 0
            r1 = r0
        L6:
            int r2 = r6.dataPosition()
            if (r2 >= r5) goto L29
            int r2 = r6.readInt()
            char r3 = (char) r2
            r4 = 2
            if (r3 == r4) goto L24
            r4 = 5
            if (r3 == r4) goto L1b
            p304oe.b.u(r6, r2)
            goto L6
        L1b:
            android.os.Parcelable$Creator<com.google.android.gms.auth.api.signin.GoogleSignInOptions> r1 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r6, r2, r1)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r1 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r1
            goto L6
        L24:
            java.lang.String r0 = p304oe.b.g(r6, r2)
            goto L6
        L29:
            p304oe.b.k(r6, r5)
            com.google.android.gms.auth.api.signin.internal.SignInConfiguration r5 = new com.google.android.gms.auth.api.signin.internal.SignInConfiguration
            r5.<init>(r0, r1)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.auth.api.signin.internal.SignInConfiguration[] r0 = new com.google.android.gms.auth.api.signin.internal.SignInConfiguration[r1]
            return r0
    }
}
