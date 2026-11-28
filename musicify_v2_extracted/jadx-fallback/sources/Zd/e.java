package Zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r14) {
            r13 = this;
            int r13 = p304oe.b.v(r14)
            r0 = 0
            r1 = 0
            r4 = r0
            r5 = r4
            r9 = r5
            r10 = r9
            r12 = r10
            r3 = r1
            r6 = r3
            r7 = r6
            r8 = r7
        Lf:
            int r1 = r14.dataPosition()
            if (r1 >= r13) goto L5c
            int r1 = r14.readInt()
            char r2 = (char) r1
            switch(r2) {
                case 1: goto L57;
                case 2: goto L50;
                case 3: goto L46;
                case 4: goto L41;
                case 5: goto L3c;
                case 6: goto L37;
                case 7: goto L32;
                case 8: goto L2d;
                case 9: goto L26;
                case 10: goto L21;
                default: goto L1d;
            }
        L1d:
            p304oe.b.u(r14, r1)
            goto Lf
        L21:
            java.lang.String r12 = p304oe.b.g(r14, r1)
            goto Lf
        L26:
            android.os.Parcelable$Creator<ae.a> r0 = p016ae.a.CREATOR
            java.util.ArrayList r0 = p304oe.b.j(r14, r1, r0)
            goto Lf
        L2d:
            java.lang.String r10 = p304oe.b.g(r14, r1)
            goto Lf
        L32:
            java.lang.String r9 = p304oe.b.g(r14, r1)
            goto Lf
        L37:
            boolean r8 = p304oe.b.l(r14, r1)
            goto Lf
        L3c:
            boolean r7 = p304oe.b.l(r14, r1)
            goto Lf
        L41:
            boolean r6 = p304oe.b.l(r14, r1)
            goto Lf
        L46:
            android.os.Parcelable$Creator r2 = android.accounts.Account.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r14, r1, r2)
            r5 = r1
            android.accounts.Account r5 = (android.accounts.Account) r5
            goto Lf
        L50:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Scope> r2 = com.google.android.gms.common.api.Scope.CREATOR
            java.util.ArrayList r4 = p304oe.b.j(r14, r1, r2)
            goto Lf
        L57:
            int r3 = p304oe.b.q(r14, r1)
            goto Lf
        L5c:
            p304oe.b.k(r14, r13)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r2 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions
            java.util.HashMap r11 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.b0(r0)
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.auth.api.signin.GoogleSignInOptions[] r0 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions[r1]
            return r0
    }
}
