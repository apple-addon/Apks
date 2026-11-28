package C8;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1941c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(H8.b downloadQueueItem, ArrayList arrayList) {
        super(c.a.DOWNLOAD_PREPARED, downloadQueueItem);
        kotlin.jvm.internal.l.g(downloadQueueItem, "downloadQueueItem");
        this.f1941c = arrayList;
    }
}
