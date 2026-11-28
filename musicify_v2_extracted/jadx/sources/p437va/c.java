package p437va;

import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4965h;
import fk.o0;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.h;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@h
public final class c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f77583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f77584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f77585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f77586d;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f77587a;
        private static final e descriptor;

        static {
            a aVar = new a();
            f77587a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.replay.ReplayMetricsDataPayload", aVar, 4);
            c4958b0.j("DSID", true);
            c4958b0.j("isSubscribed", true);
            c4958b0.j("isSignedIn", true);
            c4958b0.j(CastRemoteClient.STOREFRONT_KEY, true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            o0 o0Var = o0.f58340a;
            p044bk.c<?> cVarB = p066ck.a.b(o0Var);
            C4965h c4965h = C4965h.f58317a;
            return new p044bk.c[]{cVarB, p066ck.a.b(c4965h), p066ck.a.b(c4965h), p066ck.a.b(o0Var)};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            l.g(decoder, "decoder");
            e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            boolean z10 = true;
            int i10 = 0;
            String str = null;
            Boolean bool = null;
            Boolean bool2 = null;
            String str2 = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                    i10 |= 1;
                } else if (iV0 == 1) {
                    bool = (Boolean) aVarE.z0(eVar, 1, C4965h.f58317a, bool);
                    i10 |= 2;
                } else if (iV0 == 2) {
                    bool2 = (Boolean) aVarE.z0(eVar, 2, C4965h.f58317a, bool2);
                    i10 |= 4;
                } else {
                    if (iV0 != 3) {
                        throw new k(iV0);
                    }
                    str2 = (String) aVarE.z0(eVar, 3, o0.f58340a, str2);
                    i10 |= 8;
                }
            }
            aVarE.c(eVar);
            c cVar = new c();
            if ((i10 & 1) == 0) {
                cVar.f77583a = null;
            } else {
                cVar.f77583a = str;
            }
            if ((i10 & 2) == 0) {
                cVar.f77584b = null;
            } else {
                cVar.f77584b = bool;
            }
            if ((i10 & 4) == 0) {
                cVar.f77585c = null;
            } else {
                cVar.f77585c = bool2;
            }
            if ((i10 & 8) == 0) {
                cVar.f77586d = null;
                return cVar;
            }
            cVar.f77586d = str2;
            return cVar;
        }

        @Override // p044bk.j, p044bk.b
        public final e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(d encoder, Object obj) {
            c value = (c) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = c.Companion;
            if (bVarMo562e.u0(eVar) || value.f77583a != null) {
                bVarMo562e.Z(eVar, 0, o0.f58340a, value.f77583a);
            }
            if (bVarMo562e.u0(eVar) || value.f77584b != null) {
                bVarMo562e.Z(eVar, 1, C4965h.f58317a, value.f77584b);
            }
            if (bVarMo562e.u0(eVar) || value.f77585c != null) {
                bVarMo562e.Z(eVar, 2, C4965h.f58317a, value.f77585c);
            }
            if (bVarMo562e.u0(eVar) || value.f77586d != null) {
                bVarMo562e.Z(eVar, 3, o0.f58340a, value.f77586d);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final p044bk.c<c> serializer() {
            return a.f77587a;
        }
    }
}
