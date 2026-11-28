package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8925e0 implements InterfaceC8905O {

    /* JADX INFO: renamed from: a */
    public final AbstractC8957w f31112a;

    /* JADX INFO: renamed from: b */
    public final String f31113b;

    /* JADX INFO: renamed from: c */
    public final Object[] f31114c;

    /* JADX INFO: renamed from: d */
    public final int f31115d;

    public C8925e0(AbstractC8957w abstractC8957w, String str, Object[] objArr) {
        this.f31112a = abstractC8957w;
        this.f31113b = str;
        this.f31114c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f31115d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f31115d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8905O
    /* JADX INFO: renamed from: a */
    public final boolean mo11749a() {
        return (this.f31115d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8905O
    /* JADX INFO: renamed from: b */
    public final InterfaceC8907Q mo11750b() {
        return this.f31112a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8905O
    /* JADX INFO: renamed from: c */
    public final EnumC8919b0 mo11751c() {
        int i10 = this.f31115d;
        if ((i10 & 1) != 0) {
            return EnumC8919b0.PROTO2;
        }
        return (i10 & 4) == 4 ? EnumC8919b0.EDITIONS : EnumC8919b0.PROTO3;
    }
}
