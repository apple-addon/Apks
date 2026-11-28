package p515z9;

import Gj.h;
import Gj.k;
import Gj.n;
import H.C1151a;
import J3.B;
import J3.C1358q;
import com.apple.android.music.storeapi.model.BagConfig;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.i0;
import fk.o0;
import java.io.Serializable;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.r;
import p088dk.e;
import p150gi.c;
import p455w9.InterfaceC6589a;
import p455w9.Q;
import p474x9.C6790d1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f87289a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a[] f87290b;

    /* JADX INFO: renamed from: z9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0923b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f87295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f87296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f87297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f87298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f87299e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f87300f;

        public C0923b() {
            this(null, null, null, null, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0923b)) {
                return false;
            }
            C0923b c0923b = (C0923b) obj;
            return l.c(this.f87295a, c0923b.f87295a) && l.c(this.f87296b, c0923b.f87296b) && l.c(this.f87297c, c0923b.f87297c) && l.c(this.f87298d, c0923b.f87298d) && l.c(this.f87299e, c0923b.f87299e) && l.c(this.f87300f, c0923b.f87300f);
        }

        public final int hashCode() {
            String str = this.f87295a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f87296b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f87297c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f87298d;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f87299e;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f87300f;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaApiUrlData(featureName=");
            sb2.append(this.f87295a);
            sb2.append(", id=");
            sb2.append(this.f87296b);
            sb2.append(", countryCode=");
            sb2.append(this.f87297c);
            sb2.append(", genre=");
            sb2.append(this.f87298d);
            sb2.append(", trackId=");
            sb2.append(this.f87299e);
            sb2.append(", chartId=");
            return B.a(sb2, this.f87300f, ")");
        }

        public C0923b(String str, String str2, String str3, String str4, String str5, String str6) {
            this.f87295a = str;
            this.f87296b = str2;
            this.f87297c = str3;
            this.f87298d = str4;
            this.f87299e = str5;
            this.f87300f = str6;
        }
    }

    static {
        G.f62970a.b(b.class).i();
    }

    public static String b(String str, k.b bVar) {
        try {
            h hVarV = bVar.v(str);
            if (hVarV != null) {
                return hVarV.f5553a;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.Serializable, z9.b$a[]] */
    public final Serializable a(c cVar) {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f87303c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f87303c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objK0 = cVar2.f87301a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f87303c;
        if (i11 == 0) {
            r.b(objK0);
            if (f87290b == null) {
                BagConfig bagConfigB = C1151a.b();
                String str = bagConfigB != null ? (String) C1358q.a(bagConfigB, "url-regex-map", "") : null;
                if (str != null && str.length() != 0) {
                    InterfaceC6589a interfaceC6589aH = E.a.h();
                    cVar2.f87303c = 1;
                    objK0 = ((Q) interfaceC6589aH).K0(str, cVar2);
                    if (objK0 == aVar) {
                        return aVar;
                    }
                }
            }
            return f87290b;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(objK0);
        String str2 = (String) objK0;
        if (str2 != null && str2.length() != 0) {
            gk.r rVar = C6790d1.a.f83405a;
            rVar.getClass();
            a[] aVarArr = (a[]) rVar.b(new i0(G.f62970a.b(a.class), a.Companion.serializer()), str2);
            f87290b = aVarArr;
            if (aVarArr != null) {
                for (a aVar2 : aVarArr) {
                    String str3 = aVar2.f87291a;
                    String str4 = aVar2.f87292b;
                    if (str4 == null) {
                        str4 = "";
                    }
                    aVar2.f87293c = new n(str4);
                }
            }
        }
        return f87290b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, c cVar) {
        d dVar;
        C0923b c0923b;
        k kVarB;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f87307d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f87307d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objA = dVar.f87305b;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f87307d;
        if (i11 == 0) {
            r.b(objA);
            dVar.f87304a = str;
            dVar.f87307d = 1;
            objA = a(dVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = dVar.f87304a;
            r.b(objA);
        }
        a[] aVarArr = (a[]) objA;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                n nVar = aVar.f87293c;
                k.b bVar = (nVar == null || (kVarB = nVar.b(str)) == null) ? null : kVarB.f5557c;
                if (bVar != null) {
                    f87289a.getClass();
                    c0923b = new C0923b(aVar.f87291a, b("id", bVar), b("cc", bVar), b("genre", bVar), b("trackId", bVar), b("chartId", bVar));
                } else {
                    c0923b = null;
                }
                if (c0923b != null) {
                    return c0923b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: MusicApp */
    @p044bk.h
    public static final class a {
        public static final C0922b Companion = new C0922b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f87291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f87292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n f87293c;

        /* JADX INFO: renamed from: z9.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC2824d
        public /* synthetic */ class C0921a implements C<a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0921a f87294a;
            private static final e descriptor;

            static {
                C0921a c0921a = new C0921a();
                f87294a = c0921a;
                C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.others.MediaApiUrlUtil.MediaApiRegex", c0921a, 2);
                c4958b0.j("feature", true);
                c4958b0.j("pattern", true);
                descriptor = c4958b0;
            }

            @Override // fk.C
            public final p044bk.c<?>[] childSerializers() {
                o0 o0Var = o0.f58340a;
                return new p044bk.c[]{p066ck.a.b(o0Var), p066ck.a.b(o0Var)};
            }

            @Override // p044bk.b
            public final Object deserialize(ek.c decoder) {
                l.g(decoder, "decoder");
                e eVar = descriptor;
                ek.a aVarE = decoder.e(eVar);
                String str = null;
                boolean z10 = true;
                int i10 = 0;
                String str2 = null;
                while (z10) {
                    int iV0 = aVarE.v0(eVar);
                    if (iV0 == -1) {
                        z10 = false;
                    } else if (iV0 == 0) {
                        str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                        i10 |= 1;
                    } else {
                        if (iV0 != 1) {
                            throw new p044bk.k(iV0);
                        }
                        str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                        i10 |= 2;
                    }
                }
                aVarE.c(eVar);
                return new a(i10, str, str2);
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
                ek.b bVarMo562e = encoder.mo562e(eVar);
                C0922b c0922b = a.Companion;
                boolean zU0 = bVarMo562e.u0(eVar);
                String str = value.f87291a;
                if (zU0 || str != null) {
                    bVarMo562e.Z(eVar, 0, o0.f58340a, str);
                }
                boolean zU1 = bVarMo562e.u0(eVar);
                String str2 = value.f87292b;
                if (zU1 || str2 != null) {
                    bVarMo562e.Z(eVar, 1, o0.f58340a, str2);
                }
                bVarMo562e.c(eVar);
            }
        }

        /* JADX INFO: renamed from: z9.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0922b {
            public final p044bk.c<a> serializer() {
                return C0921a.f87294a;
            }
        }

        public /* synthetic */ a(int i10, String str, String str2) {
            if ((i10 & 1) == 0) {
                this.f87291a = null;
            } else {
                this.f87291a = str;
            }
            if ((i10 & 2) == 0) {
                this.f87292b = null;
            } else {
                this.f87292b = str2;
            }
            this.f87293c = null;
            String str3 = this.f87292b;
            if (str3 == null || str3.length() == 0) {
                return;
            }
            try {
                this.f87293c = new n(this.f87292b);
            } catch (Exception unused) {
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f87291a, aVar.f87291a) && l.c(this.f87292b, aVar.f87292b) && l.c(this.f87293c, aVar.f87293c);
        }

        public final int hashCode() {
            String str = this.f87291a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f87292b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            n nVar = this.f87293c;
            return iHashCode2 + (nVar != null ? nVar.hashCode() : 0);
        }

        public final String toString() {
            return "MediaApiRegex(feature=" + this.f87291a + ", pattern=" + this.f87292b + ", regex=" + this.f87293c + ")";
        }

        public a() {
            this.f87291a = null;
            this.f87292b = null;
            this.f87293c = null;
        }
    }
}
