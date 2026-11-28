package com.apple.android.music.mli;

import fk.C;
import fk.C4958b0;
import fk.o0;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class g {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f45493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f45494b;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45495a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f45495a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mli.MLIResponsePayload", aVar, 2);
            c4958b0.j("response", true);
            c4958b0.j("replyIdentifier", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            return new p044bk.c[]{p066ck.a.b(c.a.f45499a), p066ck.a.b(o0.f58340a)};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            boolean z10 = true;
            int i10 = 0;
            c cVar = null;
            String str = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    cVar = (c) aVarE.z0(eVar, 0, c.a.f45499a, cVar);
                    i10 |= 1;
                } else {
                    if (iV0 != 1) {
                        throw new p044bk.k(iV0);
                    }
                    str = (String) aVarE.z0(eVar, 1, o0.f58340a, str);
                    i10 |= 2;
                }
            }
            aVarE.c(eVar);
            g gVar = new g();
            if ((i10 & 1) == 0) {
                gVar.f45493a = null;
            } else {
                gVar.f45493a = cVar;
            }
            if ((i10 & 2) == 0) {
                gVar.f45494b = null;
                return gVar;
            }
            gVar.f45494b = str;
            return gVar;
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            g value = (g) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = g.Companion;
            if (bVarMo562e.u0(eVar) || value.f45493a != null) {
                bVarMo562e.Z(eVar, 0, c.a.f45499a, value.f45493a);
            }
            if (bVarMo562e.u0(eVar) || value.f45494b != null) {
                bVarMo562e.Z(eVar, 1, o0.f58340a, value.f45494b);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final p044bk.c<g> serializer() {
            return a.f45495a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p044bk.h
    public static final class c {
        public static final b Companion = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f45496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f45497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f45498c;

        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC2824d
        public /* synthetic */ class a implements C<c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f45499a;
            private static final p088dk.e descriptor;

            static {
                a aVar = new a();
                f45499a = aVar;
                C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mli.MLIResponsePayload.Response", aVar, 3);
                c4958b0.j("authorizationCode", true);
                c4958b0.j("state", true);
                c4958b0.j("params", true);
                descriptor = c4958b0;
            }

            @Override // fk.C
            public final p044bk.c<?>[] childSerializers() {
                o0 o0Var = o0.f58340a;
                return new p044bk.c[]{p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var)};
            }

            @Override // p044bk.b
            public final Object deserialize(ek.c decoder) {
                kotlin.jvm.internal.l.g(decoder, "decoder");
                p088dk.e eVar = descriptor;
                ek.a aVarE = decoder.e(eVar);
                boolean z10 = true;
                int i10 = 0;
                String str = null;
                String str2 = null;
                String str3 = null;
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
                    } else {
                        if (iV0 != 2) {
                            throw new p044bk.k(iV0);
                        }
                        str3 = (String) aVarE.z0(eVar, 2, o0.f58340a, str3);
                        i10 |= 4;
                    }
                }
                aVarE.c(eVar);
                c cVar = new c();
                if ((i10 & 1) == 0) {
                    cVar.f45496a = null;
                } else {
                    cVar.f45496a = str;
                }
                if ((i10 & 2) == 0) {
                    cVar.f45497b = null;
                } else {
                    cVar.f45497b = str2;
                }
                if ((i10 & 4) == 0) {
                    cVar.f45498c = null;
                    return cVar;
                }
                cVar.f45498c = str3;
                return cVar;
            }

            @Override // p044bk.j, p044bk.b
            public final p088dk.e getDescriptor() {
                return descriptor;
            }

            @Override // p044bk.j
            public final void serialize(ek.d encoder, Object obj) {
                c value = (c) obj;
                kotlin.jvm.internal.l.g(encoder, "encoder");
                kotlin.jvm.internal.l.g(value, "value");
                p088dk.e eVar = descriptor;
                ek.b bVarMo562e = encoder.mo562e(eVar);
                b bVar = c.Companion;
                if (bVarMo562e.u0(eVar) || value.f45496a != null) {
                    bVarMo562e.Z(eVar, 0, o0.f58340a, value.f45496a);
                }
                if (bVarMo562e.u0(eVar) || value.f45497b != null) {
                    bVarMo562e.Z(eVar, 1, o0.f58340a, value.f45497b);
                }
                if (bVarMo562e.u0(eVar) || value.f45498c != null) {
                    bVarMo562e.Z(eVar, 2, o0.f58340a, value.f45498c);
                }
                bVarMo562e.c(eVar);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            public final p044bk.c<c> serializer() {
                return a.f45499a;
            }
        }
    }
}
