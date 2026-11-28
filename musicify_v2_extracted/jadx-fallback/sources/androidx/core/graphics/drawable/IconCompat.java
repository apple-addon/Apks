package androidx.core.graphics.drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends androidx.versionedparcelable.CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final android.graphics.PorterDuff.Mode f30491k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f30493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f30494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.os.Parcelable f30495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.content.res.ColorStateList f30498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f30499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.lang.String f30500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f30501j;

    static {
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            androidx.core.graphics.drawable.IconCompat.f30491k = r0
            return
    }

    public IconCompat() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f30492a = r0
            r0 = 0
            r2.f30494c = r0
            r2.f30495d = r0
            r1 = 0
            r2.f30496e = r1
            r2.f30497f = r1
            r2.f30498g = r0
            android.graphics.PorterDuff$Mode r1 = androidx.core.graphics.drawable.IconCompat.f30491k
            r2.f30499h = r1
            r2.f30500i = r0
            return
    }

    public IconCompat(int r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f30494c = r0
            r2.f30495d = r0
            r1 = 0
            r2.f30496e = r1
            r2.f30497f = r1
            r2.f30498g = r0
            android.graphics.PorterDuff$Mode r1 = androidx.core.graphics.drawable.IconCompat.f30491k
            r2.f30499h = r1
            r2.f30500i = r0
            r2.f30492a = r3
            return
    }

    public static androidx.core.graphics.drawable.IconCompat a(android.os.Bundle r4) {
            java.lang.String r0 = "type"
            int r0 = r4.getInt(r0)
            androidx.core.graphics.drawable.IconCompat r1 = new androidx.core.graphics.drawable.IconCompat
            r1.<init>(r0)
            java.lang.String r2 = "int1"
            int r2 = r4.getInt(r2)
            r1.f30496e = r2
            java.lang.String r2 = "int2"
            int r2 = r4.getInt(r2)
            r1.f30497f = r2
            java.lang.String r2 = "string1"
            java.lang.String r2 = r4.getString(r2)
            r1.f30501j = r2
            java.lang.String r2 = "tint_list"
            boolean r3 = r4.containsKey(r2)
            if (r3 == 0) goto L33
            android.os.Parcelable r2 = r4.getParcelable(r2)
            android.content.res.ColorStateList r2 = (android.content.res.ColorStateList) r2
            r1.f30498g = r2
        L33:
            java.lang.String r2 = "tint_mode"
            boolean r3 = r4.containsKey(r2)
            if (r3 == 0) goto L45
            java.lang.String r2 = r4.getString(r2)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.valueOf(r2)
            r1.f30499h = r2
        L45:
            java.lang.String r2 = "obj"
            switch(r0) {
                case -1: goto L5a;
                case 0: goto L4a;
                case 1: goto L5a;
                case 2: goto L53;
                case 3: goto L4c;
                case 4: goto L53;
                case 5: goto L5a;
                case 6: goto L53;
                default: goto L4a;
            }
        L4a:
            r4 = 0
            return r4
        L4c:
            byte[] r4 = r4.getByteArray(r2)
            r1.f30493b = r4
            return r1
        L53:
            java.lang.String r4 = r4.getString(r2)
            r1.f30493b = r4
            return r1
        L5a:
            android.os.Parcelable r4 = r4.getParcelable(r2)
            r1.f30493b = r4
            return r1
    }

    public static androidx.core.graphics.drawable.IconCompat b(android.content.Context r1, int r2) {
            r1.getClass()
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String r1 = r1.getPackageName()
            androidx.core.graphics.drawable.IconCompat r1 = c(r0, r1, r2)
            return r1
    }

    public static androidx.core.graphics.drawable.IconCompat c(android.content.res.Resources r2, java.lang.String r3, int r4) {
            r3.getClass()
            if (r4 == 0) goto L23
            androidx.core.graphics.drawable.IconCompat r0 = new androidx.core.graphics.drawable.IconCompat
            r1 = 2
            r0.<init>(r1)
            r0.f30496e = r4
            if (r2 == 0) goto L1e
            java.lang.String r2 = r2.getResourceName(r4)     // Catch: android.content.res.Resources.NotFoundException -> L16
            r0.f30493b = r2     // Catch: android.content.res.Resources.NotFoundException -> L16
            goto L20
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Icon resource cannot be found"
            r2.<init>(r3)
            throw r2
        L1e:
            r0.f30493b = r3
        L20:
            r0.f30501j = r3
            return r0
        L23:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Drawable resource ID must not be 0"
            r2.<init>(r3)
            throw r2
    }

    public final int d() {
            r3 = this;
            int r0 = r3.f30492a
            r1 = -1
            if (r0 != r1) goto Le
            java.lang.Object r3 = r3.f30493b
            android.graphics.drawable.Icon r3 = (android.graphics.drawable.Icon) r3
            int r3 = r3.getResId()
            return r3
        Le:
            r1 = 2
            if (r0 != r1) goto L14
            int r3 = r3.f30496e
            return r3
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "called getResId() on "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final java.lang.String e() {
            r3 = this;
            int r0 = r3.f30492a
            r1 = -1
            if (r0 != r1) goto Le
            java.lang.Object r3 = r3.f30493b
            android.graphics.drawable.Icon r3 = (android.graphics.drawable.Icon) r3
            java.lang.String r3 = r3.getResPackage()
            return r3
        Le:
            r2 = 2
            if (r0 != r2) goto L2d
            java.lang.String r0 = r3.f30501j
            if (r0 == 0) goto L1f
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1c
            goto L1f
        L1c:
            java.lang.String r3 = r3.f30501j
            return r3
        L1f:
            java.lang.Object r3 = r3.f30493b
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = ":"
            java.lang.String[] r3 = r3.split(r0, r1)
            r0 = 0
            r3 = r3[r0]
            return r3
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "called getResPackage() on "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final int f() {
            r2 = this;
            int r0 = r2.f30492a
            r1 = -1
            if (r0 != r1) goto Le
            java.lang.Object r2 = r2.f30493b
            android.graphics.drawable.Icon r2 = (android.graphics.drawable.Icon) r2
            int r2 = r2.getType()
            return r2
        Le:
            return r0
    }

    public final android.net.Uri g() {
            r3 = this;
            int r0 = r3.f30492a
            r1 = -1
            if (r0 != r1) goto Le
            java.lang.Object r3 = r3.f30493b
            android.graphics.drawable.Icon r3 = (android.graphics.drawable.Icon) r3
            android.net.Uri r3 = r3.getUri()
            return r3
        Le:
            r1 = 4
            if (r0 == r1) goto L29
            r1 = 6
            if (r0 != r1) goto L15
            goto L29
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "called getUri() on "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L29:
            java.lang.Object r3 = r3.f30493b
            java.lang.String r3 = (java.lang.String) r3
            android.net.Uri r3 = android.net.Uri.parse(r3)
            return r3
    }

    public final android.os.Bundle h() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            int r1 = r3.f30492a
            java.lang.String r2 = "obj"
            switch(r1) {
                case -1: goto L2c;
                case 0: goto Lc;
                case 1: goto L24;
                case 2: goto L1c;
                case 3: goto L14;
                case 4: goto L1c;
                case 5: goto L24;
                case 6: goto L1c;
                default: goto Lc;
            }
        Lc:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid icon"
            r3.<init>(r0)
            throw r3
        L14:
            java.lang.Object r1 = r3.f30493b
            byte[] r1 = (byte[]) r1
            r0.putByteArray(r2, r1)
            goto L33
        L1c:
            java.lang.Object r1 = r3.f30493b
            java.lang.String r1 = (java.lang.String) r1
            r0.putString(r2, r1)
            goto L33
        L24:
            java.lang.Object r1 = r3.f30493b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r0.putParcelable(r2, r1)
            goto L33
        L2c:
            java.lang.Object r1 = r3.f30493b
            android.os.Parcelable r1 = (android.os.Parcelable) r1
            r0.putParcelable(r2, r1)
        L33:
            java.lang.String r1 = "type"
            int r2 = r3.f30492a
            r0.putInt(r1, r2)
            java.lang.String r1 = "int1"
            int r2 = r3.f30496e
            r0.putInt(r1, r2)
            java.lang.String r1 = "int2"
            int r2 = r3.f30497f
            r0.putInt(r1, r2)
            java.lang.String r1 = "string1"
            java.lang.String r2 = r3.f30501j
            r0.putString(r1, r2)
            android.content.res.ColorStateList r1 = r3.f30498g
            if (r1 == 0) goto L58
            java.lang.String r2 = "tint_list"
            r0.putParcelable(r2, r1)
        L58:
            android.graphics.PorterDuff$Mode r3 = r3.f30499h
            android.graphics.PorterDuff$Mode r1 = androidx.core.graphics.drawable.IconCompat.f30491k
            if (r3 == r1) goto L67
            java.lang.String r1 = "tint_mode"
            java.lang.String r3 = r3.name()
            r0.putString(r1, r3)
        L67:
            return r0
    }

    public final android.graphics.drawable.Icon i() {
            r3 = this;
            int r0 = r3.f30492a
            switch(r0) {
                case -1: goto L59;
                case 0: goto L5;
                case 1: goto L40;
                case 2: goto L35;
                case 3: goto L28;
                case 4: goto L1f;
                case 5: goto L16;
                case 6: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown type"
            r3.<init>(r0)
            throw r3
        Ld:
            android.net.Uri r0 = r3.g()
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(r0)
            goto L48
        L16:
            java.lang.Object r0 = r3.f30493b
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithAdaptiveBitmap(r0)
            goto L48
        L1f:
            java.lang.Object r0 = r3.f30493b
            java.lang.String r0 = (java.lang.String) r0
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithContentUri(r0)
            goto L48
        L28:
            java.lang.Object r0 = r3.f30493b
            byte[] r0 = (byte[]) r0
            int r1 = r3.f30496e
            int r2 = r3.f30497f
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithData(r0, r1, r2)
            goto L48
        L35:
            java.lang.String r0 = r3.e()
            int r1 = r3.f30496e
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithResource(r0, r1)
            goto L48
        L40:
            java.lang.Object r0 = r3.f30493b
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithBitmap(r0)
        L48:
            android.content.res.ColorStateList r1 = r3.f30498g
            if (r1 == 0) goto L4f
            r0.setTintList(r1)
        L4f:
            android.graphics.PorterDuff$Mode r3 = r3.f30499h
            android.graphics.PorterDuff$Mode r1 = androidx.core.graphics.drawable.IconCompat.f30491k
            if (r3 == r1) goto L58
            r0.setTintMode(r3)
        L58:
            return r0
        L59:
            java.lang.Object r3 = r3.f30493b
            android.graphics.drawable.Icon r3 = (android.graphics.drawable.Icon) r3
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            int r0 = r3.f30492a
            r1 = -1
            if (r0 != r1) goto Lc
            java.lang.Object r3 = r3.f30493b
            java.lang.String r3 = java.lang.String.valueOf(r3)
            return r3
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Icon(typ="
            r0.<init>(r1)
            int r1 = r3.f30492a
            switch(r1) {
                case 1: goto L2a;
                case 2: goto L27;
                case 3: goto L24;
                case 4: goto L21;
                case 5: goto L1e;
                case 6: goto L1b;
                default: goto L18;
            }
        L18:
            java.lang.String r1 = "UNKNOWN"
            goto L2c
        L1b:
            java.lang.String r1 = "URI_MASKABLE"
            goto L2c
        L1e:
            java.lang.String r1 = "BITMAP_MASKABLE"
            goto L2c
        L21:
            java.lang.String r1 = "URI"
            goto L2c
        L24:
            java.lang.String r1 = "DATA"
            goto L2c
        L27:
            java.lang.String r1 = "RESOURCE"
            goto L2c
        L2a:
            java.lang.String r1 = "BITMAP"
        L2c:
            r0.append(r1)
            int r1 = r3.f30492a
            switch(r1) {
                case 1: goto L7e;
                case 2: goto L59;
                case 3: goto L40;
                case 4: goto L35;
                case 5: goto L7e;
                case 6: goto L35;
                default: goto L34;
            }
        L34:
            goto L9e
        L35:
            java.lang.String r1 = " uri="
            r0.append(r1)
            java.lang.Object r1 = r3.f30493b
            r0.append(r1)
            goto L9e
        L40:
            java.lang.String r1 = " len="
            r0.append(r1)
            int r1 = r3.f30496e
            r0.append(r1)
            int r1 = r3.f30497f
            if (r1 == 0) goto L9e
            java.lang.String r1 = " off="
            r0.append(r1)
            int r1 = r3.f30497f
            r0.append(r1)
            goto L9e
        L59:
            java.lang.String r1 = " pkg="
            r0.append(r1)
            java.lang.String r1 = r3.f30501j
            r0.append(r1)
            java.lang.String r1 = " id="
            r0.append(r1)
            int r1 = r3.d()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "0x%08x"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.append(r1)
            goto L9e
        L7e:
            java.lang.String r1 = " size="
            r0.append(r1)
            java.lang.Object r1 = r3.f30493b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getWidth()
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            java.lang.Object r1 = r3.f30493b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getHeight()
            r0.append(r1)
        L9e:
            android.content.res.ColorStateList r1 = r3.f30498g
            if (r1 == 0) goto Lac
            java.lang.String r1 = " tint="
            r0.append(r1)
            android.content.res.ColorStateList r1 = r3.f30498g
            r0.append(r1)
        Lac:
            android.graphics.PorterDuff$Mode r1 = r3.f30499h
            android.graphics.PorterDuff$Mode r2 = androidx.core.graphics.drawable.IconCompat.f30491k
            if (r1 == r2) goto Lbc
            java.lang.String r1 = " mode="
            r0.append(r1)
            android.graphics.PorterDuff$Mode r3 = r3.f30499h
            r0.append(r3)
        Lbc:
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
