package com.apple.android.music.common;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p234L0.C3408a;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: com.apple.android.music.common.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C12177y {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10091c<Object>[] f43901c = {C3408a.m5306k("com.apple.android.music.common.BottomTab", EnumC12179z.values()), null};

    /* JADX INFO: renamed from: a */
    public final EnumC12179z f43902a;

    /* JADX INFO: renamed from: b */
    public final String f43903b;

    /* JADX INFO: renamed from: com.apple.android.music.common.y$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C12177y> {

        /* JADX INFO: renamed from: a */
        public static final a f43904a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f43904a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.common.BottomNavigationTab", aVar, 2);
            c18540b0.m24721j("tabId", false);
            c18540b0.m24721j("url", false);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            return new InterfaceC10091c[]{C10375a.m14870b(C12177y.f43901c[0]), C10375a.m14870b(C18566o0.f59891a)};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C12177y.f43901c;
            EnumC12179z enumC12179z = null;
            boolean z10 = true;
            int i10 = 0;
            String str = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    enumC12179z = (EnumC12179z) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], enumC12179z);
                    i10 |= 1;
                } else {
                    if (iMo24451v0 != 1) {
                        throw new C10099k(iMo24451v0);
                    }
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str);
                    i10 |= 2;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new C12177y(i10, enumC12179z, str);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C12177y value = (C12177y) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C12177y.f43901c[0], value.f43902a);
            interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, value.f43903b);
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C12177y> serializer() {
            return a.f43904a;
        }
    }

    public /* synthetic */ C12177y(int i10, EnumC12179z enumC12179z, String str) {
        if (3 != (i10 & 3)) {
            C2933e.m4762h(i10, 3, a.f43904a.getDescriptor());
            throw null;
        }
        this.f43902a = enumC12179z;
        this.f43903b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12177y)) {
            return false;
        }
        C12177y c12177y = (C12177y) obj;
        return this.f43902a == c12177y.f43902a && C19981l.m26521c(this.f43903b, c12177y.f43903b);
    }

    public final int hashCode() {
        EnumC12179z enumC12179z = this.f43902a;
        int iHashCode = (enumC12179z == null ? 0 : enumC12179z.hashCode()) * 31;
        String str = this.f43903b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "BottomNavigationTab(tabId=" + this.f43902a + ", url=" + this.f43903b + ")";
    }

    public C12177y(EnumC12179z enumC12179z, String str) {
        this.f43902a = enumC12179z;
        this.f43903b = str;
    }
}
