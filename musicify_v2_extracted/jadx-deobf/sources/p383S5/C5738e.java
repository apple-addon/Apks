package p383S5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: S5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5738e extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC5739f<Object> f19367a;

    public C5738e(AbstractC5739f<Object> abstractC5739f) {
        this.f19367a = abstractC5739f;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(intent, "intent");
        this.f19367a.mo8296f(intent);
    }
}
