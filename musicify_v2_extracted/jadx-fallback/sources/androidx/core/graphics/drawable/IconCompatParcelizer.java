package androidx.core.graphics.drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public IconCompatParcelizer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static androidx.core.graphics.drawable.IconCompat read(p471x5.b r5) {
            androidx.core.graphics.drawable.IconCompat r0 = new androidx.core.graphics.drawable.IconCompat
            r0.<init>()
            int r1 = r0.f30492a
            r2 = 1
            int r1 = r5.j(r1, r2)
            r0.f30492a = r1
            byte[] r1 = r0.f30494c
            r2 = 2
            boolean r3 = r5.h(r2)
            if (r3 != 0) goto L18
            goto L1c
        L18:
            byte[] r1 = r5.f()
        L1c:
            r0.f30494c = r1
            android.os.Parcelable r1 = r0.f30495d
            r3 = 3
            boolean r4 = r5.h(r3)
            if (r4 != 0) goto L28
            goto L2c
        L28:
            android.os.Parcelable r1 = r5.k()
        L2c:
            r0.f30495d = r1
            int r1 = r0.f30496e
            r4 = 4
            int r1 = r5.j(r1, r4)
            r0.f30496e = r1
            int r1 = r0.f30497f
            r4 = 5
            int r1 = r5.j(r1, r4)
            r0.f30497f = r1
            android.content.res.ColorStateList r1 = r0.f30498g
            r4 = 6
            boolean r4 = r5.h(r4)
            if (r4 != 0) goto L4a
            goto L4e
        L4a:
            android.os.Parcelable r1 = r5.k()
        L4e:
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            r0.f30498g = r1
            java.lang.String r1 = r0.f30500i
            r4 = 7
            boolean r4 = r5.h(r4)
            if (r4 != 0) goto L5c
            goto L60
        L5c:
            java.lang.String r1 = r5.l()
        L60:
            r0.f30500i = r1
            java.lang.String r1 = r0.f30501j
            r4 = 8
            boolean r4 = r5.h(r4)
            if (r4 != 0) goto L6d
            goto L71
        L6d:
            java.lang.String r1 = r5.l()
        L71:
            r0.f30501j = r1
            java.lang.String r5 = r0.f30500i
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.valueOf(r5)
            r0.f30499h = r5
            int r5 = r0.f30492a
            r1 = 0
            switch(r5) {
                case -1: goto Lbd;
                case 0: goto L81;
                case 1: goto Laa;
                case 2: goto L87;
                case 3: goto L82;
                case 4: goto L87;
                case 5: goto Laa;
                case 6: goto L87;
                default: goto L81;
            }
        L81:
            goto La9
        L82:
            byte[] r5 = r0.f30494c
            r0.f30493b = r5
            return r0
        L87:
            java.lang.String r5 = new java.lang.String
            byte[] r3 = r0.f30494c
            java.lang.String r4 = "UTF-16"
            java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)
            r5.<init>(r3, r4)
            r0.f30493b = r5
            int r3 = r0.f30492a
            if (r3 != r2) goto La9
            java.lang.String r2 = r0.f30501j
            if (r2 != 0) goto La9
            java.lang.String r2 = ":"
            r3 = -1
            java.lang.String[] r5 = r5.split(r2, r3)
            r5 = r5[r1]
            r0.f30501j = r5
        La9:
            return r0
        Laa:
            android.os.Parcelable r5 = r0.f30495d
            if (r5 == 0) goto Lb1
            r0.f30493b = r5
            return r0
        Lb1:
            byte[] r5 = r0.f30494c
            r0.f30493b = r5
            r0.f30492a = r3
            r0.f30496e = r1
            int r5 = r5.length
            r0.f30497f = r5
            return r0
        Lbd:
            android.os.Parcelable r5 = r0.f30495d
            if (r5 == 0) goto Lc4
            r0.f30493b = r5
            return r0
        Lc4:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid icon"
            r5.<init>(r0)
            throw r5
    }

    public static void write(androidx.core.graphics.drawable.IconCompat r2, p471x5.b r3) {
            r3.getClass()
            android.graphics.PorterDuff$Mode r0 = r2.f30499h
            java.lang.String r0 = r0.name()
            r2.f30500i = r0
            int r0 = r2.f30492a
            java.lang.String r1 = "UTF-16"
            switch(r0) {
                case -1: goto L41;
                case 0: goto L12;
                case 1: goto L3a;
                case 2: goto L2b;
                case 3: goto L24;
                case 4: goto L13;
                case 5: goto L3a;
                case 6: goto L13;
                default: goto L12;
            }
        L12:
            goto L47
        L13:
            java.lang.Object r0 = r2.f30493b
            java.lang.String r0 = r0.toString()
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            byte[] r0 = r0.getBytes(r1)
            r2.f30494c = r0
            goto L47
        L24:
            java.lang.Object r0 = r2.f30493b
            byte[] r0 = (byte[]) r0
            r2.f30494c = r0
            goto L47
        L2b:
            java.lang.Object r0 = r2.f30493b
            java.lang.String r0 = (java.lang.String) r0
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            byte[] r0 = r0.getBytes(r1)
            r2.f30494c = r0
            goto L47
        L3a:
            java.lang.Object r0 = r2.f30493b
            android.os.Parcelable r0 = (android.os.Parcelable) r0
            r2.f30495d = r0
            goto L47
        L41:
            java.lang.Object r0 = r2.f30493b
            android.os.Parcelable r0 = (android.os.Parcelable) r0
            r2.f30495d = r0
        L47:
            int r0 = r2.f30492a
            r1 = -1
            if (r1 == r0) goto L50
            r1 = 1
            r3.s(r0, r1)
        L50:
            byte[] r0 = r2.f30494c
            if (r0 == 0) goto L5b
            r1 = 2
            r3.n(r1)
            r3.p(r0)
        L5b:
            android.os.Parcelable r0 = r2.f30495d
            if (r0 == 0) goto L66
            r1 = 3
            r3.n(r1)
            r3.t(r0)
        L66:
            int r0 = r2.f30496e
            if (r0 == 0) goto L6e
            r1 = 4
            r3.s(r0, r1)
        L6e:
            int r0 = r2.f30497f
            if (r0 == 0) goto L76
            r1 = 5
            r3.s(r0, r1)
        L76:
            android.content.res.ColorStateList r0 = r2.f30498g
            if (r0 == 0) goto L81
            r1 = 6
            r3.n(r1)
            r3.t(r0)
        L81:
            java.lang.String r0 = r2.f30500i
            if (r0 == 0) goto L8c
            r1 = 7
            r3.n(r1)
            r3.u(r0)
        L8c:
            java.lang.String r2 = r2.f30501j
            if (r2 == 0) goto L98
            r0 = 8
            r3.n(r0)
            r3.u(r2)
        L98:
            return
    }
}
