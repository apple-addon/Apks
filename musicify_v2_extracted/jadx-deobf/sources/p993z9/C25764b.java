package p993z9;

import ai.C8541r;
import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.storeapi.model.BagConfig;
import dk.InterfaceC18177e;
import fi.EnumC18475a;
import fk.C18540b0;
import fk.C18554i0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import gi.AbstractC18775c;
import java.io.Serializable;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p149Gj.C1717h;
import p149Gj.C1720k;
import p149Gj.C1723n;
import p150H.C1787a;
import p195J3.C2446B;
import p195J3.C2519q;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.C18823r;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p950x9.C25009d1;

/* JADX INFO: renamed from: z9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25764b {

    /* JADX INFO: renamed from: a */
    public static final C25764b f89235a = new C25764b();

    /* JADX INFO: renamed from: b */
    public static a[] f89236b;

    /* JADX INFO: renamed from: z9.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f89241a;

        /* JADX INFO: renamed from: b */
        public final String f89242b;

        /* JADX INFO: renamed from: c */
        public final String f89243c;

        /* JADX INFO: renamed from: d */
        public final String f89244d;

        /* JADX INFO: renamed from: e */
        public final String f89245e;

        /* JADX INFO: renamed from: f */
        public final String f89246f;

        public b() {
            this(null, null, null, null, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f89241a, bVar.f89241a) && C19981l.m26521c(this.f89242b, bVar.f89242b) && C19981l.m26521c(this.f89243c, bVar.f89243c) && C19981l.m26521c(this.f89244d, bVar.f89244d) && C19981l.m26521c(this.f89245e, bVar.f89245e) && C19981l.m26521c(this.f89246f, bVar.f89246f);
        }

        public final int hashCode() {
            String str = this.f89241a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f89242b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f89243c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f89244d;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f89245e;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f89246f;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaApiUrlData(featureName=");
            sb2.append(this.f89241a);
            sb2.append(", id=");
            sb2.append(this.f89242b);
            sb2.append(", countryCode=");
            sb2.append(this.f89243c);
            sb2.append(", genre=");
            sb2.append(this.f89244d);
            sb2.append(", trackId=");
            sb2.append(this.f89245e);
            sb2.append(", chartId=");
            return C2446B.m3847a(sb2, this.f89246f, ")");
        }

        public b(String str, String str2, String str3, String str4, String str5, String str6) {
            this.f89241a = str;
            this.f89242b = str2;
            this.f89243c = str3;
            this.f89244d = str4;
            this.f89245e = str5;
            this.f89246f = str6;
        }
    }

    static {
        C19965G.f64588a.mo26494b(C25764b.class).mo26515i();
    }

    /* JADX INFO: renamed from: b */
    public static String m32187b(String str, C1720k.b bVar) {
        try {
            C1717h c1717hMo2930v = bVar.mo2930v(str);
            if (c1717hMo2930v != null) {
                return c1717hMo2930v.f5599a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.Serializable, z9.b$a[]] */
    /* JADX INFO: renamed from: a */
    public final Serializable m32188a(AbstractC18775c abstractC18775c) {
        C25765c c25765c;
        if (abstractC18775c instanceof C25765c) {
            c25765c = (C25765c) abstractC18775c;
            int i10 = c25765c.f89249c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25765c.f89249c = i10 - Integer.MIN_VALUE;
            } else {
                c25765c = new C25765c(this, abstractC18775c);
            }
        } else {
            c25765c = new C25765c(this, abstractC18775c);
        }
        Object objM30580K0 = c25765c.f89247a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25765c.f89249c;
        if (i11 == 0) {
            C8541r.m11034b(objM30580K0);
            if (f89236b == null) {
                BagConfig bagConfigM3016b = C1787a.m3016b();
                String str = bagConfigM3016b != null ? (String) C2519q.m4019a(bagConfigM3016b, "url-regex-map", "") : null;
                if (str != null && str.length() != 0) {
                    InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                    c25765c.f89249c = 1;
                    objM30580K0 = ((C24445Q) interfaceC24474aM1576h).m30580K0(str, c25765c);
                    if (objM30580K0 == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return f89236b;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM30580K0);
        String str2 = (String) objM30580K0;
        if (str2 != null && str2.length() != 0) {
            C18823r c18823r = C25009d1.a.f85259a;
            c18823r.getClass();
            a[] aVarArr = (a[]) c18823r.m25051b(new C18554i0(C19965G.f64588a.mo26494b(a.class), a.Companion.serializer()), str2);
            f89236b = aVarArr;
            if (aVarArr != null) {
                for (a aVar : aVarArr) {
                    String str3 = aVar.f89237a;
                    String str4 = aVar.f89238b;
                    if (str4 == null) {
                        str4 = "";
                    }
                    aVar.f89239c = new C1723n(str4);
                }
            }
        }
        return f89236b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m32189c(String str, AbstractC18775c abstractC18775c) {
        C25766d c25766d;
        b bVar;
        C1720k c1720kM2936b;
        if (abstractC18775c instanceof C25766d) {
            c25766d = (C25766d) abstractC18775c;
            int i10 = c25766d.f89253d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25766d.f89253d = i10 - Integer.MIN_VALUE;
            } else {
                c25766d = new C25766d(this, abstractC18775c);
            }
        } else {
            c25766d = new C25766d(this, abstractC18775c);
        }
        Object objM32188a = c25766d.f89251b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25766d.f89253d;
        if (i11 == 0) {
            C8541r.m11034b(objM32188a);
            c25766d.f89250a = str;
            c25766d.f89253d = 1;
            objM32188a = m32188a(c25766d);
            if (objM32188a == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c25766d.f89250a;
            C8541r.m11034b(objM32188a);
        }
        a[] aVarArr = (a[]) objM32188a;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                C1723n c1723n = aVar.f89239c;
                C1720k.b bVar2 = (c1723n == null || (c1720kM2936b = c1723n.m2936b(str)) == null) ? null : c1720kM2936b.f5603c;
                if (bVar2 != null) {
                    f89235a.getClass();
                    bVar = new b(aVar.f89237a, m32187b("id", bVar2), m32187b("cc", bVar2), m32187b("genre", bVar2), m32187b("trackId", bVar2), m32187b("chartId", bVar2));
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    return bVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: z9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC10096h
    public static final class a {
        public static final b Companion = new b();

        /* JADX INFO: renamed from: a */
        public final String f89237a;

        /* JADX INFO: renamed from: b */
        public final String f89238b;

        /* JADX INFO: renamed from: c */
        public C1723n f89239c;

        /* JADX INFO: renamed from: z9.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC8527d
        public /* synthetic */ class C26310a implements InterfaceC18513C<a> {

            /* JADX INFO: renamed from: a */
            public static final C26310a f89240a;
            private static final InterfaceC18177e descriptor;

            static {
                C26310a c26310a = new C26310a();
                f89240a = c26310a;
                C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.others.MediaApiUrlUtil.MediaApiRegex", c26310a, 2);
                c18540b0.m24721j("feature", true);
                c18540b0.m24721j("pattern", true);
                descriptor = c18540b0;
            }

            @Override // fk.InterfaceC18513C
            public final InterfaceC10091c<?>[] childSerializers() {
                C18566o0 c18566o0 = C18566o0.f59891a;
                return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
            }

            @Override // p569bk.InterfaceC10090b
            public final Object deserialize(InterfaceC18340c decoder) {
                C19981l.m26525g(decoder, "decoder");
                InterfaceC18177e interfaceC18177e = descriptor;
                InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
                String str = null;
                boolean z10 = true;
                int i10 = 0;
                String str2 = null;
                while (z10) {
                    int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                    if (iMo24451v0 == -1) {
                        z10 = false;
                    } else if (iMo24451v0 == 0) {
                        str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                        i10 |= 1;
                    } else {
                        if (iMo24451v0 != 1) {
                            throw new C10099k(iMo24451v0);
                        }
                        str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str2);
                        i10 |= 2;
                    }
                }
                interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
                return new a(i10, str, str2);
            }

            @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
            public final InterfaceC18177e getDescriptor() {
                return descriptor;
            }

            @Override // p569bk.InterfaceC10098j
            public final void serialize(InterfaceC18341d encoder, Object obj) {
                a value = (a) obj;
                C19981l.m26525g(encoder, "encoder");
                C19981l.m26525g(value, "value");
                InterfaceC18177e interfaceC18177e = descriptor;
                InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
                b bVar = a.Companion;
                boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
                String str = value.f89237a;
                if (zMo24452u0 || str != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18566o0.f59891a, str);
                }
                boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
                String str2 = value.f89238b;
                if (zMo24452u1 || str2 != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, str2);
                }
                interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
            }
        }

        /* JADX INFO: renamed from: z9.b$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            public final InterfaceC10091c<a> serializer() {
                return C26310a.f89240a;
            }
        }

        public /* synthetic */ a(int i10, String str, String str2) {
            if ((i10 & 1) == 0) {
                this.f89237a = null;
            } else {
                this.f89237a = str;
            }
            if ((i10 & 2) == 0) {
                this.f89238b = null;
            } else {
                this.f89238b = str2;
            }
            this.f89239c = null;
            String str3 = this.f89238b;
            if (str3 == null || str3.length() == 0) {
                return;
            }
            try {
                this.f89239c = new C1723n(this.f89238b);
            } catch (Exception unused) {
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f89237a, aVar.f89237a) && C19981l.m26521c(this.f89238b, aVar.f89238b) && C19981l.m26521c(this.f89239c, aVar.f89239c);
        }

        public final int hashCode() {
            String str = this.f89237a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f89238b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            C1723n c1723n = this.f89239c;
            return iHashCode2 + (c1723n != null ? c1723n.hashCode() : 0);
        }

        public final String toString() {
            return "MediaApiRegex(feature=" + this.f89237a + ", pattern=" + this.f89238b + ", regex=" + this.f89239c + ")";
        }

        public a() {
            this.f89237a = null;
            this.f89238b = null;
            this.f89239c = null;
        }
    }
}
