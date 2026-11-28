package p171i;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.l;
import p152h.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a<Intent, a> {
    @Override // p171i.a
    public final Intent a(Context context, Intent intent) {
        Intent input = intent;
        l.g(input, "input");
        return input;
    }

    @Override // p171i.a
    public final a c(int i10, Intent intent) {
        return new a(i10, intent);
    }
}
