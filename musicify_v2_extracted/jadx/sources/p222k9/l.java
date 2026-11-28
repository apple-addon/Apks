package p222k9;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.h;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lk9/l;", "", "<init>", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class l {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c<Object>[] f62631c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m[] f62632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Error[] f62633b;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62634a;
        private static final e descriptor;

        static {
            a aVar = new a();
            f62634a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mapapi.MapApiLocationResponse", aVar, 2);
            c4958b0.j("results", true);
            c4958b0.j("errors", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final c<?>[] childSerializers() {
            c<Object>[] cVarArr = l.f62631c;
            return new c[]{p066ck.a.b(cVarArr[0]), p066ck.a.b(cVarArr[1])};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            c<Object>[] cVarArr = l.f62631c;
            boolean z10 = true;
            int i10 = 0;
            m[] mVarArr = null;
            Error[] errorArr = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    mVarArr = (m[]) aVarE.z0(eVar, 0, cVarArr[0], mVarArr);
                    i10 |= 1;
                } else {
                    if (iV0 != 1) {
                        throw new k(iV0);
                    }
                    errorArr = (Error[]) aVarE.z0(eVar, 1, cVarArr[1], errorArr);
                    i10 |= 2;
                }
            }
            aVarE.c(eVar);
            l lVar = new l();
            if ((i10 & 1) == 0) {
                lVar.f62632a = null;
            } else {
                lVar.f62632a = mVarArr;
            }
            if ((i10 & 2) == 0) {
                lVar.f62633b = null;
                return lVar;
            }
            lVar.f62633b = errorArr;
            return lVar;
        }

        @Override // p044bk.j, p044bk.b
        public final e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(d encoder, Object obj) {
            l value = (l) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            e eVar = descriptor;
            b bVarMo562e = encoder.mo562e(eVar);
            Companion companion = l.INSTANCE;
            boolean zU0 = bVarMo562e.u0(eVar);
            c<Object>[] cVarArr = l.f62631c;
            m[] mVarArr = value.f62632a;
            if (zU0 || mVarArr != null) {
                bVarMo562e.Z(eVar, 0, cVarArr[0], mVarArr);
            }
            if (bVarMo562e.u0(eVar) || value.f62633b != null) {
                bVarMo562e.Z(eVar, 1, cVarArr[1], value.f62633b);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: renamed from: k9.l$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public final c<l> serializer() {
            return a.f62634a;
        }
    }

    static {
        H h3 = G.f62970a;
        f62631c = new c[]{new i0(h3.b(m.class), m.a.f62644a), new i0(h3.b(Error.class), Error$$serializer.INSTANCE)};
    }
}
