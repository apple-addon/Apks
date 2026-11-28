package p468x2;

import android.graphics.Path;
import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: x2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6761e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f82863a;

    /* JADX INFO: renamed from: x2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static Path a(DisplayCutout displayCutout) {
            return displayCutout.getCutoutPath();
        }
    }

    public C6761e(DisplayCutout displayCutout) {
        this.f82863a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6761e.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f82863a, ((C6761e) obj).f82863a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f82863a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f82863a + "}";
    }
}
