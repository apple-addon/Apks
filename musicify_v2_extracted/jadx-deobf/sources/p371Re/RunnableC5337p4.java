package p371Re;

import com.apple.android.music.settings.fragment.C14798e;
import p870s8.C23128j;

/* JADX INFO: renamed from: Re.p4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5337p4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18294a = 0;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f18295b;

    public /* synthetic */ RunnableC5337p4() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18294a) {
            case 0:
                ((C5155I1) this.f18295b).m7464F();
                break;
            default:
                C23128j.m29420a(((C14798e) this.f18295b).getContext().getApplicationContext());
                break;
        }
    }

    public RunnableC5337p4(C14798e c14798e) {
        this.f18295b = c14798e;
    }
}
