package p036Be;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Be.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC0374b implements Callable<Integer> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SharedPreferences f1274a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1275b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Integer f1276c;

    public CallableC0374b(SharedPreferences sharedPreferences, String str, Integer num) {
        this.f1274a = sharedPreferences;
        this.f1275b = str;
        this.f1276c = num;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Integer call() throws Exception {
        return Integer.valueOf(this.f1274a.getInt(this.f1275b, this.f1276c.intValue()));
    }
}
