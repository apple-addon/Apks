package Ak;

import android.annotation.TargetApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ak.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0949c {

    /* JADX INFO: renamed from: Ak.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(24)
    public static final class a extends C0949c {
        @Override // Ak.C0949c
        public final List<? extends InterfaceC0951e.a> a(Executor executor) {
            return Arrays.asList(new C0953g(), new l(executor));
        }

        @Override // Ak.C0949c
        public final List<? extends InterfaceC0954h.a> b() {
            return Collections.singletonList(new w());
        }
    }

    public List<? extends InterfaceC0951e.a> a(Executor executor) {
        return Collections.singletonList(new l(executor));
    }

    public List<? extends InterfaceC0954h.a> b() {
        return Collections.EMPTY_LIST;
    }
}
