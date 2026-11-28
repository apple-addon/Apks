package Nd;

import Hd.u;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Od.d f13388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f13389c;

    public d(Context context, Od.d dVar, e eVar) {
        this.f13387a = context;
        this.f13388b = dVar;
        this.f13389c = eVar;
    }

    @Override // Nd.q
    public final void a(u uVar, int i10, boolean z10) {
        Context context = this.f13387a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName(C.UTF8_NAME)));
        adler32.update(uVar.b().getBytes(Charset.forName(C.UTF8_NAME)));
        adler32.update(ByteBuffer.allocate(4).putInt(Rd.a.a(uVar.d())).array());
        if (uVar.c() != null) {
            adler32.update(uVar.c());
        }
        int value = (int) adler32.getValue();
        if (!z10) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i11 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i11 < i10) {
                        break;
                    }
                    Ld.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", uVar);
                    return;
                }
            }
        }
        long jG0 = this.f13388b.G0(uVar);
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        Ed.e eVarD = uVar.d();
        e eVar = this.f13389c;
        builder.setMinimumLatency(eVar.b(eVarD, jG0, i10));
        Set<e.b> setB = eVar.c().get(eVarD).b();
        if (setB.contains(e.b.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (setB.contains(e.b.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (setB.contains(e.b.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", uVar.b());
        persistableBundle.putInt("priority", Rd.a.a(uVar.d()));
        if (uVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(uVar.c(), 0));
        }
        builder.setExtras(persistableBundle);
        Object[] objArr = {uVar, Integer.valueOf(value), Long.valueOf(eVar.b(uVar.d(), jG0, i10)), Long.valueOf(jG0), Integer.valueOf(i10)};
        if (Log.isLoggable("TRuntime.".concat("JobInfoScheduler"), 3)) {
            String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
        }
        jobScheduler.schedule(builder.build());
    }

    @Override // Nd.q
    public final void b(u uVar, int i10) {
        a(uVar, i10, false);
    }
}
