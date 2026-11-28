package p036Be;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Be.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC0377e implements Callable<SharedPreferences> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f1283a;

    public CallableC0377e(Context context) {
        this.f1283a = context;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ SharedPreferences call() throws Exception {
        return this.f1283a.getSharedPreferences("google_sdk_flags", 0);
    }
}
