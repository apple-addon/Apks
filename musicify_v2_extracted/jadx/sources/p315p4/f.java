package p315p4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p315p4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<b> f68091a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<a> f68092a;

        public b(ArrayList arrayList) {
            this.f68092a = Collections.unmodifiableList(arrayList);
        }
    }

    public f(ArrayList arrayList) {
        this.f68091a = Collections.unmodifiableList(arrayList);
    }
}
