package B6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends B6.f {
    public static B6.c a(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r4, boolean r5) throws A6.b {
            B6.c r0 = new B6.c
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r4.get()
            if (r1 == 0) goto La2
            r1 = 800(0x320, float:1.121E-42)
            r2 = 1
            r3 = 0
            if (r5 != 0) goto L73
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r5.get64BitNumericProperty(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r5.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r2 = 200(0xc8, float:2.8E-43)
            r5.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r2 = 201(0xc9, float:2.82E-43)
            r5.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r2 = 202(0xca, float:2.83E-43)
            r5.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r2 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r5 = r5.getDataProperty(r2)
            if (r5 == 0) goto L53
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r5.get()
            if (r2 == 0) goto L53
            com.apple.android.mediaservices.javanative.common.Data$DataNative r5 = r5.get()
            r5.toString()
        L53:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r5 = r5.getDataProperty(r1)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r5 = r5.get()
            if (r5 == 0) goto L64
            r5.toString()
        L64:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r5.persistentID()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r4 = r4.get()
            r4.isShareable()
            return r0
        L73:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r5.persistentID()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r5 = r5.getDataProperty(r1)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r5 = r5.get()
            if (r5 == 0) goto L8b
            r5.toString()
        L8b:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r5.get64BitNumericProperty(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r4.get()
            r1 = 2
            r5.get64BitNumericProperty(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r4 = r4.get()
            r4.get32BitNumericProperty(r2)
            return r0
        La2:
            A6.b r4 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r5 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r5.<init>(r0)
            java.lang.String r0 = "ERROR Invalid SVArtist"
            r4.<init>(r0, r5)
            throw r4
    }
}
