package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
            r1 = 0
            r2 = r1
            r3 = r2
            r1 = r0
        L9:
            int r4 = r8.dataPosition()
            if (r4 >= r7) goto L40
            int r4 = r8.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L3b
            r6 = 2
            if (r5 == r6) goto L32
            r6 = 3
            if (r5 == r6) goto L2d
            r6 = 4
            if (r5 == r6) goto L24
            p304oe.b.u(r8, r4)
            goto L9
        L24:
            android.os.Parcelable$Creator<com.google.android.gms.auth.api.signin.GoogleSignInAccount> r1 = com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r8, r4, r1)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r1 = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) r1
            goto L9
        L2d:
            int r3 = p304oe.b.q(r8, r4)
            goto L9
        L32:
            android.os.Parcelable$Creator r0 = android.accounts.Account.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r8, r4, r0)
            android.accounts.Account r0 = (android.accounts.Account) r0
            goto L9
        L3b:
            int r2 = p304oe.b.q(r8, r4)
            goto L9
        L40:
            p304oe.b.k(r8, r7)
            ne.D r7 = new ne.D
            r7.<init>(r2, r0, r3, r1)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.D[] r0 = new p283ne.D[r1]
            return r0
    }
}
