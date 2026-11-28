package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2849w f30657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f30659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30660d;

    public e0(AbstractC2849w abstractC2849w, String str, Object[] objArr) {
        this.f30657a = abstractC2849w;
        this.f30658b = str;
        this.f30659c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f30660d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f30660d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final boolean a() {
        return (this.f30660d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final Q b() {
        return this.f30657a;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final b0 c() {
        int i10 = this.f30660d;
        if ((i10 & 1) != 0) {
            return b0.PROTO2;
        }
        return (i10 & 4) == 4 ? b0.EDITIONS : b0.PROTO3;
    }
}
