package p171i;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.G;
import p042bi.H;
import p042bi.n;
import p042bi.v;
import p042bi.y;
import p235l2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a<String[], Map<String, Boolean>> {
    @Override // p171i.a
    public final Intent a(Context context, String[] strArr) {
        String[] input = strArr;
        l.g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
        l.f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return intentPutExtra;
    }

    @Override // p171i.a
    public final a.C0701a<Map<String, Boolean>> b(Context context, String[] strArr) {
        String[] input = strArr;
        l.g(input, "input");
        if (input.length == 0) {
            return new a.C0701a<>(y.f36259a);
        }
        for (String str : input) {
            if (a.a(context, str) != 0) {
                return null;
            }
        }
        int iN = G.n(input.length);
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (String str2 : input) {
            Pair pair = new Pair(str2, Boolean.TRUE);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new a.C0701a<>(linkedHashMap);
    }

    @Override // p171i.a
    public final Map<String, Boolean> c(int i10, Intent intent) {
        y yVar = y.f36259a;
        if (i10 != -1 || intent == null) {
            return yVar;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return yVar;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i11 == 0));
        }
        return H.y(v.U0(n.P(stringArrayExtra), arrayList));
    }
}
