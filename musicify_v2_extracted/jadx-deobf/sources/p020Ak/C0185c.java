package p020Ak;

import android.annotation.TargetApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ak.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0185c {

    /* JADX INFO: renamed from: Ak.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(24)
    public static final class a extends C0185c {
        @Override // p020Ak.C0185c
        /* JADX INFO: renamed from: a */
        public final List<? extends InterfaceC0187e.a> mo374a(Executor executor) {
            return Arrays.asList(new C0189g(), new C0194l(executor));
        }

        @Override // p020Ak.C0185c
        /* JADX INFO: renamed from: b */
        public final List<? extends InterfaceC0190h.a> mo375b() {
            return Collections.singletonList(new C0205w());
        }
    }

    /* JADX INFO: renamed from: a */
    public List<? extends InterfaceC0187e.a> mo374a(Executor executor) {
        return Collections.singletonList(new C0194l(executor));
    }

    /* JADX INFO: renamed from: b */
    public List<? extends InterfaceC0190h.a> mo375b() {
        return Collections.EMPTY_LIST;
    }
}
