package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class UtilsKt {
    public static final java.lang.String a(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 == 0) goto Ld
            r1 = 0
            return r1
        Ld:
            java.lang.String r0 = r1.getUniversalCloudLibraryId()
            if (r0 != 0) goto L1e
            java.lang.String r0 = r1.getCloudId()
            if (r0 != 0) goto L1e
            java.lang.String r1 = r1.catalogId()
            return r1
        L1e:
            return r0
    }

    public static final boolean b(java.lang.String r1) {
            if (r1 == 0) goto L1b
            boolean r0 = Gj.A.Q(r1)
            if (r0 == 0) goto L9
            goto L1b
        L9:
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.util.List r1 = r1.getPathSegments()
            java.lang.String r0 = "personal-mix"
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public static final boolean c(java.lang.String r1) {
            if (r1 == 0) goto L1b
            boolean r0 = Gj.A.Q(r1)
            if (r0 == 0) goto L9
            goto L1b
        L9:
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.util.List r1 = r1.getPathSegments()
            java.lang.String r0 = "personal-station"
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public static final java.lang.String d(java.lang.String r3, java.lang.String r4) {
            if (r4 == 0) goto La
            int r0 = r4.length()
            if (r0 != 0) goto L9
            goto La
        L9:
            return r4
        La:
            if (r3 == 0) goto L65
            boolean r0 = Gj.A.Q(r3)
            if (r0 == 0) goto L13
            goto L65
        L13:
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.util.List r4 = r3.getPathSegments()
            java.lang.String r0 = "getPathSegments(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Object r4 = p042bi.v.l0(r4)
            java.lang.String r4 = (java.lang.String) r4
            kotlin.jvm.internal.l.d(r4)
            boolean r0 = android.text.TextUtils.isDigitsOnly(r4)
            java.lang.String r1 = "id"
            if (r0 != 0) goto L3c
            r0 = 0
            boolean r0 = Gj.A.F(r4, r1, r0)
            if (r0 == 0) goto L3c
            java.lang.String r4 = Gj.A.g0(r4, r1)
        L3c:
            boolean r0 = Gj.A.Q(r4)
            if (r0 == 0) goto L43
            goto L65
        L43:
            boolean r0 = android.text.TextUtils.isDigitsOnly(r4)
            if (r0 != 0) goto L65
            java.util.Set r0 = r3.getQueryParameterNames()
            boolean r2 = r0.contains(r1)
            if (r2 == 0) goto L58
            java.lang.String r3 = r3.getQueryParameter(r1)
            return r3
        L58:
            java.lang.String r1 = "ids"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L65
            java.lang.String r3 = r3.getQueryParameter(r1)
            return r3
        L65:
            return r4
    }

    public static final androidx.lifecycle.MediatorLiveData e(androidx.lifecycle.H r5, androidx.lifecycle.H r6) {
            java.lang.String r0 = "a"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "b"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.A r3 = new com.apple.android.music.collection.mediaapi.viewmodel.A
            r3.<init>(r1, r2, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            r0.addSource(r5, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.B r5 = new com.apple.android.music.collection.mediaapi.viewmodel.B
            r3 = 0
            r5.<init>(r2, r1, r0, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r5)
            r0.addSource(r6, r1)
            return r0
    }
}
