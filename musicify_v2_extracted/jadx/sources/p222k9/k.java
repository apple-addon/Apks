package p222k9;

import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4976t;
import java.io.Serializable;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@h
public final class k implements Serializable {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Double f62628a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Double f62629b = null;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62630a;
        private static final e descriptor;

        static {
            a aVar = new a();
            f62630a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mapapi.MapApiLocation", aVar, 2);
            c4958b0.j("lat", true);
            c4958b0.j("lng", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final c<?>[] childSerializers() {
            C4976t c4976t = C4976t.f58353a;
            return new c[]{p066ck.a.b(c4976t), p066ck.a.b(c4976t)};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            l.g(decoder, "decoder");
            e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            boolean z10 = true;
            int i10 = 0;
            Double d10 = null;
            Double d11 = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    d10 = (Double) aVarE.z0(eVar, 0, C4976t.f58353a, d10);
                    i10 |= 1;
                } else {
                    if (iV0 != 1) {
                        throw new p044bk.k(iV0);
                    }
                    d11 = (Double) aVarE.z0(eVar, 1, C4976t.f58353a, d11);
                    i10 |= 2;
                }
            }
            aVarE.c(eVar);
            k kVar = new k();
            if ((i10 & 1) == 0) {
                kVar.f62628a = null;
            } else {
                kVar.f62628a = d10;
            }
            if ((i10 & 2) == 0) {
                kVar.f62629b = null;
                return kVar;
            }
            kVar.f62629b = d11;
            return kVar;
        }

        @Override // p044bk.j, p044bk.b
        public final e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(d encoder, Object obj) {
            k value = (k) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = k.Companion;
            boolean zU0 = bVarMo562e.u0(eVar);
            Double d10 = value.f62628a;
            if (zU0 || d10 != null) {
                bVarMo562e.Z(eVar, 0, C4976t.f58353a, d10);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            Double d11 = value.f62629b;
            if (zU1 || d11 != null) {
                bVarMo562e.Z(eVar, 1, C4976t.f58353a, d11);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final c<k> serializer() {
            return a.f62630a;
        }
    }
}
