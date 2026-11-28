package L3;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ki.t;
import Ri.C;
import Ri.z;
import Ui.B;
import Ve.InterfaceC2603f;
import com.google.android.gms.internal.cast.C4417i0;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC2603f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11556a;

    public /* synthetic */ p(Object obj) {
        this.f11556a = obj;
    }

    public InterfaceC1072e a(Ui.g gVar) {
        p087dj.c cVarC = gVar.c();
        if (cVarC == null || B.SOURCE != null) {
            t tVarK = gVar.k();
            if (tVarK != null) {
                InterfaceC1072e interfaceC1072eA = a(tVarK);
                p288nj.l lVarS = interfaceC1072eA != null ? interfaceC1072eA.S() : null;
                InterfaceC1075h interfaceC1075hG = lVarS != null ? lVarS.g(gVar.getName(), Mi.c.FROM_JAVA_LOADER) : null;
                if (interfaceC1075hG instanceof InterfaceC1072e) {
                    return (InterfaceC1072e) interfaceC1075hG;
                }
            } else if (cVarC != null) {
                z zVar = (z) v.d0(((Qi.h) this.f11556a).b(cVarC.b()));
                if (zVar != null) {
                    C c10 = zVar.l.f18379d;
                    c10.getClass();
                    return c10.v(gVar.getName(), gVar);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:85:0x019e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0196, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L3.p.b(java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.util.LinkedHashMap, gi.c):java.lang.Object");
    }

    @Override // Ve.InterfaceC2603f
    public /* synthetic */ void onFailure(Exception exc) {
        C4417i0.f53157d.b("get checkbox consent failed", new Object[0]);
        ((Ve.l) this.f11556a).d(Boolean.FALSE);
    }
}
