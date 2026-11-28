package p171i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.l;
import p235l2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends a<String, Boolean> {
    @Override // p171i.a
    public final Intent a(Context context, String str) {
        String input = str;
        l.g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{input});
        l.f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return intentPutExtra;
    }

    @Override // p171i.a
    public final a.C0701a<Boolean> b(Context context, String str) {
        String input = str;
        l.g(input, "input");
        if (a.a(context, input) == 0) {
            return new a.C0701a<>(Boolean.TRUE);
        }
        return null;
    }

    @Override // p171i.a
    public final Boolean c(int i10, Intent intent) {
        if (intent == null || i10 != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean z10 = false;
        if (intArrayExtra != null) {
            for (int i11 : intArrayExtra) {
                if (i11 == 0) {
                    z10 = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z10);
    }
}
