package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r12) {
            r11 = this;
            int r11 = p304oe.b.v(r12)
            r0 = 0
            r1 = 0
            r6 = r0
            r7 = r6
            r10 = r7
            r3 = r1
            r4 = r3
            r5 = r4
            r8 = r5
            r9 = r8
        Le:
            int r0 = r12.dataPosition()
            if (r0 >= r11) goto L5c
            int r0 = r12.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 1: goto L52;
                case 2: goto L48;
                case 3: goto L43;
                case 4: goto L3e;
                case 5: goto L39;
                case 6: goto L2f;
                case 7: goto L25;
                case 8: goto L20;
                default: goto L1c;
            }
        L1c:
            p304oe.b.u(r12, r0)
            goto Le
        L20:
            boolean r10 = p304oe.b.l(r12, r0)
            goto Le
        L25:
            android.os.Parcelable$Creator<Xd.a$b> r1 = Xd.a.b.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r12, r0, r1)
            r9 = r0
            Xd.a$b r9 = (Xd.a.b) r9
            goto Le
        L2f:
            android.os.Parcelable$Creator<Xd.a$c> r1 = Xd.a.c.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r12, r0, r1)
            r8 = r0
            Xd.a$c r8 = (Xd.a.c) r8
            goto Le
        L39:
            int r7 = p304oe.b.q(r12, r0)
            goto Le
        L3e:
            boolean r6 = p304oe.b.l(r12, r0)
            goto Le
        L43:
            java.lang.String r5 = p304oe.b.g(r12, r0)
            goto Le
        L48:
            android.os.Parcelable$Creator<Xd.a$a> r1 = Xd.a.C0278a.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r12, r0, r1)
            r4 = r0
            Xd.a$a r4 = (Xd.a.C0278a) r4
            goto Le
        L52:
            android.os.Parcelable$Creator<Xd.a$d> r1 = Xd.a.d.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r12, r0, r1)
            r3 = r0
            Xd.a$d r3 = (Xd.a.d) r3
            goto Le
        L5c:
            p304oe.b.k(r12, r11)
            Xd.a r2 = new Xd.a
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            Xd.a[] r0 = new Xd.a[r1]
            return r0
    }
}
