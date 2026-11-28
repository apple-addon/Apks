package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f17273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f17274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f17275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f17276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Boolean f17277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4720x0 f17279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.Long f17281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f17282j;

    public G1(android.content.Context r4, com.google.android.gms.internal.measurement.C4720x0 r5, java.lang.Long r6) {
            r3 = this;
            r3.<init>()
            r0 = 1
            r3.f17280h = r0
            p283ne.C5538m.h(r4)
            android.content.Context r4 = r4.getApplicationContext()
            p283ne.C5538m.h(r4)
            r3.f17273a = r4
            r3.f17281i = r6
            if (r5 == 0) goto L40
            r3.f17279g = r5
            java.lang.String r4 = r5.f53922f
            r3.f17274b = r4
            java.lang.String r4 = r5.f53921e
            r3.f17275c = r4
            java.lang.String r4 = r5.f53920d
            r3.f17276d = r4
            boolean r4 = r5.f53919c
            r3.f17280h = r4
            long r1 = r5.f53918b
            r3.f17278f = r1
            java.lang.String r4 = r5.f53924h
            r3.f17282j = r4
            android.os.Bundle r4 = r5.f53923g
            if (r4 == 0) goto L40
            java.lang.String r5 = "dataCollectionDefaultEnabled"
            boolean r4 = r4.getBoolean(r5, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.f17277e = r4
        L40:
            return
    }
}
