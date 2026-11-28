package p844r3;

import android.os.Bundle;
import bi.C10056H;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p355Qj.InterfaceC4871j0;
import p728k5.C19677c;
import p843r2.C22902c;

/* JADX INFO: renamed from: r3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C22909a implements C19677c.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C22910b f76390a;

    public /* synthetic */ C22909a(C22910b c22910b) {
        this.f76390a = c22910b;
    }

    @Override // p728k5.C19677c.b
    /* JADX INFO: renamed from: a */
    public final Bundle mo12148a() {
        Pair[] pairArr;
        C22910b c22910b = this.f76390a;
        for (Map.Entry entry : C10056H.m14331z(c22910b.f76394d).entrySet()) {
            c22910b.m29235a((String) entry.getKey(), ((InterfaceC4871j0) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : C10056H.m14331z(c22910b.f76392b).entrySet()) {
            c22910b.m29235a((String) entry2.getKey(), ((C19677c.b) entry2.getValue()).mo12148a());
        }
        LinkedHashMap linkedHashMap = c22910b.f76391a;
        if (linkedHashMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                arrayList.add(new Pair((String) entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        return C22902c.m29230a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}
