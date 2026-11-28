package p064Ck;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;
import p418U.InterfaceC6526l;

/* JADX INFO: renamed from: Ck.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0707o0 implements InterfaceC0700l<InterfaceC6526l> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC6526l f2385a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC4150D0 f2386b;

    public C0707o0(InterfaceC6526l interfaceC6526l, EnumC4150D0 enumC4150D0) {
        this.f2385a = interfaceC6526l;
        this.f2386b = enumC4150D0;
    }

    @Override // p064Ck.InterfaceC0700l
    /* JADX INFO: renamed from: a */
    public final long mo1264a() {
        int size = this.f2385a.getSize();
        EnumC4150D0 orientation = this.f2386b;
        C19981l.m26525g(orientation, "orientation");
        int i10 = C0653A0.a.f2197a[orientation.ordinal()];
        if (i10 == 1) {
            return (((long) size) & 4294967295L) | (((long) 0) << 32);
        }
        if (i10 == 2) {
            return (((long) size) << 32) | (4294967295L & ((long) 0));
        }
        throw new C8537n();
    }

    @Override // p064Ck.InterfaceC0700l
    /* JADX INFO: renamed from: d */
    public final long mo1265d() {
        return C0653A0.m1249a(this.f2386b, this.f2385a.mo8727a());
    }

    @Override // p064Ck.InterfaceC0700l
    public final InterfaceC6526l getData() {
        return this.f2385a;
    }

    @Override // p064Ck.InterfaceC0700l
    public final int getIndex() {
        return this.f2385a.getIndex();
    }

    @Override // p064Ck.InterfaceC0700l
    public final Object getKey() {
        return this.f2385a.getKey();
    }
}
