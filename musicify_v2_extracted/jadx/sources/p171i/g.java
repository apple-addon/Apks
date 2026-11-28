package p171i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.l;
import p152h.a;
import p152h.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends a<j, a> {
    @Override // p171i.a
    public final Intent a(Context context, j jVar) {
        j input = jVar;
        l.g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input);
        l.f(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        return intentPutExtra;
    }

    @Override // p171i.a
    public final a c(int i10, Intent intent) {
        return new a(i10, intent);
    }
}
