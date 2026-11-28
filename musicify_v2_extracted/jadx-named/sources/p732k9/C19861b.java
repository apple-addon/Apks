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

/* JADX INFO: renamed from: k9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m26487d2 = {"Lk9/b;", "", "<init>", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class C19861b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10091c<Object>[] f64203c;

    /* JADX INFO: renamed from: a */
    public C19871l[] f64204a;

    /* JADX INFO: renamed from: b */
    public Error[] f64205b;

    /* JADX INFO: renamed from: k9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C19861b> {

        /* JADX INFO: renamed from: a */
        public static final a f64206a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f64206a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mapapi.MapApiBulkLocationResponse", aVar, 2);
            c18540b0.m24721j("responses", true);
            c18540b0.m24721j("errors", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            InterfaceC10091c<Object>[] interfaceC10091cArr = C19861b.f64203c;
            return new InterfaceC10091c[]{C10375a.m14870b(interfaceC10091cArr[0]), C10375a.m14870b(interfaceC10091cArr[1])};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C19861b.f64203c;
            boolean z10 = true;
            int i10 = 0;
            C19871l[] c19871lArr = null;
            Error[] errorArr = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    c19871lArr = (C19871l[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], c19871lArr);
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
            C19861b c19861b = new C19861b();
            if ((i10 & 1) == 0) {
                c19861b.f64204a = null;
            } else {
                c19861b.f64204a = c19871lArr;
            }
            if ((i10 & 2) == 0) {
                c19861b.f64205b = null;
                return c19861b;
            }
            c19861b.f64205b = errorArr;
            return c19861b;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C19861b value = (C19861b) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            Companion companion = C19861b.INSTANCE;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C19861b.f64203c;
            C19871l[] c19871lArr = value.f64204a;
            if (zMo24452u0 || c19871lArr != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, interfaceC10091cArr[0], c19871lArr);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f64205b != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, interfaceC10091cArr[1], value.f64205b);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: k9.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public final InterfaceC10091c<C19861b> serializer() {
            return a.f64206a;
        }
    }

    static {
        C19966H c19966h = C19965G.f64588a;
        f64203c = new InterfaceC10091c[]{new C18554i0(c19966h.mo26494b(C19871l.class), C19871l.a.f64249a), new C18554i0(c19966h.mo26494b(Error.class), Error$$serializer.INSTANCE)};
    }
}
