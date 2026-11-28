package p387S9;

import ai.InterfaceC8527d;
import bi.C10085x;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.InterfaceC18513C;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: S9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C5759b {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public final List<C5762e> f19435a;

    /* JADX INFO: renamed from: S9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C5759b> {

        /* JADX INFO: renamed from: a */
        public static final a f19436a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f19436a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.play.model.Attributes", aVar, 1);
            c18540b0.m24721j("appList", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            return new InterfaceC10091c[]{C5758a.f19433a};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            List list = null;
            boolean z10 = true;
            int i10 = 0;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else {
                    if (iMo24451v0 != 0) {
                        throw new C10099k(iMo24451v0);
                    }
                    list = (List) interfaceC18338aMo24117e.mo1946i0(interfaceC18177e, 0, C5758a.f19433a, list);
                    i10 = 1;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new C5759b(i10, list);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C5759b value = (C5759b) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C5759b.Companion;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            List<C5762e> list = value.f19435a;
            if (zMo24452u0 || !C19981l.m26521c(list, C10085x.f36819a)) {
                interfaceC18339bMo24118e.mo3458v(interfaceC18177e, 0, C5758a.f19433a, list);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: S9.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C5759b> serializer() {
            return a.f19436a;
        }
    }

    public /* synthetic */ C5759b(int i10, List list) {
        if ((i10 & 1) == 0) {
            this.f19435a = C10085x.f36819a;
        } else {
            this.f19435a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5759b) && C19981l.m26521c(this.f19435a, ((C5759b) obj).f19435a);
    }

    public final int hashCode() {
        return this.f19435a.hashCode();
    }

    public final String toString() {
        return C1513I.m2608b(new StringBuilder("Attributes(appList="), this.f19435a, ")");
    }

    public C5759b() {
        this.f19435a = C10085x.f36819a;
    }
}
