package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f31278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f31280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31281d;

    public f0(S s10, String str, Object[] objArr) {
        this.f31278a = s10;
        this.f31279b = str;
        this.f31280c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f31281d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f31281d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.P
    public final boolean a() {
        return (this.f31281d & 2) == 2;
    }

    @Override // androidx.glance.appwidget.protobuf.P
    public final S b() {
        return this.f31278a;
    }

    @Override // androidx.glance.appwidget.protobuf.P
    public final c0 c() {
        int i10 = this.f31281d;
        if ((i10 & 1) != 0) {
            return c0.PROTO2;
        }
        return (i10 & 4) == 4 ? c0.EDITIONS : c0.PROTO3;
    }
}
