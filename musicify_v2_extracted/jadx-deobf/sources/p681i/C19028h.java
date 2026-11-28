package p681i;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: i.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19028h extends AbstractC19021a<Uri, Boolean> {
    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: a */
    public final Intent mo12220a(Context context, Uri uri) {
        Uri input = uri;
        C19981l.m26525g(input, "input");
        Intent intentPutExtra = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", input);
        C19981l.m26524f(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
        return intentPutExtra;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: b */
    public final AbstractC19021a.a<Boolean> mo25248b(Context context, Uri uri) {
        Uri input = uri;
        C19981l.m26525g(input, "input");
        return null;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: c */
    public final Boolean mo12221c(int i10, Intent intent) {
        return Boolean.valueOf(i10 == -1);
    }
}
