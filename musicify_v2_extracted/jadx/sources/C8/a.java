package C8;

import com.apple.android.music.playback.model.AudioQuality;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioQuality f1923c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(H8.b downloadQueueItem, ArrayList arrayList) {
        super(c.a.DOWNLOAD_COMPLETE, downloadQueueItem);
        kotlin.jvm.internal.l.g(downloadQueueItem, "downloadQueueItem");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof p514z8.d) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AudioQuality audioQuality = ((p514z8.d) it.next()).f87267y.l;
            if (audioQuality != null && audioQuality != AudioQuality.NONE) {
                this.f1923c = audioQuality;
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
