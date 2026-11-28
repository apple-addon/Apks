package I3;

import C3.C1005x;
import J4.C1419k;
import J4.C1452q2;
import J4.InterfaceC1449q;
import J4.i4;
import N5.C1670v;
import android.os.IBinder;
import com.google.android.exoplayer2.offline.DownloadHelper;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7011c;

    public /* synthetic */ Z(Object obj, int i10, Object obj2) {
        this.f7009a = i10;
        this.f7010b = obj;
        this.f7011c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7009a) {
            case 0:
                androidx.media3.exoplayer.i iVar = (androidx.media3.exoplayer.i) this.f7011c;
                ((androidx.media3.exoplayer.d) this.f7010b).getClass();
                try {
                    synchronized (iVar) {
                    }
                    try {
                        iVar.f32055a.handleMessage(iVar.f32057c, iVar.f32058d);
                        return;
                    } finally {
                        iVar.a(true);
                    }
                } catch (C1290k e10) {
                    C1005x.e("Unexpected error delivering message on external thread.", e10);
                    throw new RuntimeException(e10);
                }
            case 1:
                i4 i4Var = (i4) this.f7010b;
                i4Var.getClass();
                IBinder iBinderAsBinder = ((InterfaceC1449q) this.f7011c).asBinder();
                C1419k<IBinder> c1419k = i4Var.f8626h;
                C1452q2.e eVarG = c1419k.g(iBinderAsBinder);
                if (eVarG != null) {
                    c1419k.o(eVarG);
                    return;
                }
                return;
            case 2:
                ((O5.d) this.f7010b).f14773b.b((C1670v) this.f7011c, 3);
                return;
            default:
                ((DownloadHelper) this.f7010b).lambda$onMediaPreparationFailed$3((IOException) this.f7011c);
                return;
        }
    }
}
