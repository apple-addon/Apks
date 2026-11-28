package p222k9;

import ek.d;
import fk.C;
import fk.C4958b0;
import fk.i0;
import fk.o0;
import java.io.Serializable;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.h;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@h
public final class m implements Serializable {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c<Object>[] f62635j = {new i0(G.f62970a.b(String.class), o0.f58340a), null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String[] f62636a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f62637b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f62638c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62639d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62640e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62641f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62642g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62643h = null;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62644a;
        private static final e descriptor;

        static {
            a aVar = new a();
            f62644a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mapapi.MapApiLocationResult", aVar, 8);
            c4958b0.j("displayLines", true);
            c4958b0.j("location", true);
            c4958b0.j("type", true);
            c4958b0.j("placeType", true);
            c4958b0.j("administrativeArea", true);
            c4958b0.j("administrativeAreaCode", true);
            c4958b0.j("locality", true);
            c4958b0.j("country", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final c<?>[] childSerializers() {
            c<?> cVarB = p066ck.a.b(m.f62635j[0]);
            c<?> cVarB2 = p066ck.a.b(k.a.f62630a);
            o0 o0Var = o0.f58340a;
            return new c[]{cVarB, cVarB2, p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var)};
        }

        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String, k9.k] */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            ?? r10;
            l.g(decoder, "decoder");
            e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            c<Object>[] cVarArr = m.f62635j;
            boolean z10 = true;
            int i10 = 0;
            String[] strArr = null;
            k kVar = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                switch (iV0) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        strArr = (String[]) aVarE.z0(eVar, 0, cVarArr[0], strArr);
                        i10 |= 1;
                        break;
                    case 1:
                        kVar = (k) aVarE.z0(eVar, 1, k.a.f62630a, kVar);
                        i10 |= 2;
                        break;
                    case 2:
                        str = (String) aVarE.z0(eVar, 2, o0.f58340a, str);
                        i10 |= 4;
                        break;
                    case 3:
                        str2 = (String) aVarE.z0(eVar, 3, o0.f58340a, str2);
                        i10 |= 8;
                        break;
                    case 4:
                        str3 = (String) aVarE.z0(eVar, 4, o0.f58340a, str3);
                        i10 |= 16;
                        break;
                    case 5:
                        str4 = (String) aVarE.z0(eVar, 5, o0.f58340a, str4);
                        i10 |= 32;
                        break;
                    case 6:
                        str5 = (String) aVarE.z0(eVar, 6, o0.f58340a, str5);
                        i10 |= 64;
                        break;
                    case 7:
                        str6 = (String) aVarE.z0(eVar, 7, o0.f58340a, str6);
                        i10 |= 128;
                        break;
                    default:
                        throw new k(iV0);
                }
            }
            aVarE.c(eVar);
            m mVar = new m();
            if ((i10 & 1) == 0) {
                r10 = 0;
                mVar.f62636a = null;
            } else {
                r10 = 0;
                mVar.f62636a = strArr;
            }
            if ((i10 & 2) == 0) {
                mVar.f62637b = r10;
            } else {
                mVar.f62637b = kVar;
            }
            if ((i10 & 4) == 0) {
                mVar.f62638c = r10;
            } else {
                mVar.f62638c = str;
            }
            if ((i10 & 8) == 0) {
                mVar.f62639d = r10;
            } else {
                mVar.f62639d = str2;
            }
            if ((i10 & 16) == 0) {
                mVar.f62640e = r10;
            } else {
                mVar.f62640e = str3;
            }
            if ((i10 & 32) == 0) {
                mVar.f62641f = r10;
            } else {
                mVar.f62641f = str4;
            }
            if ((i10 & 64) == 0) {
                mVar.f62642g = r10;
            } else {
                mVar.f62642g = str5;
            }
            if ((i10 & 128) == 0) {
                mVar.f62643h = r10;
                return mVar;
            }
            mVar.f62643h = str6;
            return mVar;
        }

        @Override // p044bk.j, p044bk.b
        public final e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(d encoder, Object obj) {
            m value = (m) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = m.Companion;
            boolean zU0 = bVarMo562e.u0(eVar);
            String[] strArr = value.f62636a;
            if (zU0 || strArr != null) {
                bVarMo562e.Z(eVar, 0, m.f62635j[0], strArr);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            k kVar = value.f62637b;
            if (zU1 || kVar != null) {
                bVarMo562e.Z(eVar, 1, k.a.f62630a, kVar);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            String str = value.f62638c;
            if (zU2 || str != null) {
                bVarMo562e.Z(eVar, 2, o0.f58340a, str);
            }
            boolean zU3 = bVarMo562e.u0(eVar);
            String str2 = value.f62639d;
            if (zU3 || str2 != null) {
                bVarMo562e.Z(eVar, 3, o0.f58340a, str2);
            }
            boolean zU4 = bVarMo562e.u0(eVar);
            String str3 = value.f62640e;
            if (zU4 || str3 != null) {
                bVarMo562e.Z(eVar, 4, o0.f58340a, str3);
            }
            boolean zU5 = bVarMo562e.u0(eVar);
            String str4 = value.f62641f;
            if (zU5 || str4 != null) {
                bVarMo562e.Z(eVar, 5, o0.f58340a, str4);
            }
            boolean zU6 = bVarMo562e.u0(eVar);
            String str5 = value.f62642g;
            if (zU6 || str5 != null) {
                bVarMo562e.Z(eVar, 6, o0.f58340a, str5);
            }
            boolean zU7 = bVarMo562e.u0(eVar);
            String str6 = value.f62643h;
            if (zU7 || str6 != null) {
                bVarMo562e.Z(eVar, 7, o0.f58340a, str6);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final c<m> serializer() {
            return a.f62644a;
        }
    }
}
