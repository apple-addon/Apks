package p118F9;

import p083Dh.InterfaceC0871c;

/* JADX INFO: renamed from: F9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1367m implements InterfaceC0871c<Integer, Integer, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f4141a;

    public C1367m(boolean z10) {
        this.f4141a = z10;
    }

    @Override // p083Dh.InterfaceC0871c
    public final Boolean apply(Integer num, Integer num2) throws Throwable {
        Integer num3 = num;
        Integer num4 = num2;
        if (num3.intValue() == 0) {
            return !this.f4141a ? Boolean.FALSE : Boolean.FALSE;
        }
        return Boolean.valueOf(num3.equals(num4) && num3.intValue() != 0);
    }
}
