package p732k9;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18554i0;
import fk.InterfaceC18513C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: k9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m26487d2 = {"Lk9/l;", "", "<init>", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class C19871l {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10091c<Object>[] f64246c;

    /* JADX INFO: renamed from: a */
    public C19872m[] f64247a;

    /* JADX INFO: renamed from: b */
    public Error[] f64248b;

    /* JADX INFO: renamed from: k9.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C19871l> {

        /* JADX INFO: renamed from: a */
        public static final a f64249a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f64249a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mapapi.MapApiLocationResponse", aVar, 2);
            c18540b0.m24721j("results", true);
            c18540b0.m24721j("errors", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            InterfaceC10091c<Object>[] interfaceC10091cArr = C19871l.f64246c;
            return new InterfaceC10091c[]{C10375a.m14870b(interfaceC10091cArr[0]), C10375a.m14870b(interfaceC10091cArr[1])};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C19871l.f64246c;
            boolean z10 = true;
            int i10 = 0;
            C19872m[] c19872mArr = null;
            Error[] errorArr = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    c19872mArr = (C19872m[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], c19872mArr);
                    i10 |= 1;
                } else {
                    if (iMo24451v0 != 1) {
                        throw new C10099k(iMo24451v0);
                    }
                    errorArr = (Error[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, interfaceC10091cArr[1], errorArr);
                    i10 |= 2;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            C19871l c19871l = new C19871l();
            if ((i10 & 1) == 0) {
                c19871l.f64247a = null;
            } else {
                c19871l.f64247a = c19872mArr;
            }
            if ((i10 & 2) == 0) {
                c19871l.f64248b = null;
                return c19871l;
            }
            c19871l.f64248b = errorArr;
            return c19871l;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C19871l value = (C19871l) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            Companion companion = C19871l.INSTANCE;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C19871l.f64246c;
            C19872m[] c19872mArr = value.f64247a;
            if (zMo24452u0 || c19872mArr != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, interfaceC10091cArr[0], c19872mArr);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f64248b != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, interfaceC10091cArr[1], value.f64248b);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: k9.l$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public final InterfaceC10091c<C19871l> serializer() {
            return a.f64249a;
        }
    }

    static {
        C19966H c19966h = C19965G.f64588a;
        f64246c = new InterfaceC10091c[]{new C18554i0(c19966h.mo26494b(C19872m.class), C19872m.a.f64259a), new C18554i0(c19966h.mo26494b(Error.class), Error$$serializer.INSTANCE)};
    }
}
