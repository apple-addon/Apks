package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17739d0 implements InterfaceC17720N {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17722P f56899a;

    /* JADX INFO: renamed from: b */
    public final String f56900b;

    /* JADX INFO: renamed from: c */
    public final Object[] f56901c;

    /* JADX INFO: renamed from: d */
    public final int f56902d;

    public C17739d0(InterfaceC17722P interfaceC17722P, String str, Object[] objArr) {
        this.f56899a = interfaceC17722P;
        this.f56900b = str;
        this.f56901c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f56902d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f56902d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17720N
    /* JADX INFO: renamed from: a */
    public final boolean mo22624a() {
        return (this.f56902d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17720N
    /* JADX INFO: renamed from: b */
    public final InterfaceC17722P mo22625b() {
        return this.f56899a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17720N
    /* JADX INFO: renamed from: c */
    public final EnumC17733a0 mo22626c() {
        return (this.f56902d & 1) == 1 ? EnumC17733a0.PROTO2 : EnumC17733a0.PROTO3;
    }
}
