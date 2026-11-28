package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f55425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f55427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55428d;

    public d0(P p8, String str, Object[] objArr) {
        this.f55425a = p8;
        this.f55426b = str;
        this.f55427c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f55428d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f55428d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public final boolean a() {
        return (this.f55428d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public final P b() {
        return this.f55425a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public final a0 c() {
        return (this.f55428d & 1) == 1 ? a0.PROTO2 : a0.PROTO3;
    }
}
