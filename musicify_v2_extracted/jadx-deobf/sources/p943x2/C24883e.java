package p943x2;

import android.graphics.Path;
import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: x2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24883e {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f84712a;

    /* JADX INFO: renamed from: x2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Path m31036a(DisplayCutout displayCutout) {
            return displayCutout.getCutoutPath();
        }
    }

    public C24883e(DisplayCutout displayCutout) {
        this.f84712a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C24883e.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f84712a, ((C24883e) obj).f84712a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f84712a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f84712a + "}";
    }
}
