package p681i;

import android.content.Context;
import android.content.Intent;
import bi.C10055G;
import bi.C10056H;
import bi.C10075n;
import bi.C10083v;
import bi.C10086y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p742l2.C20117a;

/* JADX INFO: renamed from: i.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19024d extends AbstractC19021a<String[], Map<String, Boolean>> {
    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: a */
    public final Intent mo12220a(Context context, String[] strArr) {
        String[] input = strArr;
        C19981l.m26525g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
        C19981l.m26524f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return intentPutExtra;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: b */
    public final AbstractC19021a.a<Map<String, Boolean>> mo25248b(Context context, String[] strArr) {
        String[] input = strArr;
        C19981l.m26525g(input, "input");
        if (input.length == 0) {
            return new AbstractC19021a.a<>(C10086y.f36820a);
        }
        for (String str : input) {
            if (C20117a.m26661a(context, str) != 0) {
                return null;
            }
        }
        int iM14317n = C10055G.m14317n(input.length);
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        for (String str2 : input) {
            Pair pair = new Pair(str2, Boolean.TRUE);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new AbstractC19021a.a<>(linkedHashMap);
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: c */
    public final Map<String, Boolean> mo12221c(int i10, Intent intent) {
        C10086y c10086y = C10086y.f36820a;
        if (i10 != -1 || intent == null) {
            return c10086y;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return c10086y;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i11 == 0));
        }
        return C10056H.m14330y(C10083v.m14439U0(C10075n.m14356P(stringArrayExtra), arrayList));
    }
}
