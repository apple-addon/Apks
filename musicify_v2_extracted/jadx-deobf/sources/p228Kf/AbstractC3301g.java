package p228Kf;

import android.os.Bundle;
import java.util.Date;

/* JADX INFO: renamed from: Kf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3301g {
    /* JADX INFO: renamed from: g */
    public static Integer m5188g(String str, Bundle bundle) {
        if (bundle.containsKey(str)) {
            return Integer.valueOf(bundle.getInt(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public abstract Integer mo5189a();

    /* JADX INFO: renamed from: b */
    public abstract Integer mo5190b();

    /* JADX INFO: renamed from: c */
    public abstract Integer mo5191c();

    /* JADX INFO: renamed from: d */
    public abstract String mo5192d();

    /* JADX INFO: renamed from: e */
    public abstract Date mo5193e();

    /* JADX INFO: renamed from: f */
    public abstract Integer mo5194f();
}
