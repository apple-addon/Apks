package com.apple.android.music.mli;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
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

/* JADX INFO: renamed from: com.apple.android.music.mli.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C13358g {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public c f46736a;

    /* JADX INFO: renamed from: b */
    public String f46737b;

    /* JADX INFO: renamed from: com.apple.android.music.mli.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C13358g> {

        /* JADX INFO: renamed from: a */
        public static final a f46738a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f46738a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mli.MLIResponsePayload", aVar, 2);
            c18540b0.m24721j("response", true);
            c18540b0.m24721j("replyIdentifier", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            return new InterfaceC10091c[]{C10375a.m14870b(c.a.f46742a), C10375a.m14870b(C18566o0.f59891a)};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            boolean z10 = true;
            int i10 = 0;
            c cVar = null;
            String str = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    cVar = (c) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, c.a.f46742a, cVar);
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
            C13358g c13358g = new C13358g();
            if ((i10 & 1) == 0) {
                c13358g.f46736a = null;
            } else {
                c13358g.f46736a = cVar;
            }
            if ((i10 & 2) == 0) {
                c13358g.f46737b = null;
                return c13358g;
            }
            c13358g.f46737b = str;
            return c13358g;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C13358g value = (C13358g) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C13358g.Companion;
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f46736a != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, c.a.f46742a, value.f46736a);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f46737b != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, value.f46737b);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C13358g> serializer() {
            return a.f46738a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.g$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC10096h
    public static final class c {
        public static final b Companion = new b();

        /* JADX INFO: renamed from: a */
        public String f46739a;

        /* JADX INFO: renamed from: b */
        public String f46740b;

        /* JADX INFO: renamed from: c */
        public String f46741c;

        /* JADX INFO: renamed from: com.apple.android.music.mli.g$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC8527d
        public /* synthetic */ class a implements InterfaceC18513C<c> {

            /* JADX INFO: renamed from: a */
            public static final a f46742a;
            private static final InterfaceC18177e descriptor;

            static {
                a aVar = new a();
                f46742a = aVar;
                C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mli.MLIResponsePayload.Response", aVar, 3);
                c18540b0.m24721j("authorizationCode", true);
                c18540b0.m24721j("state", true);
                c18540b0.m24721j("params", true);
                descriptor = c18540b0;
            }

            @Override // fk.InterfaceC18513C
            public final InterfaceC10091c<?>[] childSerializers() {
                C18566o0 c18566o0 = C18566o0.f59891a;
                return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
            }

            @Override // p569bk.InterfaceC10090b
            public final Object deserialize(InterfaceC18340c decoder) {
                C19981l.m26525g(decoder, "decoder");
                InterfaceC18177e interfaceC18177e = descriptor;
                InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
                boolean z10 = true;
                int i10 = 0;
                String str = null;
                String str2 = null;
                String str3 = null;
                while (z10) {
                    int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                    if (iMo24451v0 == -1) {
                        z10 = false;
                    } else if (iMo24451v0 == 0) {
                        str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                        i10 |= 1;
                    } else if (iMo24451v0 == 1) {
                        str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str2);
                        i10 |= 2;
                    } else {
                        if (iMo24451v0 != 2) {
                            throw new C10099k(iMo24451v0);
                        }
                        str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str3);
                        i10 |= 4;
                    }
                }
                interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
                c cVar = new c();
                if ((i10 & 1) == 0) {
                    cVar.f46739a = null;
                } else {
                    cVar.f46739a = str;
                }
                if ((i10 & 2) == 0) {
                    cVar.f46740b = null;
                } else {
                    cVar.f46740b = str2;
                }
                if ((i10 & 4) == 0) {
                    cVar.f46741c = null;
                    return cVar;
                }
                cVar.f46741c = str3;
                return cVar;
            }

            @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
            public final InterfaceC18177e getDescriptor() {
                return descriptor;
            }

            @Override // p569bk.InterfaceC10098j
            public final void serialize(InterfaceC18341d encoder, Object obj) {
                c value = (c) obj;
                C19981l.m26525g(encoder, "encoder");
                C19981l.m26525g(value, "value");
                InterfaceC18177e interfaceC18177e = descriptor;
                InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
                b bVar = c.Companion;
                if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f46739a != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18566o0.f59891a, value.f46739a);
                }
                if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f46740b != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, value.f46740b);
                }
                if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f46741c != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C18566o0.f59891a, value.f46741c);
                }
                interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.mli.g$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            public final InterfaceC10091c<c> serializer() {
                return a.f46742a;
            }
        }
    }
}
