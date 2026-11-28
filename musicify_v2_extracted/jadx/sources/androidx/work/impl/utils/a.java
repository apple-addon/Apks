package androidx.work.impl.utils;

import N5.Z;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import com.apple.android.music.mli.MLIViewModel;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34093d;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i10) {
        this.f34090a = i10;
        this.f34091b = obj;
        this.f34092c = obj2;
        this.f34093d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34090a) {
            case 0:
                Iterator<String> it = ((WorkDatabase) this.f34091b).g().g((String) this.f34092c).iterator();
                while (it.hasNext()) {
                    c.a((Z) this.f34093d, it.next());
                }
                break;
            default:
                ((MLIViewModel) this.f34091b).showCompletionBanner((MliProgress.MliProgressResult) this.f34092c, (MLIViewModel.a) this.f34093d);
                break;
        }
    }
}
