package androidx.media3.exoplayer;

import com.google.android.exoplayer2.C16311C;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.exoplayer.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9229f {

    /* JADX INFO: renamed from: a */
    public final long f32461a;

    /* JADX INFO: renamed from: b */
    public final float f32462b;

    /* JADX INFO: renamed from: c */
    public final long f32463c;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f32464a = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: b */
        public float f32465b = -3.4028235E38f;

        /* JADX INFO: renamed from: c */
        public long f32466c = C16311C.TIME_UNSET;
    }

    public C9229f(a aVar) {
        this.f32461a = aVar.f32464a;
        this.f32462b = aVar.f32465b;
        this.f32463c = aVar.f32466c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9229f)) {
            return false;
        }
        C9229f c9229f = (C9229f) obj;
        return this.f32461a == c9229f.f32461a && this.f32462b == c9229f.f32462b && this.f32463c == c9229f.f32463c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f32461a), Float.valueOf(this.f32462b), Long.valueOf(this.f32463c));
    }
}
