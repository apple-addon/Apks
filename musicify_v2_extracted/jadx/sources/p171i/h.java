package p171i;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends a<Uri, Boolean> {
    @Override // p171i.a
    public final Intent a(Context context, Uri uri) {
        Uri input = uri;
        l.g(input, "input");
        Intent intentPutExtra = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", input);
        l.f(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
        return intentPutExtra;
    }

    @Override // p171i.a
    public final a.C0701a<Boolean> b(Context context, Uri uri) {
        Uri input = uri;
        l.g(input, "input");
        return null;
    }

    @Override // p171i.a
    public final Boolean c(int i10, Intent intent) {
        return Boolean.valueOf(i10 == -1);
    }
}
