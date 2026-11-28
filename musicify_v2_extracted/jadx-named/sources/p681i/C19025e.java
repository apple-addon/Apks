package p681i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.C19981l;
import p742l2.C20117a;

/* JADX INFO: renamed from: i.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19025e extends AbstractC19021a<String, Boolean> {
    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: a */
    public final Intent mo12220a(Context context, String str) {
        String input = str;
        C19981l.m26525g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{input});
        C19981l.m26524f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return intentPutExtra;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: b */
    public final AbstractC19021a.a<Boolean> mo25248b(Context context, String str) {
        String input = str;
        C19981l.m26525g(input, "input");
        if (C20117a.m26661a(context, input) == 0) {
            return new AbstractC19021a.a<>(Boolean.TRUE);
        }
        return null;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: c */
    public final Boolean mo12221c(int i10, Intent intent) {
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
