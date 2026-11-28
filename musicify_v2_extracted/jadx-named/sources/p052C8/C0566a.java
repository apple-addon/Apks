package p052C8;

import com.apple.android.music.playback.model.AudioQuality;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p159H8.C1909b;
import p992z8.C25758d;

/* JADX INFO: renamed from: C8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0566a extends C0568c {

    /* JADX INFO: renamed from: c */
    public final AudioQuality f1919c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0566a(C1909b downloadQueueItem, ArrayList arrayList) {
        super(C0568c.a.DOWNLOAD_COMPLETE, downloadQueueItem);
        C19981l.m26525g(downloadQueueItem, "downloadQueueItem");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof C25758d) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AudioQuality audioQuality = ((C25758d) it.next()).f89213y.f89203l;
            if (audioQuality != null && audioQuality != AudioQuality.NONE) {
                this.f1919c = audioQuality;
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
