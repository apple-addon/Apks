package androidx.media;

import android.util.SparseIntArray;
import p946x5.InterfaceC24913d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompat implements InterfaceC24913d {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f32070b = 0;

    /* JADX INFO: renamed from: a */
    public AudioAttributesImpl f32071a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f32071a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f32071a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f32071a);
    }

    public final int hashCode() {
        return this.f32071a.hashCode();
    }

    public final String toString() {
        return this.f32071a.toString();
    }
}
