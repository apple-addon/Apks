package p312p1;

import J3.J;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f67860a;

    public V(Context context) {
        this.f67860a = context;
    }

    @Override // p312p1.g1
    public final void a(String str) {
        try {
            this.f67860a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e10) {
            throw new IllegalArgumentException(J.c('.', "Can't open ", str), e10);
        }
    }
}
