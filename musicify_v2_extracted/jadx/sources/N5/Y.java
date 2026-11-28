package N5;

import I.A0;
import Nj.C1727u0;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.R;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import p233l0.b1;
import p242la.C5328d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13006b;

    public /* synthetic */ Y(Object obj, int i10) {
        this.f13005a = i10;
        this.f13006b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f13006b;
        switch (this.f13005a) {
            case 0:
                Z z10 = (Z) obj;
                z10.getClass();
                int i10 = P5.c.f15305f;
                int i11 = Build.VERSION.SDK_INT;
                Context context = z10.f13009a;
                if (i11 >= 34) {
                    P5.a.a(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListD = P5.c.d(context, jobScheduler);
                if (arrayListD != null && !arrayListD.isEmpty()) {
                    Iterator it = arrayListD.iterator();
                    while (it.hasNext()) {
                        P5.c.c(jobScheduler, ((JobInfo) it.next()).getId());
                    }
                }
                WorkDatabase workDatabase = z10.f13011c;
                workDatabase.g().n();
                C1669u.b(z10.f13010b, workDatabase, z10.f13013e);
                return Unit.f62964a;
            case 1:
                return (Bitmap) obj;
            case 2:
                ((A0) obj).invoke();
                return Unit.f62964a;
            case 3:
                int i12 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                M9.p.p(E1.M.g(accountSettingsFragment), R.id.social_edit_profile_options, null, accountSettingsFragment.f49257b, null, 10);
                return Unit.f62964a;
            case 4:
                return AppleDialogKt.AppleDialog$lambda$12$lambda$11((p308oi.l) obj);
            case 5:
                return "saveEditProfile(): profile attributes rejected for " + ((Map) obj).keySet();
            case 6:
                return C1727u0.c();
            case 7:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 8:
                return ((b1) obj).f63153Q.f63325a.b().f61738c.toString();
            case 9:
                ((C5328d) obj).f63892a.invoke();
                return Unit.f62964a;
            default:
                p263mc.H h3 = (p263mc.H) obj;
                String str = h3.f65232b;
                p263mc.O.k(p263mc.O.f65263a, h3.f65234d, 0, false, 6);
                return Unit.f62964a;
        }
    }
}
