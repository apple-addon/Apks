package p534Zg;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p352Qg.AbstractC4800k;
import p352Qg.InterfaceC4796g;
import p452Ve.C7190F;

/* JADX INFO: renamed from: Zg.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8331o {

    /* JADX INFO: renamed from: c */
    public static final a f28940c = new a();

    /* JADX INFO: renamed from: a */
    public final String f28941a;

    /* JADX INFO: renamed from: b */
    public final String f28942b;

    /* JADX INFO: renamed from: Zg.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
        
            if (r6 == r8) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v3, types: [Qg.g] */
        /* JADX WARN: Type inference failed for: r7v0, types: [Qg.g, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object m10864a(InterfaceC4796g interfaceC4796g, AbstractC18775c abstractC18775c) {
            C8330n c8330n;
            ?? r10;
            String str;
            if (abstractC18775c instanceof C8330n) {
                c8330n = (C8330n) abstractC18775c;
                int i10 = c8330n.f28939d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c8330n.f28939d = i10 - Integer.MIN_VALUE;
                } else {
                    c8330n = new C8330n(this, abstractC18775c);
                }
            } else {
                c8330n = new C8330n(this, abstractC18775c);
            }
            Object objM4759e = c8330n.f28937b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c8330n.f28939d;
            String str2 = "";
            try {
                try {
                    if (i11 == 0) {
                        C8541r.m11034b(objM4759e);
                        C7190F token = interfaceC4796g.getToken();
                        C19981l.m26524f(token, "firebaseInstallations.getToken(false)");
                        c8330n.f28936a = interfaceC4796g;
                        c8330n.f28939d = 1;
                        objM4759e = C2933e.m4759e(token, c8330n);
                        interfaceC4796g = interfaceC4796g;
                        if (objM4759e == enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    if (i11 == 1) {
                        InterfaceC4796g interfaceC4796g2 = (InterfaceC4796g) c8330n.f28936a;
                        C8541r.m11034b(objM4759e);
                        interfaceC4796g = interfaceC4796g2;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        String str3 = (String) c8330n.f28936a;
                        C8541r.m11034b(objM4759e);
                        interfaceC4796g = str3;
                    }
                    C19981l.m26524f(objM4759e, "{\n          firebaseInst…ions.id.await()\n        }");
                    str2 = (String) objM4759e;
                    return new C8331o(str2, interfaceC4796g);
                    String strMo7066a = ((AbstractC4800k) objM4759e).mo7066a();
                    C19981l.m26524f(strMo7066a, "{\n          firebaseInst…).await().token\n        }");
                    ?? r11 = interfaceC4796g;
                    str = strMo7066a;
                    r10 = r11;
                } catch (Exception unused) {
                    r10 = interfaceC4796g;
                    str = "";
                }
                C7190F id2 = r10.getId();
                C19981l.m26524f(id2, "firebaseInstallations.id");
                c8330n.f28936a = str;
                c8330n.f28939d = 2;
                objM4759e = C2933e.m4759e(id2, c8330n);
                interfaceC4796g = str;
            } catch (Exception unused2) {
            }
        }
    }

    public C8331o(String str, String str2) {
        this.f28941a = str;
        this.f28942b = str2;
    }
}
