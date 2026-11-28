package p036Be;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Be.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC0375c implements Callable<Long> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SharedPreferences f1277a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1278b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Long f1279c;

    public CallableC0375c(SharedPreferences sharedPreferences, String str, Long l) {
        this.f1277a = sharedPreferences;
        this.f1278b = str;
        this.f1279c = l;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Long call() throws Exception {
        return Long.valueOf(this.f1277a.getLong(this.f1278b, this.f1279c.longValue()));
    }
}
