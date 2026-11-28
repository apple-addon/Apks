package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements android.os.Parcelable.Creator<com.google.android.gms.location.LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final com.google.android.gms.location.LocationRequest createFromParcel(android.os.Parcel r17) {
            r16 = this;
            r0 = r17
            int r1 = p304oe.b.v(r0)
            r2 = 102(0x66, float:1.43E-43)
            r3 = 3600000(0x36ee80, double:1.7786363E-317)
            r5 = 600000(0x927c0, double:2.964394E-318)
            r7 = 0
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 2147483647(0x7fffffff, float:NaN)
            r11 = 0
            r12 = 0
            r13 = r12
            r12 = r11
            r11 = r10
            r9 = r8
            r8 = r7
        L1f:
            int r15 = r0.dataPosition()
            if (r15 >= r1) goto L65
            int r15 = r0.readInt()
            r16 = r8
            char r8 = (char) r15
            switch(r8) {
                case 1: goto L60;
                case 2: goto L5b;
                case 3: goto L56;
                case 4: goto L51;
                case 5: goto L4b;
                case 6: goto L45;
                case 7: goto L3f;
                case 8: goto L3a;
                case 9: goto L35;
                default: goto L2f;
            }
        L2f:
            p304oe.b.u(r0, r15)
        L32:
            r8 = r16
            goto L1f
        L35:
            boolean r8 = p304oe.b.l(r0, r15)
            goto L1f
        L3a:
            long r13 = p304oe.b.s(r0, r15)
            goto L32
        L3f:
            float r8 = p304oe.b.o(r0, r15)
            r12 = r8
            goto L32
        L45:
            int r8 = p304oe.b.q(r0, r15)
            r11 = r8
            goto L32
        L4b:
            long r8 = p304oe.b.s(r0, r15)
            r9 = r8
            goto L32
        L51:
            boolean r7 = p304oe.b.l(r0, r15)
            goto L32
        L56:
            long r5 = p304oe.b.s(r0, r15)
            goto L32
        L5b:
            long r3 = p304oe.b.s(r0, r15)
            goto L32
        L60:
            int r2 = p304oe.b.q(r0, r15)
            goto L32
        L65:
            r16 = r8
            p304oe.b.k(r0, r1)
            com.google.android.gms.location.LocationRequest r0 = new com.google.android.gms.location.LocationRequest
            r0.<init>()
            r0.f54193a = r2
            r0.f54194b = r3
            r0.f54195c = r5
            r0.f54196d = r7
            r0.f54197e = r9
            r0.f54198f = r11
            r0.f54199g = r12
            r0.f54200h = r13
            r7 = r16
            r0.f54201j = r7
            return r0
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ com.google.android.gms.location.LocationRequest[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.location.LocationRequest[] r0 = new com.google.android.gms.location.LocationRequest[r1]
            return r0
    }
}
