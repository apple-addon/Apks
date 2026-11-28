package S9;

import G4.I;
import fk.C;
import fk.C4958b0;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p042bi.x;
import p044bk.h;
import p044bk.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@h
public final class b {
    public static final C0198b Companion = new C0198b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<e> f19188a;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19189a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f19189a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.play.model.Attributes", aVar, 1);
            c4958b0.j("appList", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            return new p044bk.c[]{S9.a.f19186a};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            List list = null;
            boolean z10 = true;
            int i10 = 0;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else {
                    if (iV0 != 0) {
                        throw new k(iV0);
                    }
                    list = (List) aVarE.i0(eVar, 0, S9.a.f19186a, list);
                    i10 = 1;
                }
            }
            aVarE.c(eVar);
            return new b(i10, list);
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            b value = (b) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            C0198b c0198b = b.Companion;
            boolean zU0 = bVarMo562e.u0(eVar);
            List<e> list = value.f19188a;
            if (zU0 || !l.c(list, x.f36258a)) {
                bVarMo562e.v(eVar, 0, S9.a.f19186a, list);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: renamed from: S9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0198b {
        public final p044bk.c<b> serializer() {
            return a.f19189a;
        }
    }

    public /* synthetic */ b(int i10, List list) {
        if ((i10 & 1) == 0) {
            this.f19188a = x.f36258a;
        } else {
            this.f19188a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && l.c(this.f19188a, ((b) obj).f19188a);
    }

    public final int hashCode() {
        return this.f19188a.hashCode();
    }

    public final String toString() {
        return I.b(new StringBuilder("Attributes(appList="), this.f19188a, ")");
    }

    public b() {
        this.f19188a = x.f36258a;
    }
}
