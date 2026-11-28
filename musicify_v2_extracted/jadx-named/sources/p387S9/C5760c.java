package p387S9;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18554i0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.Arrays;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: S9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C5760c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: e */
    public static final InterfaceC10091c<Object>[] f19437e = {null, null, null, new C18554i0(C19965G.f64588a.mo26494b(Error.class), Error$$serializer.INSTANCE)};

    /* JADX INFO: renamed from: a */
    public final String f19438a;

    /* JADX INFO: renamed from: b */
    public final String f19439b;

    /* JADX INFO: renamed from: c */
    public final C5759b f19440c;

    /* JADX INFO: renamed from: d */
    public final Error[] f19441d;

    /* JADX INFO: renamed from: S9.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C5760c> {

        /* JADX INFO: renamed from: a */
        public static final a f19442a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f19442a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.play.model.Data", aVar, 4);
            c18540b0.m24721j("id", true);
            c18540b0.m24721j("type", true);
            c18540b0.m24721j("attributes", true);
            c18540b0.m24721j("errors", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            InterfaceC10091c<Object>[] interfaceC10091cArr = C5760c.f19437e;
            C18566o0 c18566o0 = C18566o0.f59891a;
            return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(C5759b.a.f19436a), C10375a.m14870b(interfaceC10091cArr[3])};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C5760c.f19437e;
            int i10 = 0;
            String str = null;
            String str2 = null;
            C5759b c5759b = null;
            Error[] errorArr = null;
            boolean z10 = true;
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
                } else if (iMo24451v0 == 2) {
                    c5759b = (C5759b) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C5759b.a.f19436a, c5759b);
                    i10 |= 4;
                } else {
                    if (iMo24451v0 != 3) {
                        throw new C10099k(iMo24451v0);
                    }
                    errorArr = (Error[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, interfaceC10091cArr[3], errorArr);
                    i10 |= 8;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new C5760c(i10, str, str2, c5759b, errorArr);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C5760c value = (C5760c) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C5760c.Companion;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str = value.f19438a;
            if (zMo24452u0 || str != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18566o0.f59891a, str);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str2 = value.f19439b;
            if (zMo24452u1 || str2 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, str2);
            }
            boolean zMo24452u2 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            C5759b c5759b = value.f19440c;
            if (zMo24452u2 || c5759b != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C5759b.a.f19436a, c5759b);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f19441d != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 3, C5760c.f19437e[3], value.f19441d);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: S9.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C5760c> serializer() {
            return a.f19442a;
        }
    }

    public /* synthetic */ C5760c(int i10, String str, String str2, C5759b c5759b, Error[] errorArr) {
        if ((i10 & 1) == 0) {
            this.f19438a = null;
        } else {
            this.f19438a = str;
        }
        if ((i10 & 2) == 0) {
            this.f19439b = null;
        } else {
            this.f19439b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f19440c = null;
        } else {
            this.f19440c = c5759b;
        }
        if ((i10 & 8) == 0) {
            this.f19441d = null;
        } else {
            this.f19441d = errorArr;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C5760c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.play.model.Data");
        C5760c c5760c = (C5760c) obj;
        return C19981l.m26521c(this.f19440c, c5760c.f19440c) && Arrays.equals(this.f19441d, c5760c.f19441d);
    }

    public final int hashCode() {
        C5759b c5759b = this.f19440c;
        int iHashCode = (c5759b != null ? c5759b.f19435a.hashCode() : 0) * 31;
        Error[] errorArr = this.f19441d;
        return iHashCode + (errorArr != null ? Arrays.hashCode(errorArr) : 0);
    }

    public final String toString() {
        return "Data(id=" + this.f19438a + ", type=" + this.f19439b + ", attributes=" + this.f19440c + ", errors=" + Arrays.toString(this.f19441d) + ")";
    }

    public C5760c() {
        this.f19438a = null;
        this.f19439b = null;
        this.f19440c = null;
        this.f19441d = null;
    }
}
