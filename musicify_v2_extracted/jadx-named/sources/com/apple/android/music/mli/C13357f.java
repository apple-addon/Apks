package com.apple.android.music.mli;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.google.android.gms.internal.measurement.C17167h0;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: com.apple.android.music.mli.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C13357f {
    public static final c Companion = new c();

    /* JADX INFO: renamed from: h */
    public static final InterfaceC10091c<Object>[] f46727h = {C3408a.m5306k("com.apple.android.music.mli.MLIPayload.ActionType", b.values()), null, null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public b f46728a;

    /* JADX INFO: renamed from: b */
    public String f46729b;

    /* JADX INFO: renamed from: c */
    public String f46730c;

    /* JADX INFO: renamed from: d */
    public Integer f46731d;

    /* JADX INFO: renamed from: e */
    public String f46732e;

    /* JADX INFO: renamed from: f */
    public String f46733f;

    /* JADX INFO: renamed from: g */
    public String f46734g;

    /* JADX INFO: renamed from: com.apple.android.music.mli.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C13357f> {

        /* JADX INFO: renamed from: a */
        public static final a f46735a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f46735a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mli.MLIPayload", aVar, 7);
            c18540b0.m24721j("actionType", true);
            c18540b0.m24721j(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, true);
            c18540b0.m24721j("replyIdentifier", true);
            c18540b0.m24721j("reason", true);
            c18540b0.m24721j("state", true);
            c18540b0.m24721j("client_id", true);
            c18540b0.m24721j("scope", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(C13357f.f46727h[0]);
            C18566o0 c18566o0 = C18566o0.f59891a;
            return new InterfaceC10091c[]{interfaceC10091cM14870b, C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(C18521J.f59822a), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
        }

        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Integer, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            ?? r10;
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C13357f.f46727h;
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
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                switch (iMo24451v0) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        bVar = (b) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], bVar);
                        i10 |= 1;
                        break;
                    case 1:
                        str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str);
                        i10 |= 2;
                        break;
                    case 2:
                        str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str2);
                        i10 |= 4;
                        break;
                    case 3:
                        num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18521J.f59822a, num);
                        i10 |= 8;
                        break;
                    case 4:
                        str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str3);
                        i10 |= 16;
                        break;
                    case 5:
                        str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18566o0.f59891a, str4);
                        i10 |= 32;
                        break;
                    case 6:
                        str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18566o0.f59891a, str5);
                        i10 |= 64;
                        break;
                    default:
                        throw new C10099k(iMo24451v0);
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            C13357f c13357f = new C13357f();
            if ((i10 & 1) == 0) {
                r10 = 0;
                c13357f.f46728a = null;
            } else {
                r10 = 0;
                c13357f.f46728a = bVar;
            }
            if ((i10 & 2) == 0) {
                c13357f.f46729b = r10;
            } else {
                c13357f.f46729b = str;
            }
            if ((i10 & 4) == 0) {
                c13357f.f46730c = r10;
            } else {
                c13357f.f46730c = str2;
            }
            if ((i10 & 8) == 0) {
                c13357f.f46731d = r10;
            } else {
                c13357f.f46731d = num;
            }
            if ((i10 & 16) == 0) {
                c13357f.f46732e = r10;
            } else {
                c13357f.f46732e = str3;
            }
            if ((i10 & 32) == 0) {
                c13357f.f46733f = r10;
            } else {
                c13357f.f46733f = str4;
            }
            if ((i10 & 64) == 0) {
                c13357f.f46734g = r10;
                return c13357f;
            }
            c13357f.f46734g = str5;
            return c13357f;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C13357f value = (C13357f) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            c cVar = C13357f.Companion;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            b bVar = value.f46728a;
            if (zMo24452u0 || bVar != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C13357f.f46727h[0], bVar);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str = value.f46729b;
            if (zMo24452u1 || str != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, str);
            }
            boolean zMo24452u2 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str2 = value.f46730c;
            if (zMo24452u2 || str2 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C18566o0.f59891a, str2);
            }
            boolean zMo24452u3 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            Integer num = value.f46731d;
            if (zMo24452u3 || num != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 3, C18521J.f59822a, num);
            }
            boolean zMo24452u4 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str3 = value.f46732e;
            if (zMo24452u4 || str3 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 4, C18566o0.f59891a, str3);
            }
            boolean zMo24452u5 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str4 = value.f46733f;
            if (zMo24452u5 || str4 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 5, C18566o0.f59891a, str4);
            }
            boolean zMo24452u6 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str5 = value.f46734g;
            if (zMo24452u6 || str5 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 6, C18566o0.f59891a, str5);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.mli.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

    /* JADX INFO: renamed from: com.apple.android.music.mli.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        public final InterfaceC10091c<C13357f> serializer() {
            return a.f46735a;
        }
    }
}
