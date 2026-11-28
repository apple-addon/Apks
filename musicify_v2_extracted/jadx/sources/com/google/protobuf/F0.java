package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F0 implements InterfaceC4885e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC4916u0 f55674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f55675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f55676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C[] f55677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC4889g0 f55678e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f55679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public EnumC4916u0 f55680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f55681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f55682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f55683e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public InterfaceC4883d0 f55684f;

        public a(int i10) {
            this.f55679a = new ArrayList(i10);
        }

        public final F0 a() {
            if (this.f55681c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.f55680b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.f55681c = true;
            ArrayList arrayList = this.f55679a;
            Collections.sort(arrayList);
            return new F0(this.f55680b, this.f55682d, this.f55683e, (C[]) arrayList.toArray(new C[0]), this.f55684f);
        }

        public final void b(C c10) {
            if (this.f55681c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.f55679a.add(c10);
        }
    }

    public F0(EnumC4916u0 enumC4916u0, boolean z10, int[] iArr, C[] cArr, InterfaceC4883d0 interfaceC4883d0) {
        this.f55674a = enumC4916u0;
        this.f55675b = z10;
        this.f55676c = iArr;
        this.f55677d = cArr;
        K.a(interfaceC4883d0, "defaultInstance");
        this.f55678e = interfaceC4883d0;
    }

    @Override // com.google.protobuf.InterfaceC4885e0
    public final boolean a() {
        return this.f55675b;
    }

    @Override // com.google.protobuf.InterfaceC4885e0
    public final InterfaceC4889g0 b() {
        return this.f55678e;
    }

    @Override // com.google.protobuf.InterfaceC4885e0
    public final EnumC4916u0 c() {
        return this.f55674a;
    }
}
