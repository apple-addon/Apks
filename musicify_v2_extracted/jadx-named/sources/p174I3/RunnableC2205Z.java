package p174I3;

import android.os.IBinder;
import androidx.media3.exoplayer.C9201d;
import androidx.media3.exoplayer.C9232i;
import com.google.android.exoplayer2.offline.DownloadHelper;
import java.io.IOException;
import p047C3.C0550x;
import p196J4.BinderC2721i4;
import p196J4.C2728k;
import p196J4.C2767q2;
import p196J4.InterfaceC2764q;
import p279N5.C3908v;
import p299O5.C4397d;

/* JADX INFO: renamed from: I3.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2205Z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7078b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7079c;

    public /* synthetic */ RunnableC2205Z(Object obj, int i10, Object obj2) {
        this.f7077a = i10;
        this.f7078b = obj;
        this.f7079c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7077a) {
            case 0:
                C9232i c9232i = (C9232i) this.f7079c;
                ((C9201d) this.f7078b).getClass();
                try {
                    synchronized (c9232i) {
                    }
                    try {
                        c9232i.f32535a.handleMessage(c9232i.f32537c, c9232i.f32538d);
                        return;
                    } finally {
                        c9232i.m13037a(true);
                    }
                } catch (C2226k e10) {
                    C0550x.m1060e("Unexpected error delivering message on external thread.", e10);
                    throw new RuntimeException(e10);
                }
            case 1:
                BinderC2721i4 binderC2721i4 = (BinderC2721i4) this.f7078b;
                binderC2721i4.getClass();
                IBinder iBinderAsBinder = ((InterfaceC2764q) this.f7079c).asBinder();
                C2728k<IBinder> c2728k = binderC2721i4.f8724h;
                C2767q2.e eVarM4465g = c2728k.m4465g(iBinderAsBinder);
                if (eVarM4465g != null) {
                    c2728k.m4473o(eVarM4465g);
                    return;
                }
                return;
            case 2:
                ((C4397d) this.f7078b).f14962b.m5947b((C3908v) this.f7079c, 3);
                return;
            default:
                ((DownloadHelper) this.f7078b).lambda$onMediaPreparationFailed$3((IOException) this.f7079c);
                return;
        }
    }
}
