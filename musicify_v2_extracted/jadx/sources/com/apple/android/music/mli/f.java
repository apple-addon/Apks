package com.apple.android.music.mli;

import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.google.android.gms.internal.measurement.C4609h0;
import fk.C;
import fk.C4958b0;
import fk.J;
import fk.o0;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class f {
    public static final c Companion = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p044bk.c<Object>[] f45484h = {L0.a.k("com.apple.android.music.mli.MLIPayload.ActionType", b.values()), null, null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f45485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f45486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f45487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f45488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f45489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f45490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f45491g;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45492a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f45492a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mli.MLIPayload", aVar, 7);
            c4958b0.j("actionType", true);
            c4958b0.j(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, true);
            c4958b0.j("replyIdentifier", true);
            c4958b0.j("reason", true);
            c4958b0.j("state", true);
            c4958b0.j("client_id", true);
            c4958b0.j("scope", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            p044bk.c<?> cVarB = p066ck.a.b(f.f45484h[0]);
            o0 o0Var = o0.f58340a;
            return new p044bk.c[]{cVarB, p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(J.f58272a), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var)};
        }

        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Integer, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            ?? r10;
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            p044bk.c<Object>[] cVarArr = f.f45484h;
            boolean z10 = true;
            int i10 = 0;
            b bVar = null;
            String str = null;
            String str2 = null;
            Integer num = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                switch (iV0) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        bVar = (b) aVarE.z0(eVar, 0, cVarArr[0], bVar);
                        i10 |= 1;
                        break;
                    case 1:
                        str = (String) aVarE.z0(eVar, 1, o0.f58340a, str);
                        i10 |= 2;
                        break;
                    case 2:
                        str2 = (String) aVarE.z0(eVar, 2, o0.f58340a, str2);
                        i10 |= 4;
                        break;
                    case 3:
                        num = (Integer) aVarE.z0(eVar, 3, J.f58272a, num);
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
                    default:
                        throw new p044bk.k(iV0);
                }
            }
            aVarE.c(eVar);
            f fVar = new f();
            if ((i10 & 1) == 0) {
                r10 = 0;
                fVar.f45485a = null;
            } else {
                r10 = 0;
                fVar.f45485a = bVar;
            }
            if ((i10 & 2) == 0) {
                fVar.f45486b = r10;
            } else {
                fVar.f45486b = str;
            }
            if ((i10 & 4) == 0) {
                fVar.f45487c = r10;
            } else {
                fVar.f45487c = str2;
            }
            if ((i10 & 8) == 0) {
                fVar.f45488d = r10;
            } else {
                fVar.f45488d = num;
            }
            if ((i10 & 16) == 0) {
                fVar.f45489e = r10;
            } else {
                fVar.f45489e = str3;
            }
            if ((i10 & 32) == 0) {
                fVar.f45490f = r10;
            } else {
                fVar.f45490f = str4;
            }
            if ((i10 & 64) == 0) {
                fVar.f45491g = r10;
                return fVar;
            }
            fVar.f45491g = str5;
            return fVar;
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            f value = (f) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            c cVar = f.Companion;
            boolean zU0 = bVarMo562e.u0(eVar);
            b bVar = value.f45485a;
            if (zU0 || bVar != null) {
                bVarMo562e.Z(eVar, 0, f.f45484h[0], bVar);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            String str = value.f45486b;
            if (zU1 || str != null) {
                bVarMo562e.Z(eVar, 1, o0.f58340a, str);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            String str2 = value.f45487c;
            if (zU2 || str2 != null) {
                bVarMo562e.Z(eVar, 2, o0.f58340a, str2);
            }
            boolean zU3 = bVarMo562e.u0(eVar);
            Integer num = value.f45488d;
            if (zU3 || num != null) {
                bVarMo562e.Z(eVar, 3, J.f58272a, num);
            }
            boolean zU4 = bVarMo562e.u0(eVar);
            String str3 = value.f45489e;
            if (zU4 || str3 != null) {
                bVarMo562e.Z(eVar, 4, o0.f58340a, str3);
            }
            boolean zU5 = bVarMo562e.u0(eVar);
            String str4 = value.f45490f;
            if (zU5 || str4 != null) {
                bVarMo562e.Z(eVar, 5, o0.f58340a, str4);
            }
            boolean zU6 = bVarMo562e.u0(eVar);
            String str5 = value.f45491g;
            if (zU6 || str5 != null) {
                bVarMo562e.Z(eVar, 6, o0.f58340a, str5);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b dismissWebView;
        public static final b generateAuthorizationCode;
        public static final b listenToAuthenticationSessionDidDismiss;
        public static final b listenToDismissSelected;
        public static final b showAlert;

        static {
            b bVar = new b("dismissWebView", 0);
            dismissWebView = bVar;
            b bVar2 = new b("generateAuthorizationCode", 1);
            generateAuthorizationCode = bVar2;
            b bVar3 = new b("listenToAuthenticationSessionDidDismiss", 2);
            listenToAuthenticationSessionDidDismiss = bVar3;
            b bVar4 = new b("listenToDismissSelected", 3);
            listenToDismissSelected = bVar4;
            b bVar5 = new b("showAlert", 4);
            showAlert = bVar5;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        public final p044bk.c<f> serializer() {
            return a.f45492a;
        }
    }
}
