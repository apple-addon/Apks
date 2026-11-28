package K9;

import F9.k;
import Re.C1956o;
import Re.C1957o0;
import Re.C1962p0;
import Re.I;
import Re.InterfaceC1976s0;
import Re.c4;
import Re.h4;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements InterfaceC1976s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f10706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10708c;

    public c(c4 c4Var, String str, h4 h4Var) {
        this.f10706a = str;
        this.f10707b = h4Var;
        this.f10708c = c4Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:4:0x000a, B:21:0x006a, B:24:0x008e, B:13:0x0022, B:15:0x004c, B:17:0x0057, B:19:0x0062, B:20:0x0066), top: B:29:0x000a }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Re.InterfaceC1976s0
    public void a(String str, int i10, IOException iOException, byte[] bArr, Map map) {
        c4 c4Var = (c4) this.f10708c;
        k.f(c4Var);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                c4Var.f17752W = false;
                c4Var.I();
            }
        }
        h4 h4Var = (h4) this.f10707b;
        String str2 = (String) this.f10706a;
        if ((i10 == 200 || i10 == 204) && iOException == null) {
            C1956o c1956o = c4Var.f17760c;
            c4.t(c1956o);
            c1956o.H(Long.valueOf(h4Var.f17858a));
            c4Var.j().f17987H.c("Successfully uploaded batch from upload queue. appId, status", str2, Integer.valueOf(i10));
            if (c4Var.Y().r(null, I.f17319L0)) {
                C1962p0 c1962p0 = c4Var.f17758b;
                c4.t(c1962p0);
                if (c1962p0.r()) {
                    C1956o c1956o2 = c4Var.f17760c;
                    c4.t(c1956o2);
                    if (c1956o2.w0(str2)) {
                        c4Var.Z(str2);
                    } else {
                        c4Var.K();
                    }
                } else {
                    c4Var.K();
                }
            } else {
                c4Var.K();
            }
        } else {
            String str3 = new String(bArr, StandardCharsets.UTF_8);
            String strSubstring = str3.substring(0, Math.min(32, str3.length()));
            C1957o0 c1957o0 = c4Var.j().l;
            Integer numValueOf = Integer.valueOf(i10);
            Object obj = iOException;
            if (iOException == null) {
                obj = strSubstring;
            }
            c1957o0.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf, obj);
            C1956o c1956o3 = c4Var.f17760c;
            c4.t(c1956o3);
            c1956o3.b0(Long.valueOf(h4Var.f17858a));
            c4Var.K();
        }
    }

    public c(int i10) {
        this.f10706a = new ArrayList();
        this.f10707b = new ArrayList();
        this.f10708c = new LinkedHashMap();
    }
}
