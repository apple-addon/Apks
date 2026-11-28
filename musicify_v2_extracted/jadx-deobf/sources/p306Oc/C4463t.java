package p306Oc;

import java.util.HashMap;
import java.util.List;
import p642fd.C18455a;

/* JADX INFO: renamed from: Oc.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4463t {

    /* JADX INFO: renamed from: a */
    public final C4465v f15165a;

    /* JADX INFO: renamed from: b */
    public final a f15166b;

    /* JADX INFO: renamed from: Oc.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final HashMap f15167a = new HashMap();

        /* JADX INFO: renamed from: Oc.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26003a<Model> {

            /* JADX INFO: renamed from: a */
            public final List<InterfaceC4461r<Model, ?>> f15168a;

            public C26003a(List<InterfaceC4461r<Model, ?>> list) {
                this.f15168a = list;
            }
        }
    }

    public C4463t(C18455a.c cVar) {
        C4465v c4465v = new C4465v(cVar);
        this.f15166b = new a();
        this.f15165a = c4465v;
    }
}
