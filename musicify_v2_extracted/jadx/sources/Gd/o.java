package Gd;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class o {

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int value;

        a(int i10) {
            this.value = i10;
        }
    }

    public abstract Gd.a a();

    public abstract a b();
}
