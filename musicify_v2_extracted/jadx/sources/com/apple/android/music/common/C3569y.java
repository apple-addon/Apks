package com.apple.android.music.common;

import fk.C4958b0;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: com.apple.android.music.common.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class C3569y {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p044bk.c<Object>[] f42695c = {L0.a.k("com.apple.android.music.common.BottomTab", EnumC3570z.values()), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC3570z f42696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42697b;

    /* JADX INFO: renamed from: com.apple.android.music.common.y$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements fk.C<C3569y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f42698a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f42698a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.common.BottomNavigationTab", aVar, 2);
            c4958b0.j("tabId", false);
            c4958b0.j("url", false);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            return new p044bk.c[]{p066ck.a.b(C3569y.f42695c[0]), p066ck.a.b(fk.o0.f58340a)};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            p044bk.c<Object>[] cVarArr = C3569y.f42695c;
            EnumC3570z enumC3570z = null;
            boolean z10 = true;
            int i10 = 0;
            String str = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    enumC3570z = (EnumC3570z) aVarE.z0(eVar, 0, cVarArr[0], enumC3570z);
                    i10 |= 1;
                } else {
                    if (iV0 != 1) {
                        throw new p044bk.k(iV0);
                    }
                    str = (String) aVarE.z0(eVar, 1, fk.o0.f58340a, str);
                    i10 |= 2;
                }
            }
            aVarE.c(eVar);
            return new C3569y(i10, enumC3570z, str);
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            C3569y value = (C3569y) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            bVarMo562e.Z(eVar, 0, C3569y.f42695c[0], value.f42696a);
            bVarMo562e.Z(eVar, 1, fk.o0.f58340a, value.f42697b);
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final p044bk.c<C3569y> serializer() {
            return a.f42698a;
        }
    }

    public /* synthetic */ C3569y(int i10, EnumC3570z enumC3570z, String str) {
        if (3 != (i10 & 3)) {
            Ji.e.h(i10, 3, a.f42698a.getDescriptor());
            throw null;
        }
        this.f42696a = enumC3570z;
        this.f42697b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3569y)) {
            return false;
        }
        C3569y c3569y = (C3569y) obj;
        return this.f42696a == c3569y.f42696a && kotlin.jvm.internal.l.c(this.f42697b, c3569y.f42697b);
    }

    public final int hashCode() {
        EnumC3570z enumC3570z = this.f42696a;
        int iHashCode = (enumC3570z == null ? 0 : enumC3570z.hashCode()) * 31;
        String str = this.f42697b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "BottomNavigationTab(tabId=" + this.f42696a + ", url=" + this.f42697b + ")";
    }

    public C3569y(EnumC3570z enumC3570z, String str) {
        this.f42696a = enumC3570z;
        this.f42697b = str;
    }
}
