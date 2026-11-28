package B6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends B6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public B6.i.a f906c;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<B6.i.a> {
        private static final /* synthetic */ B6.i.a[] $VALUES = null;
        public static final B6.i.a MediaTypeMovie = null;
        public static final B6.i.a MediaTypeMusicVideo = null;
        public static final B6.i.a MediaTypeSong = null;
        public static final B6.i.a MediaTypeTVShow = null;

        static {
                B6.i$a r0 = new B6.i$a
                java.lang.String r1 = "MediaTypeSong"
                r2 = 0
                r0.<init>(r1, r2)
                B6.i.a.MediaTypeSong = r0
                B6.i$a r1 = new B6.i$a
                java.lang.String r2 = "MediaTypeMusicVideo"
                r3 = 1
                r1.<init>(r2, r3)
                B6.i.a.MediaTypeMusicVideo = r1
                B6.i$a r2 = new B6.i$a
                java.lang.String r3 = "MediaTypeTVShow"
                r4 = 2
                r2.<init>(r3, r4)
                B6.i.a.MediaTypeTVShow = r2
                B6.i$a r3 = new B6.i$a
                java.lang.String r4 = "MediaTypeMovie"
                r5 = 3
                r3.<init>(r4, r5)
                B6.i.a.MediaTypeMovie = r3
                B6.i$a[] r0 = new B6.i.a[]{r0, r1, r2, r3}
                B6.i.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static B6.i.a valueOf(java.lang.String r1) {
                java.lang.Class<B6.i$a> r0 = B6.i.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                B6.i$a r1 = (B6.i.a) r1
                return r1
        }

        public static B6.i.a[] values() {
                B6.i$a[] r0 = B6.i.a.$VALUES
                java.lang.Object r0 = r0.clone()
                B6.i$a[] r0 = (B6.i.a[]) r0
                return r0
        }
    }

    public static B6.i a(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r9) throws A6.b {
            B6.i r0 = new B6.i
            r0.<init>()
            r1 = 0
            r0.f904a = r1
            java.lang.String r1 = ""
            r0.f905b = r1
            B6.i$a r1 = B6.i.a.MediaTypeSong
            r0.f906c = r1
            B6.f$a r2 = B6.f.a.NONE
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            if (r2 == 0) goto L320
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r3 = 809(0x329, float:1.134E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r3)
            if (r2 == 0) goto L32
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r2.get()
            if (r3 == 0) goto L32
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L32:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r3 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r3)
            if (r2 == 0) goto L4b
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r2.get()
            if (r4 == 0) goto L4b
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L4b:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            long r4 = r2.persistentID()
            r0.f904a = r4
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r4 = 801(0x321, float:1.122E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r4)
            if (r2 == 0) goto L6e
            com.apple.android.mediaservices.javanative.common.Data$DataNative r5 = r2.get()
            if (r5 == 0) goto L6e
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L6e:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r5 = 0
            r2.get64BitNumericProperty(r5)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r5 = 1
            r2.get64BitNumericProperty(r5)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r5 = 2
            r2.get64BitNumericProperty(r5)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r5 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r5)
            if (r2 == 0) goto La2
            com.apple.android.mediaservices.javanative.common.Data$DataNative r6 = r2.get()
            if (r6 == 0) goto La2
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            java.lang.String r2 = r2.toString()
            r0.f905b = r2
        La2:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 3
            r2.get64BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 4
            r2.get64BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 6
            r2.get64BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 400(0x190, float:5.6E-43)
            r2.getBooleanProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 9
            r2.get64BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 200(0xc8, float:2.8E-43)
            r2.get32BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 201(0xc9, float:2.82E-43)
            r2.get32BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 202(0xca, float:2.83E-43)
            r2.get32BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 401(0x191, float:5.62E-43)
            r2.getBooleanProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 402(0x192, float:5.63E-43)
            r2.getBooleanProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r6 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r6)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            if (r2 == 0) goto L118
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r6)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L118:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r7 = 804(0x324, float:1.127E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r7)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            if (r2 == 0) goto L137
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r7)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L137:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r8 = 203(0xcb, float:2.84E-43)
            r2.get32BitNumericProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r8 = 204(0xcc, float:2.86E-43)
            r2.get32BitNumericProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r9.get()
            r8 = 206(0xce, float:2.89E-43)
            int r2 = r2.get32BitNumericProperty(r8)
            r8 = 8
            if (r2 != r8) goto L15a
            r0.f906c = r1
            goto L174
        L15a:
            r1 = 1032(0x408, float:1.446E-42)
            if (r2 != r1) goto L163
            B6.i$a r1 = B6.i.a.MediaTypeMusicVideo
            r0.f906c = r1
            goto L174
        L163:
            r1 = 2048(0x800, float:2.87E-42)
            if (r2 != r1) goto L16c
            B6.i$a r1 = B6.i.a.MediaTypeMovie
            r0.f906c = r1
            goto L174
        L16c:
            r1 = 512(0x200, float:7.17E-43)
            if (r2 != r1) goto L174
            B6.i$a r1 = B6.i.a.MediaTypeTVShow
            r0.f906c = r1
        L174:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 404(0x194, float:5.66E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 405(0x195, float:5.68E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r1.isShareable()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 601(0x259, float:8.42E-43)
            r1.getStringProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            int r1 = r1.downloadState()
            B6.f.a.a(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 806(0x326, float:1.13E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto L1c0
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        L1c0:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 406(0x196, float:5.69E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 407(0x197, float:5.7E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 807(0x327, float:1.131E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto L1f1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        L1f1:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 408(0x198, float:5.72E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 409(0x199, float:5.73E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 810(0x32a, float:1.135E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto L222
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        L222:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 207(0xcf, float:2.9E-43)
            r1.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 805(0x325, float:1.128E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 600(0x258, float:8.41E-43)
            r1.getStringProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 10
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 11
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 1000(0x3e8, float:1.401E-42)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r1 = r1.getEntity(r2)
            if (r1 == 0) goto L2e2
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()
            if (r2 == 0) goto L2e2
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()
            if (r2 == 0) goto L2e2
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r3)
            if (r2 == 0) goto L286
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r2.get()
            if (r3 == 0) goto L286
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L286:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r4)
            if (r2 == 0) goto L29d
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r2.get()
            if (r3 == 0) goto L29d
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L29d:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r5)
            if (r2 == 0) goto L2b4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r2.get()
            if (r3 == 0) goto L2b4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L2b4:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r6)
            if (r2 == 0) goto L2cb
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r2.get()
            if (r3 == 0) goto L2cb
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r2.get()
            r2.toString()
        L2cb:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r1.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r7)
            if (r1 == 0) goto L2e2
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L2e2
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        L2e2:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 208(0xd0, float:2.91E-43)
            r1.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 812(0x32c, float:1.138E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L304
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L304
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        L304:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 211(0xd3, float:2.96E-43)
            r1.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 410(0x19a, float:5.75E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r9 = r9.get()
            r1 = 216(0xd8, float:3.03E-43)
            r9.get32BitNumericProperty(r1)
            return r0
        L320:
            A6.b r9 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVTrack"
            r9.<init>(r1, r0)
            throw r9
    }
}
