package p036Be;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Be.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC0373a implements Callable<Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SharedPreferences f1271a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1272b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Boolean f1273c;

    public CallableC0373a(SharedPreferences sharedPreferences, String str, Boolean bool) {
        this.f1271a = sharedPreferences;
        this.f1272b = str;
        this.f1273c = bool;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        return Boolean.valueOf(this.f1271a.getBoolean(this.f1272b, this.f1273c.booleanValue()));
    }
}
