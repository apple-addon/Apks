package androidx.media3.exoplayer;

import com.google.android.exoplayer2.C;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31987c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f31988a = C.TIME_UNSET;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f31989b = -3.4028235E38f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f31990c = C.TIME_UNSET;
    }

    public f(a aVar) {
        this.f31985a = aVar.f31988a;
        this.f31986b = aVar.f31989b;
        this.f31987c = aVar.f31990c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f31985a == fVar.f31985a && this.f31986b == fVar.f31986b && this.f31987c == fVar.f31987c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f31985a), Float.valueOf(this.f31986b), Long.valueOf(this.f31987c));
    }
}
