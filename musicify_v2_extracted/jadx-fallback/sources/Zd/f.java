package Zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            java.lang.String r0 = ""
            r1 = 0
            r2 = r1
            r1 = r0
        L9:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L35
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 4
            if (r4 == r5) goto L30
            r5 = 7
            if (r4 == r5) goto L27
            r5 = 8
            if (r4 == r5) goto L22
            p304oe.b.u(r7, r3)
            goto L9
        L22:
            java.lang.String r1 = p304oe.b.g(r7, r3)
            goto L9
        L27:
            android.os.Parcelable$Creator<com.google.android.gms.auth.api.signin.GoogleSignInAccount> r2 = com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r7, r3, r2)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r2 = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) r2
            goto L9
        L30:
            java.lang.String r0 = p304oe.b.g(r7, r3)
            goto L9
        L35:
            p304oe.b.k(r7, r6)
            com.google.android.gms.auth.api.signin.SignInAccount r6 = new com.google.android.gms.auth.api.signin.SignInAccount
            r6.<init>(r0, r2, r1)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.auth.api.signin.SignInAccount[] r0 = new com.google.android.gms.auth.api.signin.SignInAccount[r1]
            return r0
    }
}
