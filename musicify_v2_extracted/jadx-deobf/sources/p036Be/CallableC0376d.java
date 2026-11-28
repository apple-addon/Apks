package p036Be;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Be.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC0376d implements Callable<String> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SharedPreferences f1280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1281b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f1282c;

    public CallableC0376d(SharedPreferences sharedPreferences, String str, String str2) {
        this.f1280a = sharedPreferences;
        this.f1281b = str;
        this.f1282c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ String call() throws Exception {
        return this.f1280a.getString(this.f1281b, this.f1282c);
    }
}
