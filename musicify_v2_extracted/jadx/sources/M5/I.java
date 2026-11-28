package M5;

import com.apple.android.music.common.actionsheet.M;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12250b;

    public /* synthetic */ I(Object obj, int i10) {
        this.f12249a = i10;
        this.f12250b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f12250b;
        switch (this.f12249a) {
            case 0:
                ((AtomicBoolean) obj).set(true);
                break;
            case 1:
                ExtensionsKt.w((M) obj);
                break;
            case 2:
                e.i.d dVar = (e.i.d) obj;
                Runnable runnable = dVar.f57019b;
                if (runnable != null) {
                    runnable.run();
                    dVar.f57019b = null;
                }
                break;
            default:
                ((p404tf.d) obj).a(true);
                break;
        }
    }
}
