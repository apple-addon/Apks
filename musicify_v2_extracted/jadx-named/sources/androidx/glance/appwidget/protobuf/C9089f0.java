package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9089f0 implements InterfaceC9068P {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9070S f31742a;

    /* JADX INFO: renamed from: b */
    public final String f31743b;

    /* JADX INFO: renamed from: c */
    public final Object[] f31744c;

    /* JADX INFO: renamed from: d */
    public final int f31745d;

    public C9089f0(InterfaceC9070S interfaceC9070S, String str, Object[] objArr) {
        this.f31742a = interfaceC9070S;
        this.f31743b = str;
        this.f31744c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f31745d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f31745d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9068P
    /* JADX INFO: renamed from: a */
    public final boolean mo12407a() {
        return (this.f31745d & 2) == 2;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9068P
    /* JADX INFO: renamed from: b */
    public final InterfaceC9070S mo12408b() {
        return this.f31742a;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9068P
    /* JADX INFO: renamed from: c */
    public final EnumC9083c0 mo12409c() {
        int i10 = this.f31745d;
        if ((i10 & 1) != 0) {
            return EnumC9083c0.PROTO2;
        }
        return (i10 & 4) == 4 ? EnumC9083c0.EDITIONS : EnumC9083c0.PROTO3;
    }
}
