package p199J7;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: J7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C2851c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public final String f9400a;

    /* JADX INFO: renamed from: b */
    public final Integer f9401b;

    /* JADX INFO: renamed from: c */
    public final String f9402c;

    /* JADX INFO: renamed from: d */
    public final String f9403d;

    /* JADX INFO: renamed from: e */
    public final String f9404e;

    /* JADX INFO: renamed from: J7.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C2851c> {

        /* JADX INFO: renamed from: a */
        public static final a f9405a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f9405a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.commerce.network.CommerceError", aVar, 5);
            c18540b0.m24721j("id", true);
            c18540b0.m24721j(EmojiClass.COLUMN_EMOJI_STATUS, true);
            c18540b0.m24721j("code", true);
            c18540b0.m24721j("title", true);
            c18540b0.m24721j("detail", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            C18566o0 c18566o0 = C18566o0.f59891a;
            return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(C18521J.f59822a), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            int i10 = 0;
            String str = null;
            Integer num = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            boolean z10 = true;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                    i10 |= 1;
                } else if (iMo24451v0 == 1) {
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18521J.f59822a, num);
                    i10 |= 2;
                } else if (iMo24451v0 == 2) {
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str2);
                    i10 |= 4;
                } else if (iMo24451v0 == 3) {
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str3);
                    i10 |= 8;
                } else {
                    if (iMo24451v0 != 4) {
                        throw new C10099k(iMo24451v0);
                    }
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str4);
                    i10 |= 16;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new C2851c(i10, str, num, str2, str3, str4);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C2851c value = (C2851c) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C2851c.Companion;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str = value.f9400a;
            if (zMo24452u0 || str != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18566o0.f59891a, str);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            Integer num = value.f9401b;
            if (zMo24452u1 || num != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18521J.f59822a, num);
            }
            boolean zMo24452u2 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str2 = value.f9402c;
            if (zMo24452u2 || str2 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C18566o0.f59891a, str2);
            }
            boolean zMo24452u3 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str3 = value.f9403d;
            if (zMo24452u3 || str3 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 3, C18566o0.f59891a, str3);
            }
            boolean zMo24452u4 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str4 = value.f9404e;
            if (zMo24452u4 || str4 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 4, C18566o0.f59891a, str4);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: J7.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C2851c> serializer() {
            return a.f9405a;
        }
    }

    public C2851c() {
        this(null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2851c)) {
            return false;
        }
        C2851c c2851c = (C2851c) obj;
        return C19981l.m26521c(this.f9400a, c2851c.f9400a) && C19981l.m26521c(this.f9401b, c2851c.f9401b) && C19981l.m26521c(this.f9402c, c2851c.f9402c) && C19981l.m26521c(this.f9403d, c2851c.f9403d) && C19981l.m26521c(this.f9404e, c2851c.f9404e);
    }

    public final int hashCode() {
        String str = this.f9400a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f9401b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f9402c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9403d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9404e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommerceError(id=");
        sb2.append(this.f9400a);
        sb2.append(", status=");
        sb2.append(this.f9401b);
        sb2.append(", code=");
        sb2.append(this.f9402c);
        sb2.append(", title=");
        sb2.append(this.f9403d);
        sb2.append(", detail=");
        return C2446B.m3847a(sb2, this.f9404e, ")");
    }

    public /* synthetic */ C2851c(int i10, String str, Integer num, String str2, String str3, String str4) {
        if ((i10 & 1) == 0) {
            this.f9400a = null;
        } else {
            this.f9400a = str;
        }
        if ((i10 & 2) == 0) {
            this.f9401b = null;
        } else {
            this.f9401b = num;
        }
        if ((i10 & 4) == 0) {
            this.f9402c = null;
        } else {
            this.f9402c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f9403d = null;
        } else {
            this.f9403d = str3;
        }
        if ((i10 & 16) == 0) {
            this.f9404e = null;
        } else {
            this.f9404e = str4;
        }
    }

    public C2851c(Integer num, String str, String str2, int i10) {
        num = (i10 & 2) != 0 ? null : num;
        str = (i10 & 8) != 0 ? null : str;
        str2 = (i10 & 16) != 0 ? null : str2;
        this.f9400a = null;
        this.f9401b = num;
        this.f9402c = null;
        this.f9403d = str;
        this.f9404e = str2;
    }
}
