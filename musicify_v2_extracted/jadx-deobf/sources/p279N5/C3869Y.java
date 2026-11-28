package p279N5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.R;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.mediaservices.amsuikit.p588ui.components.AppleDialogKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import la.C20227d;
import mc.C20611H;
import mc.C20618O;
import p089E1.C0953M;
import p170I.C2042A0;
import p262M9.C3671p;
import p292Nj.C4130u0;
import p320P5.C4580a;
import p320P5.C4582c;
import p740l0.C20052b1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: N5.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3869Y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13168a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13169b;

    public /* synthetic */ C3869Y(Object obj, int i10) {
        this.f13168a = i10;
        this.f13169b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f13169b;
        switch (this.f13168a) {
            case 0:
                C3870Z c3870z = (C3870Z) obj;
                c3870z.getClass();
                int i10 = C4582c.f15494f;
                int i11 = Build.VERSION.SDK_INT;
                Context context = c3870z.f13173a;
                if (i11 >= 34) {
                    C4580a.m6889a(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListM6891d = C4582c.m6891d(context, jobScheduler);
                if (arrayListM6891d != null && !arrayListM6891d.isEmpty()) {
                    Iterator it = arrayListM6891d.iterator();
                    while (it.hasNext()) {
                        C4582c.m6890c(jobScheduler, ((JobInfo) it.next()).getId());
                    }
                }
                WorkDatabase workDatabase = c3870z.f13175c;
                workDatabase.mo13940g().mo8977n();
                C3907u.m5984b(c3870z.f13174b, workDatabase, c3870z.f13177e);
                return Unit.f64582a;
            case 1:
                return (Bitmap) obj;
            case 2:
                ((C2042A0) obj).invoke();
                return Unit.f64582a;
            case 3:
                int i12 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), R.id.social_edit_profile_options, null, accountSettingsFragment.f50625b, null, 10);
                return Unit.f64582a;
            case 4:
                return AppleDialogKt.AppleDialog$lambda$12$lambda$11((InterfaceC21233l) obj);
            case 5:
                return "saveEditProfile(): profile attributes rejected for " + ((Map) obj).keySet();
            case 6:
                return C4130u0.m6259c();
            case 7:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 8:
                return ((C20052b1) obj).f64774Q.f64948a.m26202b().f63340c.toString();
            case 9:
                ((C20227d) obj).f65526a.invoke();
                return Unit.f64582a;
            default:
                C20611H c20611h = (C20611H) obj;
                String str = c20611h.f66884b;
                C20618O.m27182k(C20618O.f66915a, c20611h.f66886d, 0, false, 6);
                return Unit.f64582a;
        }
    }
}
