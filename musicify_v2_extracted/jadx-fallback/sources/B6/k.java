package B6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends B6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f917k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.String f918m;

    public static B6.k a(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r10) throws A6.b {
            B6.k r0 = new B6.k
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            if (r1 == 0) goto L1ba
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            long r1 = r1.persistentID()
            r0.f907a = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto L28
            r1.toString()
        L28:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 1
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r3 = 2
            r1.get64BitNumericProperty(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r3 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r3)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto L4e
            java.lang.String r1 = r1.toString()
            r0.f908b = r1
        L4e:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r3 = 400(0x190, float:5.6E-43)
            boolean r1 = r1.getBooleanProperty(r3)
            r0.f909c = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r3 = 401(0x191, float:5.62E-43)
            boolean r1 = r1.getBooleanProperty(r3)
            r0.f910d = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r3 = 0
            long r4 = r1.get64BitNumericProperty(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r6 = 4
            long r6 = r1.get64BitNumericProperty(r6)
            r0.f911e = r6
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r6 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r6)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto L8d
            r1.toString()
        L8d:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r6 = 801(0x321, float:1.122E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r6)
            r6 = 0
            if (r1 == 0) goto Lb4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r8 = r1.get()
            if (r8 == 0) goto Lb4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r8 = r1.get()
            long r8 = r8.getLength()
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 <= 0) goto Lb4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        Lb4:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 600(0x258, float:8.41E-43)
            r1.getStringProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 402(0x192, float:5.63E-43)
            boolean r1 = r1.getBooleanProperty(r8)
            r0.f912f = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 403(0x193, float:5.65E-43)
            boolean r1 = r1.getBooleanProperty(r8)
            r0.f913g = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 404(0x194, float:5.66E-43)
            boolean r1 = r1.getBooleanProperty(r8)
            r0.f914h = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 405(0x195, float:5.68E-43)
            r1.getBooleanProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 200(0xc8, float:2.8E-43)
            r1.get32BitNumericProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 406(0x196, float:5.69E-43)
            r1.getBooleanProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            boolean r1 = r1.isShareable()
            r0.f915i = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r8 = 601(0x259, float:8.42E-43)
            r1.getStringProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            int r1 = r1.downloadState()
            B6.f.a.a(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            int r1 = r1.likeState()
            r0.f916j = r1
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L135
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r4 = 407(0x197, float:5.7E-43)
            boolean r1 = r1.getBooleanProperty(r4)
            if (r1 != 0) goto L135
            goto L136
        L135:
            r2 = r3
        L136:
            r0.f917k = r2
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 409(0x199, float:5.73E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.l = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 602(0x25a, float:8.44E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            r0.f918m = r1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 5
            r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 410(0x19a, float:5.75E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 201(0xc9, float:2.82E-43)
            r1.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 202(0xca, float:2.83E-43)
            r1.get32BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 805(0x325, float:1.128E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L18c
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L18c
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            r1.toString()
        L18c:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 603(0x25b, float:8.45E-43)
            r1.getStringProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 412(0x19c, float:5.77E-43)
            r1.getBooleanProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 604(0x25c, float:8.46E-43)
            r1.getStringProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 605(0x25d, float:8.48E-43)
            r1.getStringProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r10 = r10.get()
            r1 = 414(0x19e, float:5.8E-43)
            r10.getBooleanProperty(r1)
            return r0
        L1ba:
            A6.b r10 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVPlaylist"
            r10.<init>(r1, r0)
            throw r10
    }
}
