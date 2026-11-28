package S9;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import fk.C;
import fk.C4958b0;
import fk.i0;
import fk.o0;
import java.util.Arrays;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.h;
import p044bk.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@h
public final class c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p044bk.c<Object>[] f19190e = {null, null, null, new i0(G.f62970a.b(Error.class), Error$$serializer.INSTANCE)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S9.b f19193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Error[] f19194d;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19195a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f19195a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.play.model.Data", aVar, 4);
            c4958b0.j("id", true);
            c4958b0.j("type", true);
            c4958b0.j("attributes", true);
            c4958b0.j("errors", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            p044bk.c<Object>[] cVarArr = c.f19190e;
            o0 o0Var = o0.f58340a;
            return new p044bk.c[]{p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(S9.b.a.f19189a), p066ck.a.b(cVarArr[3])};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            p044bk.c<Object>[] cVarArr = c.f19190e;
            int i10 = 0;
            String str = null;
            String str2 = null;
            S9.b bVar = null;
            Error[] errorArr = null;
            boolean z10 = true;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                    i10 |= 1;
                } else if (iV0 == 1) {
                    str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                    i10 |= 2;
                } else if (iV0 == 2) {
                    bVar = (S9.b) aVarE.z0(eVar, 2, S9.b.a.f19189a, bVar);
                    i10 |= 4;
                } else {
                    if (iV0 != 3) {
                        throw new k(iV0);
                    }
                    errorArr = (Error[]) aVarE.z0(eVar, 3, cVarArr[3], errorArr);
                    i10 |= 8;
                }
            }
            aVarE.c(eVar);
            return new c(i10, str, str2, bVar, errorArr);
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            c value = (c) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = c.Companion;
            boolean zU0 = bVarMo562e.u0(eVar);
            String str = value.f19191a;
            if (zU0 || str != null) {
                bVarMo562e.Z(eVar, 0, o0.f58340a, str);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            String str2 = value.f19192b;
            if (zU1 || str2 != null) {
                bVarMo562e.Z(eVar, 1, o0.f58340a, str2);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            S9.b bVar2 = value.f19193c;
            if (zU2 || bVar2 != null) {
                bVarMo562e.Z(eVar, 2, S9.b.a.f19189a, bVar2);
            }
            if (bVarMo562e.u0(eVar) || value.f19194d != null) {
                bVarMo562e.Z(eVar, 3, c.f19190e[3], value.f19194d);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final p044bk.c<c> serializer() {
            return a.f19195a;
        }
    }

    public /* synthetic */ c(int i10, String str, String str2, S9.b bVar, Error[] errorArr) {
        if ((i10 & 1) == 0) {
            this.f19191a = null;
        } else {
            this.f19191a = str;
        }
        if ((i10 & 2) == 0) {
            this.f19192b = null;
        } else {
            this.f19192b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f19193c = null;
        } else {
            this.f19193c = bVar;
        }
        if ((i10 & 8) == 0) {
            this.f19194d = null;
        } else {
            this.f19194d = errorArr;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.play.model.Data");
        c cVar = (c) obj;
        return l.c(this.f19193c, cVar.f19193c) && Arrays.equals(this.f19194d, cVar.f19194d);
    }

    public final int hashCode() {
        S9.b bVar = this.f19193c;
        int iHashCode = (bVar != null ? bVar.f19188a.hashCode() : 0) * 31;
        Error[] errorArr = this.f19194d;
        return iHashCode + (errorArr != null ? Arrays.hashCode(errorArr) : 0);
    }

    public final String toString() {
        return "Data(id=" + this.f19191a + ", type=" + this.f19192b + ", attributes=" + this.f19193c + ", errors=" + Arrays.toString(this.f19194d) + ")";
    }

    public c() {
        this.f19191a = null;
        this.f19192b = null;
        this.f19193c = null;
        this.f19194d = null;
    }
}
