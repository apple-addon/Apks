package Ri;

import java.util.ArrayList;

/* JADX INFO: renamed from: Ri.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2022a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2023b f18366a;

    public C2022a(C2023b c2023b) {
        this.f18366a = c2023b;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        boolean zIsEmpty;
        p087dj.c cVarC;
        Ui.q m10 = (Ui.q) obj;
        kotlin.jvm.internal.l.g(m10, "m");
        boolean z11 = false;
        if (this.f18366a.f18368b.invoke(m10).booleanValue()) {
            if (m10.i().f11260a.isInterface()) {
                String strE = m10.getName().e();
                int iHashCode = strE.hashCode();
                if (iHashCode != -1776922004) {
                    if (iHashCode != -1295482945) {
                        if (iHashCode == 147696667 && strE.equals("hashCode")) {
                            zIsEmpty = ((ArrayList) m10.g()).isEmpty();
                        }
                    } else if (strE.equals("equals")) {
                        Ui.z zVar = (Ui.z) p042bi.v.B0(m10.g());
                        Ui.w type = zVar != null ? zVar.getType() : null;
                        Ui.j jVar = type instanceof Ui.j ? (Ui.j) type : null;
                        if (jVar != null) {
                            Ui.i iVarA = jVar.a();
                            if ((iVarA instanceof Ui.g) && (cVarC = ((Ui.g) iVarA).c()) != null && kotlin.jvm.internal.l.c(cVarC.f56897a.f56900a, "java.lang.Object")) {
                                zIsEmpty = true;
                            }
                        }
                    }
                    zIsEmpty = false;
                } else if (strE.equals("toString")) {
                    zIsEmpty = ((ArrayList) m10.g()).isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if (zIsEmpty) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
