package B6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends B6.f {
    public static B6.g a(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r3) throws A6.b {
            B6.g r0 = new B6.g
            r0.<init>()
            B6.f$a r1 = B6.f.a.NONE
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            if (r1 == 0) goto L65
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto L20
            r1.toString()
        L20:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r1.persistentID()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 0
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            int r1 = r1.downloadState()
            B6.f.a.a(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 600(0x258, float:8.41E-43)
            r1.getStringProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 200(0xc8, float:2.8E-43)
            r1.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 201(0xc9, float:2.82E-43)
            r1.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r1.isShareable()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r3.get()
            r1 = 1
            r3.get64BitNumericProperty(r1)
            return r0
        L65:
            A6.b r3 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVGenre"
            r3.<init>(r1, r0)
            throw r3
    }
}
