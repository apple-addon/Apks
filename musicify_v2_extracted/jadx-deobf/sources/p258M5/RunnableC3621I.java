package p258M5;

import com.apple.android.music.common.actionsheet.C11628M;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.concurrent.atomic.AtomicBoolean;
import p609e.ActivityC18198i;
import tf.C23331d;

/* JADX INFO: renamed from: M5.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3621I implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12401a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12402b;

    public /* synthetic */ RunnableC3621I(Object obj, int i10) {
        this.f12401a = i10;
        this.f12402b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f12402b;
        switch (this.f12401a) {
            case 0:
                ((AtomicBoolean) obj).set(true);
                break;
            case 1:
                ExtensionsKt.m19317w((C11628M) obj);
                break;
            case 2:
                ActivityC18198i.d dVar = (ActivityC18198i.d) obj;
                Runnable runnable = dVar.f58532b;
                if (runnable != null) {
                    runnable.run();
                    dVar.f58532b = null;
                }
                break;
            default:
                ((C23331d) obj).m29633a(true);
                break;
        }
    }
}
