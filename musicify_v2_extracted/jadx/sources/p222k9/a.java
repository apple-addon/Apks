package p222k9;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.S;
import fk.i0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.h;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lk9/a;", "", "<init>", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c<Object>[] f62582e = {null, null, null, new i0(G.f62970a.b(Error.class), Error$$serializer.INSTANCE)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f62584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f62585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Error[] f62586d;

    /* JADX INFO: renamed from: k9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class C0737a implements C<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0737a f62587a;
        private static final e descriptor;

        static {
            C0737a c0737a = new C0737a();
            f62587a = c0737a;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mapapi.MapApiAccessTokenResponse", c0737a, 4);
            c4958b0.j("access_token", true);
            c4958b0.j("expires_in", true);
            c4958b0.j("team_id", true);
            c4958b0.j("errors", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final c<?>[] childSerializers() {
            c<Object>[] cVarArr = a.f62582e;
            o0 o0Var = o0.f58340a;
            return new c[]{p066ck.a.b(o0Var), p066ck.a.b(S.f58280a), p066ck.a.b(o0Var), p066ck.a.b(cVarArr[3])};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            l.g(decoder, "decoder");
            e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            c<Object>[] cVarArr = a.f62582e;
            boolean z10 = true;
            int i10 = 0;
            String str = null;
            Long l = null;
            String str2 = null;
            Error[] errorArr = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                    i10 |= 1;
                } else if (iV0 == 1) {
                    l = (Long) aVarE.z0(eVar, 1, S.f58280a, l);
                    i10 |= 2;
                } else if (iV0 == 2) {
                    str2 = (String) aVarE.z0(eVar, 2, o0.f58340a, str2);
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
            a aVar = new a();
            if ((i10 & 1) == 0) {
                aVar.f62583a = null;
            } else {
                aVar.f62583a = str;
            }
            if ((i10 & 2) == 0) {
                aVar.f62584b = null;
            } else {
                aVar.f62584b = l;
            }
            if ((i10 & 4) == 0) {
                aVar.f62585c = null;
            } else {
                aVar.f62585c = str2;
            }
            if ((i10 & 8) == 0) {
                aVar.f62586d = null;
                return aVar;
            }
            aVar.f62586d = errorArr;
            return aVar;
        }

        @Override // p044bk.j, p044bk.b
        public final e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(d encoder, Object obj) {
            a value = (a) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            e eVar = descriptor;
            b bVarMo562e = encoder.mo562e(eVar);
            Companion companion = a.INSTANCE;
            boolean zU0 = bVarMo562e.u0(eVar);
            String str = value.f62583a;
            if (zU0 || str != null) {
                bVarMo562e.Z(eVar, 0, o0.f58340a, str);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            Long l = value.f62584b;
            if (zU1 || l != null) {
                bVarMo562e.Z(eVar, 1, S.f58280a, l);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            String str2 = value.f62585c;
            if (zU2 || str2 != null) {
                bVarMo562e.Z(eVar, 2, o0.f58340a, str2);
            }
            if (bVarMo562e.u0(eVar) || value.f62586d != null) {
                bVarMo562e.Z(eVar, 3, a.f62582e[3], value.f62586d);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: renamed from: k9.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public final c<a> serializer() {
            return C0737a.f62587a;
        }
    }
}
