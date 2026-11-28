package p681i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.C19981l;
import p661h.C18832a;

/* JADX INFO: renamed from: i.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19026f extends AbstractC19021a<Intent, C18832a> {
    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: a */
    public final Intent mo12220a(Context context, Intent intent) {
        Intent input = intent;
        C19981l.m26525g(input, "input");
        return input;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: c */
    public final C18832a mo12221c(int i10, Intent intent) {
        return new C18832a(i10, intent);
    }
}
