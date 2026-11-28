package p558b0;

import java.util.ArrayList;
import p356R.C4907d;
import p985z1.C25656N;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9618M0 {
    /* JADX INFO: renamed from: a */
    public static void m13979a(C25672c.b bVar, String str) {
        if ("�".length() <= 0) {
            C4907d.m7139a("alternateText can't be an empty string.");
        }
        C25672c.b.a aVar = new C25672c.b.a(new C25656N(str), bVar.f88268a.length(), 0, 4);
        ArrayList arrayList = bVar.f88269b;
        arrayList.add(aVar);
        bVar.f88270c.add(aVar);
        arrayList.size();
        bVar.m32018c("�");
        bVar.m32020e();
    }
}
