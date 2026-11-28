package p227ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements android.os.Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p227ke.o f62884a = null;

    static {
            ke.o r0 = new ke.o
            r0.<init>()
            p227ke.o.f62884a = r0
            return
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r6) {
            r5 = this;
            int r5 = r6.dataPosition()
            int r0 = r6.readInt()
            r1 = -204102970(0xfffffffff3d5a2c6, float:-3.385195E31)
            if (r0 != r1) goto L3f
            int r5 = p304oe.b.v(r6)
            r0 = 0
            r1 = 0
        L13:
            int r2 = r6.dataPosition()
            if (r2 >= r5) goto L36
            int r2 = r6.readInt()
            char r3 = (char) r2
            r4 = 1
            if (r3 == r4) goto L2d
            r4 = 2
            if (r3 == r4) goto L28
            p304oe.b.u(r6, r2)
            goto L13
        L28:
            boolean r0 = p304oe.b.l(r6, r2)
            goto L13
        L2d:
            android.os.Parcelable$Creator<ke.e> r1 = p227ke.e.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r6, r2, r1)
            ke.e r1 = (p227ke.e) r1
            goto L13
        L36:
            p304oe.b.k(r6, r5)
            ke.c r5 = new ke.c
            r5.<init>(r1, r0)
            return r5
        L3f:
            int r5 = r5 + (-4)
            r6.setDataPosition(r5)
            ke.c r5 = p227ke.c.f62859d
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ke.c[] r0 = new p227ke.c[r1]
            return r0
    }
}
