package p972y9;

import java.io.IOException;
import java.util.TreeMap;
import p067D1.C0767v;
import p149Gj.C1732w;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p721jk.C19602w;
import p721jk.InterfaceC19601v;
import p805ok.C21259f;
import p952xb.C25083c;

/* JADX INFO: renamed from: y9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25335a implements InterfaceC19601v {
    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) throws IOException {
        String string;
        C19602w c19602wMo393c;
        C19575D c19575dMo26058b = c21259f.mo26058b(c21259f.f69116e);
        TreeMap treeMapM26025g = c19575dMo26058b.f62887f.m26025g();
        AbstractC19577F abstractC19577F = c19575dMo26058b.f62888g;
        String str = "";
        if (C1732w.m2980y((abstractC19577F == null || (c19602wMo393c = abstractC19577F.mo393c()) == null) ? null : c19602wMo393c.f63069c, "xml", true) && abstractC19577F != null && (string = abstractC19577F.toString()) != null) {
            str = string;
        }
        C25083c.m31179b(C0767v.m1394e(), treeMapM26025g, str, null);
        return c19575dMo26058b;
    }
}
