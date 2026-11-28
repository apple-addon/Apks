package Oa;

import androidx.fragment.app.ActivityC2871t;
import com.google.android.gms.internal.cast.C4377d0;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14907b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f14906a = i10;
        this.f14907b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.f14906a) {
            case 0:
                ActivityC2871t activityC2871t = (ActivityC2871t) this.f14907b;
                o.g(activityC2871t);
                o.f14912a++;
                o.e(activityC2871t);
                break;
            default:
                C4377d0 c4377d0 = (C4377d0) this.f14907b;
                C4377d0.f53100j.c("transfer with type = %d has timed out", Integer.valueOf(c4377d0.f53105e));
                c4377d0.c(101);
                break;
        }
    }
}
