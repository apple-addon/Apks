package p216K3;

import android.content.Context;
import androidx.profileinstaller.C9377c;
import java.io.IOException;
import p544a5.ExecutorC8417i;

/* JADX INFO: renamed from: K3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3177b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10444b;

    public /* synthetic */ RunnableC3177b(Object obj, int i10) {
        this.f10443a = i10;
        this.f10444b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.f10443a) {
            case 0:
                ((C3178c) this.f10444b).m5024c();
                break;
            default:
                C9377c.m13279b((Context) this.f10444b, new ExecutorC8417i(), C9377c.f33535a, false);
                break;
        }
    }
}
