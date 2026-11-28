package I8;

import com.apple.android.music.model.BasePlaybackItem;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<BasePlaybackItem> f7384f;

    public c(int i10, int i11, int i12, int i13, int i14, List<BasePlaybackItem> itemsToBeRepaired) {
        l.g(itemsToBeRepaired, "itemsToBeRepaired");
        this.f7379a = i10;
        this.f7380b = i11;
        this.f7381c = i12;
        this.f7382d = i13;
        this.f7383e = i14;
        this.f7384f = itemsToBeRepaired;
    }
}
