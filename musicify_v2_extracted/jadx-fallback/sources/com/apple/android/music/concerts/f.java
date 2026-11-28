package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> {
    @Override // p308oi.l
    public final kotlin.Unit invoke(com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r6 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.receiver
            com.apple.android.music.concerts.ConcertDetailsFragment r6 = (com.apple.android.music.concerts.ConcertDetailsFragment) r6
            int r0 = com.apple.android.music.concerts.ConcertDetailsFragment.f42721g
            r6.getClass()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r7.getAttributes()
            r1 = 0
            if (r0 == 0) goto L1c
            com.apple.android.music.mediaapi.models.GeoLocation r0 = r0.getGeoLocation()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L28
            java.lang.String r7 = r7.getName()
            goto L29
        L28:
            r7 = r1
        L29:
            if (r0 == 0) goto L30
            java.lang.Float r2 = r0.getLatitude()
            goto L31
        L30:
            r2 = r1
        L31:
            if (r0 == 0) goto L38
            java.lang.Float r3 = r0.getLongitude()
            goto L39
        L38:
            r3 = r1
        L39:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "geo:"
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = ","
            r4.append(r2)
            r4.append(r3)
            java.lang.String r3 = "?q="
            r4.append(r3)
            r4.append(r7)
            java.lang.String r3 = r4.toString()
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r5 = "android.intent.action.VIEW"
            r4.<init>(r5, r3)
            java.lang.String r3 = "com.google.android.apps.maps"
            r4.setPackage(r3)
            android.content.Context r3 = r6.requireContext()
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            android.content.ComponentName r3 = r4.resolveActivity(r3)
            if (r3 == 0) goto L79
            r6.startActivity(r4)
            goto Lcb
        L79:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>(r5)
            android.content.Context r4 = r6.getContext()
            if (r4 == 0) goto L8c
            r5 = 2132017630(0x7f1401de, float:1.9673544E38)
            java.lang.String r4 = r4.getString(r5)
            goto L8d
        L8c:
            r4 = r1
        L8d:
            if (r4 == 0) goto Lcb
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri$Builder r4 = r4.buildUpon()
            java.lang.String r5 = "name"
            r4.appendQueryParameter(r5, r7)
            if (r0 == 0) goto La3
            java.lang.Float r7 = r0.getLatitude()
            goto La4
        La3:
            r7 = r1
        La4:
            if (r0 == 0) goto Laa
            java.lang.Float r1 = r0.getLongitude()
        Laa:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r0.append(r2)
            r0.append(r1)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "coordinate"
            r4.appendQueryParameter(r0, r7)
            android.net.Uri r7 = r4.build()
            r3.setData(r7)
            r6.startActivity(r3)
        Lcb:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
