package p286Nd;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.zip.Adler32;
import p101Ed.EnumC1063e;
import p163Hd.AbstractC1958u;
import p246Ld.C3502a;
import p307Od.InterfaceC4473d;
import p370Rd.C5112a;

/* JADX INFO: renamed from: Nd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3974d implements InterfaceC3987q {

    /* JADX INFO: renamed from: a */
    public final Context f13557a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4473d f13558b;

    /* JADX INFO: renamed from: c */
    public final AbstractC3975e f13559c;

    public C3974d(Context context, InterfaceC4473d interfaceC4473d, AbstractC3975e abstractC3975e) {
        this.f13557a = context;
        this.f13558b = interfaceC4473d;
        this.f13559c = abstractC3975e;
    }

    @Override // p286Nd.InterfaceC3987q
    /* JADX INFO: renamed from: a */
    public final void mo6065a(AbstractC1958u abstractC1958u, int i10, boolean z10) {
        Context context = this.f13557a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName(C16311C.UTF8_NAME)));
        adler32.update(abstractC1958u.mo3254b().getBytes(Charset.forName(C16311C.UTF8_NAME)));
        adler32.update(ByteBuffer.allocate(4).putInt(C5112a.m7408a(abstractC1958u.mo3256d())).array());
        if (abstractC1958u.mo3255c() != null) {
            adler32.update(abstractC1958u.mo3255c());
        }
        int value = (int) adler32.getValue();
        if (!z10) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i11 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i11 < i10) {
                        break;
                    }
                    C3502a.m5440a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC1958u);
                    return;
                }
            }
        }
        long jMo6808G0 = this.f13558b.mo6808G0(abstractC1958u);
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        EnumC1063e enumC1063eMo3256d = abstractC1958u.mo3256d();
        AbstractC3975e abstractC3975e = this.f13559c;
        builder.setMinimumLatency(abstractC3975e.m6067b(enumC1063eMo3256d, jMo6808G0, i10));
        Set<AbstractC3975e.b> setMo6063b = abstractC3975e.mo6061c().get(enumC1063eMo3256d).mo6063b();
        if (setMo6063b.contains(AbstractC3975e.b.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (setMo6063b.contains(AbstractC3975e.b.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (setMo6063b.contains(AbstractC3975e.b.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", abstractC1958u.mo3254b());
        persistableBundle.putInt("priority", C5112a.m7408a(abstractC1958u.mo3256d()));
        if (abstractC1958u.mo3255c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC1958u.mo3255c(), 0));
        }
        builder.setExtras(persistableBundle);
        Object[] objArr = {abstractC1958u, Integer.valueOf(value), Long.valueOf(abstractC3975e.m6067b(abstractC1958u.mo3256d(), jMo6808G0, i10)), Long.valueOf(jMo6808G0), Integer.valueOf(i10)};
        if (Log.isLoggable("TRuntime.".concat("JobInfoScheduler"), 3)) {
            String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
        }
        jobScheduler.schedule(builder.build());
    }

    @Override // p286Nd.InterfaceC3987q
    /* JADX INFO: renamed from: b */
    public final void mo6066b(AbstractC1958u abstractC1958u, int i10) {
        mo6065a(abstractC1958u, i10, false);
    }
}
