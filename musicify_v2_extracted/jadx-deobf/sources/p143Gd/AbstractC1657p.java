package p143Gd;

import android.util.SparseArray;
import com.google.auto.value.AutoValue;

/* JADX INFO: renamed from: Gd.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AbstractC1657p {

    /* JADX INFO: renamed from: Gd.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        NOT_SET(0),
        EVENT_OVERRIDE(5);

        private static final SparseArray<a> valueMap;
        private final int value;

        static {
            a aVar = NOT_SET;
            a aVar2 = EVENT_OVERRIDE;
            SparseArray<a> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, aVar);
            sparseArray.put(5, aVar2);
        }

        a(int i10) {
            this.value = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC1660s mo2768a();

    /* JADX INFO: renamed from: b */
    public abstract a mo2769b();
}
