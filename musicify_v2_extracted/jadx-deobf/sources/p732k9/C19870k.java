package p732k9;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18575t;
import fk.InterfaceC18513C;
import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: k9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C19870k implements Serializable {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public Double f64243a = null;

    /* JADX INFO: renamed from: b */
    public Double f64244b = null;

    /* JADX INFO: renamed from: k9.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C19870k> {

        /* JADX INFO: renamed from: a */
        public static final a f64245a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f64245a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mapapi.MapApiLocation", aVar, 2);
            c18540b0.m24721j("lat", true);
            c18540b0.m24721j("lng", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            C18575t c18575t = C18575t.f59904a;
            return new InterfaceC10091c[]{C10375a.m14870b(c18575t), C10375a.m14870b(c18575t)};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            boolean z10 = true;
            int i10 = 0;
            Double d10 = null;
            Double d11 = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    d10 = (Double) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18575t.f59904a, d10);
                    i10 |= 1;
                } else {
                    if (iMo24451v0 != 1) {
                        throw new C10099k(iMo24451v0);
                    }
                    d11 = (Double) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18575t.f59904a, d11);
                    i10 |= 2;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            C19870k c19870k = new C19870k();
            if ((i10 & 1) == 0) {
                c19870k.f64243a = null;
            } else {
                c19870k.f64243a = d10;
            }
            if ((i10 & 2) == 0) {
                c19870k.f64244b = null;
                return c19870k;
            }
            c19870k.f64244b = d11;
            return c19870k;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C19870k value = (C19870k) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C19870k.Companion;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            Double d10 = value.f64243a;
            if (zMo24452u0 || d10 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18575t.f59904a, d10);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            Double d11 = value.f64244b;
            if (zMo24452u1 || d11 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18575t.f59904a, d11);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: k9.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C19870k> serializer() {
            return a.f64245a;
        }
    }
}
