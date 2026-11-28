package B6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends B6.f {
    public static B6.l a(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r3) throws A6.b {
            B6.l r0 = new B6.l
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 0
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 1
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 2
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 3
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 100
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L3e
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L3e
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        L3e:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r3.get()
            r1 = 101(0x65, float:1.42E-43)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r1)
            if (r3 == 0) goto L57
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            if (r1 == 0) goto L57
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r3.get()
            r3.toString()
        L57:
            return r0
    }
}
