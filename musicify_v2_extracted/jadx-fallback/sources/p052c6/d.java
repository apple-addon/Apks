package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p052c6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.Uri f36570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f36571b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c6.h.a<android.net.Uri> {
        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r2, p178i6.k r3) {
                r1 = this;
                android.net.Uri r2 = (android.net.Uri) r2
                java.lang.String r1 = r2.getScheme()
                java.lang.String r0 = "content"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 != 0) goto L10
                r1 = 0
                return r1
            L10:
                c6.d r1 = new c6.d
                r1.<init>(r2, r3)
                return r1
        }
    }

    public d(android.net.Uri r1, p178i6.k r2) {
            r0 = this;
            r0.<init>()
            r0.f36570a = r1
            r0.f36571b = r2
            return
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r8) {
            r7 = this;
            i6.k r8 = r7.f36571b
            android.content.Context r0 = r8.f59636a
            android.content.ContentResolver r0 = r0.getContentResolver()
            android.net.Uri r7 = r7.f36570a
            java.lang.String r1 = r7.getAuthority()
            java.lang.String r2 = "com.android.contacts"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            java.lang.String r2 = "'."
            r3 = 0
            if (r1 == 0) goto L50
            java.lang.String r1 = r7.getLastPathSegment()
            java.lang.String r4 = "display_photo"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L50
            java.lang.String r1 = "r"
            android.content.res.AssetFileDescriptor r1 = r0.openAssetFileDescriptor(r7, r1)
            if (r1 == 0) goto L31
            java.io.FileInputStream r3 = r1.createInputStream()
        L31:
            if (r3 == 0) goto L35
            goto Le5
        L35:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to find a contact photo associated with '"
            r8.<init>(r0)
            r8.append(r7)
            r8.append(r2)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L50:
            java.lang.String r1 = r7.getAuthority()
            java.lang.String r4 = "media"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 != 0) goto L5e
            goto Ldf
        L5e:
            java.util.List r1 = r7.getPathSegments()
            int r4 = r1.size()
            r5 = 3
            if (r4 < r5) goto Ldf
            int r5 = r4 + (-3)
            java.lang.Object r5 = r1.get(r5)
            java.lang.String r6 = "audio"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto Ldf
            int r4 = r4 + (-2)
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r4 = "albums"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto Ldf
            j6.g r1 = r8.f59639d
            j6.a r4 = r1.f60225a
            boolean r5 = r4 instanceof p198j6.a.C0719a
            if (r5 == 0) goto L90
            j6.a$a r4 = (p198j6.a.C0719a) r4
            goto L91
        L90:
            r4 = r3
        L91:
            if (r4 == 0) goto Lb4
            j6.a r1 = r1.f60226b
            boolean r5 = r1 instanceof p198j6.a.C0719a
            if (r5 == 0) goto L9c
            j6.a$a r1 = (p198j6.a.C0719a) r1
            goto L9d
        L9c:
            r1 = r3
        L9d:
            if (r1 == 0) goto Lb4
            android.os.Bundle r5 = new android.os.Bundle
            r6 = 1
            r5.<init>(r6)
            android.graphics.Point r6 = new android.graphics.Point
            int r4 = r4.f60219a
            int r1 = r1.f60219a
            r6.<init>(r4, r1)
            java.lang.String r1 = "android.content.extra.SIZE"
            r5.putParcelable(r1, r6)
            goto Lb5
        Lb4:
            r5 = r3
        Lb5:
            java.lang.String r1 = "image/*"
            android.content.res.AssetFileDescriptor r1 = r0.openTypedAssetFile(r7, r1, r5, r3)
            if (r1 == 0) goto Lc1
            java.io.FileInputStream r3 = r1.createInputStream()
        Lc1:
            if (r3 == 0) goto Lc4
            goto Le5
        Lc4:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to find a music thumbnail associated with '"
            r8.<init>(r0)
            r8.append(r7)
            r8.append(r2)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        Ldf:
            java.io.InputStream r3 = r0.openInputStream(r7)
            if (r3 == 0) goto L10a
        Le5:
            c6.m r1 = new c6.m
            wk.r r2 = wk.v.f(r3)
            wk.C r2 = wk.v.b(r2)
            Z5.e r3 = new Z5.e
            r3.<init>()
            Z5.t r4 = new Z5.t
            Z5.r r5 = new Z5.r
            android.content.Context r8 = r8.f59636a
            r5.<init>(r8)
            r4.<init>(r2, r5, r3)
            java.lang.String r7 = r0.getType(r7)
            Z5.f r8 = Z5.f.DISK
            r1.<init>(r4, r7, r8)
            return r1
        L10a:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to open '"
            r8.<init>(r0)
            r8.append(r7)
            r8.append(r2)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
    }
}
