package p053C9;

import ai.InterfaceC8527d;
import com.apple.mediaservices.amskit.AMSException;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: C9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C0586b extends Exception {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public final int f1986a;

    /* JADX INFO: renamed from: b */
    public final String f1987b;

    /* JADX INFO: renamed from: C9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C0586b> {

        /* JADX INFO: renamed from: a */
        public static final a f1988a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f1988a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.utils.HttpException", aVar, 2);
            c18540b0.m24721j(AMSException.ErrorStatusCode, false);
            c18540b0.m24721j("errorBody", false);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            return new InterfaceC10091c[]{C18521J.f59822a, C18566o0.f59891a};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            String strMo1931M = null;
            boolean z10 = true;
            int i10 = 0;
            int iMo1927C = 0;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    iMo1927C = interfaceC18338aMo24117e.mo1927C(interfaceC18177e, 0);
                    i10 |= 1;
                } else {
                    if (iMo24451v0 != 1) {
                        throw new C10099k(iMo24451v0);
                    }
                    strMo1931M = interfaceC18338aMo24117e.mo1931M(interfaceC18177e, 1);
                    i10 |= 2;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new C0586b(i10, iMo1927C, strMo1931M);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C0586b value = (C0586b) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            interfaceC18339bMo24118e.mo3433Y(0, value.f1986a, interfaceC18177e);
            interfaceC18339bMo24118e.mo3460w0(interfaceC18177e, 1, value.f1987b);
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: C9.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C0586b> serializer() {
            return a.f1988a;
        }
    }

    public /* synthetic */ C0586b(int i10, int i11, String str) {
        if (3 != (i10 & 3)) {
            C2933e.m4762h(i10, 3, a.f1988a.getDescriptor());
            throw null;
        }
        this.f1986a = i11;
        this.f1987b = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0586b(int i10, String errorBody) {
        super("HTTP Error " + i10 + ": " + errorBody);
        C19981l.m26525g(errorBody, "errorBody");
        this.f1986a = i10;
        this.f1987b = errorBody;
    }
}
