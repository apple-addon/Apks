package p024b0;

import R.d;
import java.util.ArrayList;
import p507z1.C7015c;
import p507z1.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 {
    public static void a(C7015c.b bVar, String str) {
        if ("�".length() <= 0) {
            d.a("alternateText can't be an empty string.");
        }
        C7015c.b.a aVar = new C7015c.b.a(new N(str), bVar.f86350a.length(), 0, 4);
        ArrayList arrayList = bVar.f86351b;
        arrayList.add(aVar);
        bVar.f86352c.add(aVar);
        arrayList.size();
        bVar.c("�");
        bVar.e();
    }
}
