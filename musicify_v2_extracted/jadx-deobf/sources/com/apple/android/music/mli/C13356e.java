package com.apple.android.music.mli;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: com.apple.android.music.mli.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C13356e {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public Integer f46723a;

    /* JADX INFO: renamed from: b */
    public String f46724b;

    /* JADX INFO: renamed from: c */
    public String f46725c;

    /* JADX INFO: renamed from: com.apple.android.music.mli.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C13356e> {

        /* JADX INFO: renamed from: a */
        public static final a f46726a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f46726a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mli.MLIIntegerResponsePayload", aVar, 3);
            c18540b0.m24721j("response", true);
            c18540b0.m24721j("replyIdentifier", true);
            c18540b0.m24721j("state", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(C18521J.f59822a);
            C18566o0 c18566o0 = C18566o0.f59891a;
            return new InterfaceC10091c[]{interfaceC10091cM14870b, C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            boolean z10 = true;
            int i10 = 0;
            Integer num = null;
            String str = null;
            String str2 = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18521J.f59822a, num);
                    i10 |= 1;
                } else if (iMo24451v0 == 1) {
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str);
                    i10 |= 2;
                } else {
                    if (iMo24451v0 != 2) {
                        throw new C10099k(iMo24451v0);
                    }
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str2);
                    i10 |= 4;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            C13356e c13356e = new C13356e();
            if ((i10 & 1) == 0) {
                c13356e.f46723a = null;
            } else {
                c13356e.f46723a = num;
            }
            if ((i10 & 2) == 0) {
                c13356e.f46724b = null;
            } else {
                c13356e.f46724b = str;
            }
            if ((i10 & 4) == 0) {
                c13356e.f46725c = null;
                return c13356e;
            }
            c13356e.f46725c = str2;
            return c13356e;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C13356e value = (C13356e) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C13356e.Companion;
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f46723a != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18521J.f59822a, value.f46723a);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f46724b != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, value.f46724b);
            }
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str = value.f46725c;
            if (zMo24452u0 || str != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C18566o0.f59891a, str);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C13356e> serializer() {
            return a.f46726a;
        }
    }
}
