package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public AudioAttributes f32072a;

    /* JADX INFO: renamed from: b */
    public int f32073b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f32072a.equals(((AudioAttributesImplApi21) obj).f32072a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f32072a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f32072a;
    }
}
