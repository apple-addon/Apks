package p222K9;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import p118F9.C1365k;
import p371Re.C5153I;
import p371Re.C5259c4;
import p371Re.C5289h4;
import p371Re.C5326o;
import p371Re.C5327o0;
import p371Re.C5333p0;
import p371Re.InterfaceC5351s0;

/* JADX INFO: renamed from: K9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3246c implements InterfaceC5351s0 {

    /* JADX INFO: renamed from: a */
    public final Serializable f10828a;

    /* JADX INFO: renamed from: b */
    public final Object f10829b;

    /* JADX INFO: renamed from: c */
    public final Object f10830c;

    public C3246c(C5259c4 c5259c4, String str, C5289h4 c5289h4) {
        this.f10828a = str;
        this.f10829b = c5289h4;
        this.f10830c = c5259c4;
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
    @Override // p371Re.InterfaceC5351s0
    /* JADX INFO: renamed from: a */
    public void mo1682a(String str, int i10, IOException iOException, byte[] bArr, Map map) {
        C5259c4 c5259c4 = (C5259c4) this.f10830c;
        C1365k.m2302f(c5259c4);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                c5259c4.f17982W = false;
                c5259c4.m7667I();
            }
        }
        C5289h4 c5289h4 = (C5289h4) this.f10829b;
        String str2 = (String) this.f10828a;
        if ((i10 == 200 || i10 == 204) && iOException == null) {
            C5326o c5326o = c5259c4.f17990c;
            C5259c4.m7656t(c5326o);
            c5326o.m7812H(Long.valueOf(c5289h4.f18089a));
            c5259c4.mo7589j().f18220H.m7869c("Successfully uploaded batch from upload queue. appId, status", str2, Integer.valueOf(i10));
            if (c5259c4.m7683Y().m7745r(null, C5153I.f17540L0)) {
                C5333p0 c5333p0 = c5259c4.f17988b;
                C5259c4.m7656t(c5333p0);
                if (c5333p0.m7935r()) {
                    C5326o c5326o2 = c5259c4.f17990c;
                    C5259c4.m7656t(c5326o2);
                    if (c5326o2.m7860w0(str2)) {
                        c5259c4.m7684Z(str2);
                    } else {
                        c5259c4.m7669K();
                    }
                } else {
                    c5259c4.m7669K();
                }
            } else {
                c5259c4.m7669K();
            }
        } else {
            String str3 = new String(bArr, StandardCharsets.UTF_8);
            String strSubstring = str3.substring(0, Math.min(32, str3.length()));
            C5327o0 c5327o0 = c5259c4.mo7589j().f18229l;
            Integer numValueOf = Integer.valueOf(i10);
            Object obj = iOException;
            if (iOException == null) {
                obj = strSubstring;
            }
            c5327o0.m7870d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf, obj);
            C5326o c5326o3 = c5259c4.f17990c;
            C5259c4.m7656t(c5326o3);
            c5326o3.m7831b0(Long.valueOf(c5289h4.f18089a));
            c5259c4.m7669K();
        }
    }

    public C3246c(int i10) {
        this.f10828a = new ArrayList();
        this.f10829b = new ArrayList();
        this.f10830c = new LinkedHashMap();
    }
}
