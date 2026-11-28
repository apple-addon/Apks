package p732k9;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18554i0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.io.Serializable;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: k9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C19872m implements Serializable {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: j */
    public static final InterfaceC10091c<Object>[] f64250j = {new C18554i0(C19965G.f64588a.mo26494b(String.class), C18566o0.f59891a), null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public String[] f64251a = null;

    /* JADX INFO: renamed from: b */
    public C19870k f64252b = null;

    /* JADX INFO: renamed from: c */
    public String f64253c = null;

    /* JADX INFO: renamed from: d */
    public String f64254d = null;

    /* JADX INFO: renamed from: e */
    public String f64255e = null;

    /* JADX INFO: renamed from: f */
    public String f64256f = null;

    /* JADX INFO: renamed from: g */
    public String f64257g = null;

    /* JADX INFO: renamed from: h */
    public String f64258h = null;

    /* JADX INFO: renamed from: k9.m$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C19872m> {

        /* JADX INFO: renamed from: a */
        public static final a f64259a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f64259a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mapapi.MapApiLocationResult", aVar, 8);
            c18540b0.m24721j("displayLines", true);
            c18540b0.m24721j("location", true);
            c18540b0.m24721j("type", true);
            c18540b0.m24721j("placeType", true);
            c18540b0.m24721j("administrativeArea", true);
            c18540b0.m24721j("administrativeAreaCode", true);
            c18540b0.m24721j("locality", true);
            c18540b0.m24721j("country", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(C19872m.f64250j[0]);
            InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(C19870k.a.f64245a);
            C18566o0 c18566o0 = C18566o0.f59891a;
            return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
        }

        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String, k9.k] */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            ?? r10;
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C19872m.f64250j;
            boolean z10 = true;
            int i10 = 0;
            String[] strArr = null;
            C19870k c19870k = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                switch (iMo24451v0) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        strArr = (String[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], strArr);
                        i10 |= 1;
                        break;
                    case 1:
                        c19870k = (C19870k) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C19870k.a.f64245a, c19870k);
                        i10 |= 2;
                        break;
                    case 2:
                        str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str);
                        i10 |= 4;
                        break;
                    case 3:
                        str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str2);
                        i10 |= 8;
                        break;
                    case 4:
                        str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str3);
                        i10 |= 16;
                        break;
                    case 5:
                        str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18566o0.f59891a, str4);
                        i10 |= 32;
                        break;
                    case 6:
                        str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18566o0.f59891a, str5);
                        i10 |= 64;
                        break;
                    case 7:
                        str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, C18566o0.f59891a, str6);
                        i10 |= 128;
                        break;
                    default:
                        throw new C10099k(iMo24451v0);
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            C19872m c19872m = new C19872m();
            if ((i10 & 1) == 0) {
                r10 = 0;
                c19872m.f64251a = null;
            } else {
                r10 = 0;
                c19872m.f64251a = strArr;
            }
            if ((i10 & 2) == 0) {
                c19872m.f64252b = r10;
            } else {
                c19872m.f64252b = c19870k;
            }
            if ((i10 & 4) == 0) {
                c19872m.f64253c = r10;
            } else {
                c19872m.f64253c = str;
            }
            if ((i10 & 8) == 0) {
                c19872m.f64254d = r10;
            } else {
                c19872m.f64254d = str2;
            }
            if ((i10 & 16) == 0) {
                c19872m.f64255e = r10;
            } else {
                c19872m.f64255e = str3;
            }
            if ((i10 & 32) == 0) {
                c19872m.f64256f = r10;
            } else {
                c19872m.f64256f = str4;
            }
            if ((i10 & 64) == 0) {
                c19872m.f64257g = r10;
            } else {
                c19872m.f64257g = str5;
            }
            if ((i10 & 128) == 0) {
                c19872m.f64258h = r10;
                return c19872m;
            }
            c19872m.f64258h = str6;
            return c19872m;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C19872m value = (C19872m) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C19872m.Companion;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String[] strArr = value.f64251a;
            if (zMo24452u0 || strArr != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C19872m.f64250j[0], strArr);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            C19870k c19870k = value.f64252b;
            if (zMo24452u1 || c19870k != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C19870k.a.f64245a, c19870k);
            }
            boolean zMo24452u2 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str = value.f64253c;
            if (zMo24452u2 || str != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C18566o0.f59891a, str);
            }
            boolean zMo24452u3 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str2 = value.f64254d;
            if (zMo24452u3 || str2 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 3, C18566o0.f59891a, str2);
            }
            boolean zMo24452u4 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str3 = value.f64255e;
            if (zMo24452u4 || str3 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 4, C18566o0.f59891a, str3);
            }
            boolean zMo24452u5 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str4 = value.f64256f;
            if (zMo24452u5 || str4 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 5, C18566o0.f59891a, str4);
            }
            boolean zMo24452u6 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str5 = value.f64257g;
            if (zMo24452u6 || str5 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 6, C18566o0.f59891a, str5);
            }
            boolean zMo24452u7 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str6 = value.f64258h;
            if (zMo24452u7 || str6 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 7, C18566o0.f59891a, str6);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: k9.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C19872m> serializer() {
            return a.f64259a;
        }
    }
}
