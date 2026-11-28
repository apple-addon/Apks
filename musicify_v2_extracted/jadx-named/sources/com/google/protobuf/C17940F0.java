package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.protobuf.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17940F0 implements InterfaceC17984e0 {

    /* JADX INFO: renamed from: a */
    public final EnumC18016u0 f57151a;

    /* JADX INFO: renamed from: b */
    public final boolean f57152b;

    /* JADX INFO: renamed from: c */
    public final int[] f57153c;

    /* JADX INFO: renamed from: d */
    public final C17933C[] f57154d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17988g0 f57155e;

    /* JADX INFO: renamed from: com.google.protobuf.F0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f57156a;

        /* JADX INFO: renamed from: b */
        public EnumC18016u0 f57157b;

        /* JADX INFO: renamed from: c */
        public boolean f57158c;

        /* JADX INFO: renamed from: d */
        public boolean f57159d;

        /* JADX INFO: renamed from: e */
        public int[] f57160e = null;

        /* JADX INFO: renamed from: f */
        public InterfaceC17982d0 f57161f;

        public a(int i10) {
            this.f57156a = new ArrayList(i10);
        }

        /* JADX INFO: renamed from: a */
        public final C17940F0 m23222a() {
            if (this.f57158c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.f57157b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.f57158c = true;
            ArrayList arrayList = this.f57156a;
            Collections.sort(arrayList);
            return new C17940F0(this.f57157b, this.f57159d, this.f57160e, (C17933C[]) arrayList.toArray(new C17933C[0]), this.f57161f);
        }

        /* JADX INFO: renamed from: b */
        public final void m23223b(C17933C c17933c) {
            if (this.f57158c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.f57156a.add(c17933c);
        }
    }

    public C17940F0(EnumC18016u0 enumC18016u0, boolean z10, int[] iArr, C17933C[] c17933cArr, InterfaceC17982d0 interfaceC17982d0) {
        this.f57151a = enumC18016u0;
        this.f57152b = z10;
        this.f57153c = iArr;
        this.f57154d = c17933cArr;
        C17949K.m23276a(interfaceC17982d0, "defaultInstance");
        this.f57155e = interfaceC17982d0;
    }

    @Override // com.google.protobuf.InterfaceC17984e0
    /* JADX INFO: renamed from: a */
    public final boolean mo23219a() {
        return this.f57152b;
    }

    @Override // com.google.protobuf.InterfaceC17984e0
    /* JADX INFO: renamed from: b */
    public final InterfaceC17988g0 mo23220b() {
        return this.f57155e;
    }

    @Override // com.google.protobuf.InterfaceC17984e0
    /* JADX INFO: renamed from: c */
    public final EnumC18016u0 mo23221c() {
        return this.f57151a;
    }
}
