package p353r3;

import Qj.j0;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p042bi.H;
import p218k5.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f74672a;

    public /* synthetic */ a(b bVar) {
        this.f74672a = bVar;
    }

    @Override // k5.c.b
    public final Bundle a() {
        Pair[] pairArr;
        b bVar = this.f74672a;
        for (Map.Entry entry : H.z(bVar.f74676d).entrySet()) {
            bVar.a((String) entry.getKey(), ((j0) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : H.z(bVar.f74674b).entrySet()) {
            bVar.a((String) entry2.getKey(), ((c.b) entry2.getValue()).a());
        }
        LinkedHashMap linkedHashMap = bVar.f74673a;
        if (linkedHashMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                arrayList.add(new Pair((String) entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        return p352r2.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}
