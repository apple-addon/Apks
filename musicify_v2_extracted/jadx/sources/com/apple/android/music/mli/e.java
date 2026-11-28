package com.apple.android.music.mli;

import fk.C;
import fk.C4958b0;
import fk.J;
import fk.o0;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class e {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f45480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f45481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f45482c;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45483a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f45483a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mli.MLIIntegerResponsePayload", aVar, 3);
            c4958b0.j("response", true);
            c4958b0.j("replyIdentifier", true);
            c4958b0.j("state", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            p044bk.c<?> cVarB = p066ck.a.b(J.f58272a);
            o0 o0Var = o0.f58340a;
            return new p044bk.c[]{cVarB, p066ck.a.b(o0Var), p066ck.a.b(o0Var)};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            boolean z10 = true;
            int i10 = 0;
            Integer num = null;
            String str = null;
            String str2 = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    num = (Integer) aVarE.z0(eVar, 0, J.f58272a, num);
                    i10 |= 1;
                } else if (iV0 == 1) {
                    str = (String) aVarE.z0(eVar, 1, o0.f58340a, str);
                    i10 |= 2;
                } else {
                    if (iV0 != 2) {
                        throw new p044bk.k(iV0);
                    }
                    str2 = (String) aVarE.z0(eVar, 2, o0.f58340a, str2);
                    i10 |= 4;
                }
            }
            aVarE.c(eVar);
            e eVar2 = new e();
            if ((i10 & 1) == 0) {
                eVar2.f45480a = null;
            } else {
                eVar2.f45480a = num;
            }
            if ((i10 & 2) == 0) {
                eVar2.f45481b = null;
            } else {
                eVar2.f45481b = str;
            }
            if ((i10 & 4) == 0) {
                eVar2.f45482c = null;
                return eVar2;
            }
            eVar2.f45482c = str2;
            return eVar2;
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            e value = (e) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = e.Companion;
            if (bVarMo562e.u0(eVar) || value.f45480a != null) {
                bVarMo562e.Z(eVar, 0, J.f58272a, value.f45480a);
            }
            if (bVarMo562e.u0(eVar) || value.f45481b != null) {
                bVarMo562e.Z(eVar, 1, o0.f58340a, value.f45481b);
            }
            boolean zU0 = bVarMo562e.u0(eVar);
            String str = value.f45482c;
            if (zU0 || str != null) {
                bVarMo562e.Z(eVar, 2, o0.f58340a, str);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final p044bk.c<e> serializer() {
            return a.f45483a;
        }
    }
}
