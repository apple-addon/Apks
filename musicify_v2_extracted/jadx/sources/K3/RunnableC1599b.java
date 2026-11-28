package K3;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: renamed from: K3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1599b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10325b;

    public /* synthetic */ RunnableC1599b(Object obj, int i10) {
        this.f10324a = i10;
        this.f10325b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.f10324a) {
            case 0:
                ((C1600c) this.f10325b).c();
                break;
            default:
                androidx.profileinstaller.c.b((Context) this.f10325b, new p007a5.i(), androidx.profileinstaller.c.f33034a, false);
                break;
        }
    }
}
