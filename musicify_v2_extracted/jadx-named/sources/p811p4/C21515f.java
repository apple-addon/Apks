package p811p4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: p4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21515f extends AbstractC21511b {

    /* JADX INFO: renamed from: a */
    public final List<b> f69778a;

    /* JADX INFO: renamed from: p4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: p4.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<a> f69779a;

        public b(ArrayList arrayList) {
            this.f69779a = Collections.unmodifiableList(arrayList);
        }
    }

    public C21515f(ArrayList arrayList) {
        this.f69778a = Collections.unmodifiableList(arrayList);
    }
}
