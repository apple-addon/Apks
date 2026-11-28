package p681i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.C19981l;
import p661h.C18832a;
import p661h.C18841j;

/* JADX INFO: renamed from: i.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19027g extends AbstractC19021a<C18841j, C18832a> {
    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: a */
    public final Intent mo12220a(Context context, C18841j c18841j) {
        C18841j input = c18841j;
        C19981l.m26525g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input);
        C19981l.m26524f(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        return intentPutExtra;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: c */
    public final C18832a mo12221c(int i10, Intent intent) {
        return new C18832a(i10, intent);
    }
}
