package p338Q2;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p108F.C1202b0;

/* JADX INFO: renamed from: Q2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4720a {

    /* JADX INFO: renamed from: f */
    public static final ThreadLocal<C4720a> f15806f = new ThreadLocal<>();

    /* JADX INFO: renamed from: d */
    public d f15810d;

    /* JADX INFO: renamed from: a */
    public final C1202b0<b, Long> f15807a = new C1202b0<>();

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f15808b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final a f15809c = new a();

    /* JADX INFO: renamed from: e */
    public boolean f15811e = false;

    /* JADX INFO: renamed from: Q2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: renamed from: Q2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo7011a(long j10);
    }

    /* JADX INFO: renamed from: Q2.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        public final a f15813a;

        public c(a aVar) {
            this.f15813a = aVar;
        }
    }

    /* JADX INFO: renamed from: Q2.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends c {

        /* JADX INFO: renamed from: b */
        public final Choreographer f15814b;

        /* JADX INFO: renamed from: c */
        public final a f15815c;

        /* JADX INFO: renamed from: Q2.a$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                ArrayList<b> arrayList;
                a aVar = d.this.f15813a;
                aVar.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                C4720a c4720a = C4720a.this;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i10 = 0;
                while (true) {
                    arrayList = c4720a.f15808b;
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    b bVar = arrayList.get(i10);
                    if (bVar != null) {
                        C1202b0<b, Long> c1202b0 = c4720a.f15807a;
                        Long l = c1202b0.get(bVar);
                        if (l == null) {
                            bVar.mo7011a(jUptimeMillis);
                        } else if (l.longValue() < jUptimeMillis2) {
                            c1202b0.remove(bVar);
                            bVar.mo7011a(jUptimeMillis);
                        }
                    }
                    i10++;
                }
                if (c4720a.f15811e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    c4720a.f15811e = false;
                }
                if (arrayList.size() > 0) {
                    if (c4720a.f15810d == null) {
                        c4720a.f15810d = new d(c4720a.f15809c);
                    }
                    d dVar = c4720a.f15810d;
                    dVar.f15814b.postFrameCallback(dVar.f15815c);
                }
            }
        }

        public d(a aVar) {
            super(aVar);
            this.f15814b = Choreographer.getInstance();
            this.f15815c = new a();
        }
    }
}
