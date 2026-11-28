package Zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r19) {
            r18 = this;
            r0 = r19
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r6 = r2
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r14 = r11
            r15 = r14
            r16 = r15
            r17 = r16
            r12 = r3
        L16:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L72
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto L6c;
                case 3: goto L66;
                case 4: goto L60;
                case 5: goto L5a;
                case 6: goto L50;
                case 7: goto L4a;
                case 8: goto L44;
                case 9: goto L3e;
                case 10: goto L36;
                case 11: goto L2f;
                case 12: goto L28;
                default: goto L24;
            }
        L24:
            p304oe.b.u(r0, r2)
            goto L16
        L28:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r17 = r2
            goto L16
        L2f:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r16 = r2
            goto L16
        L36:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Scope> r3 = com.google.android.gms.common.api.Scope.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r0, r2, r3)
            r15 = r2
            goto L16
        L3e:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r14 = r2
            goto L16
        L44:
            long r2 = p304oe.b.s(r0, r2)
            r12 = r2
            goto L16
        L4a:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r11 = r2
            goto L16
        L50:
            android.os.Parcelable$Creator r3 = android.net.Uri.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            android.net.Uri r2 = (android.net.Uri) r2
            r10 = r2
            goto L16
        L5a:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r9 = r2
            goto L16
        L60:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r8 = r2
            goto L16
        L66:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r7 = r2
            goto L16
        L6c:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r6 = r2
            goto L16
        L72:
            p304oe.b.k(r0, r1)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r5 = new com.google.android.gms.auth.api.signin.GoogleSignInAccount
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.auth.api.signin.GoogleSignInAccount[] r0 = new com.google.android.gms.auth.api.signin.GoogleSignInAccount[r1]
            return r0
    }
}
