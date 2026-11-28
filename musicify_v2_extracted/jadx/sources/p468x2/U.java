package p468x2;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f82808a;

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsAnimation f82812a;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends WindowInsetsAnimation.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f82813a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public List<U> f82814b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public ArrayList<U> f82815c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final HashMap<WindowInsetsAnimation, U> f82816d;

            public a(b bVar) {
                super(bVar.f82811a);
                this.f82816d = new HashMap<>();
                this.f82813a = bVar;
            }

            public final U a(WindowInsetsAnimation windowInsetsAnimation) {
                HashMap<WindowInsetsAnimation, U> map = this.f82816d;
                U u9 = map.get(windowInsetsAnimation);
                if (u9 != null) {
                    return u9;
                }
                U u10 = new U();
                u10.f82808a = new c(new WindowInsetsAnimation(0, null, 0L));
                u10.f82808a = new c(windowInsetsAnimation);
                map.put(windowInsetsAnimation, u10);
                return u10;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f82813a.a(a(windowInsetsAnimation));
                this.f82816d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                a(windowInsetsAnimation);
                this.f82813a.b();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<U> arrayList = this.f82815c;
                if (arrayList == null) {
                    ArrayList<U> arrayList2 = new ArrayList<>(list.size());
                    this.f82815c = arrayList2;
                    this.f82814b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimation = list.get(size);
                    U uA = a(windowInsetsAnimation);
                    uA.f82808a.f82812a.setFraction(windowInsetsAnimation.getFraction());
                    this.f82815c.add(uA);
                }
                return this.f82813a.c(V.h(null, windowInsets), this.f82814b).g();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                a aVarD = this.f82813a.d(a(windowInsetsAnimation), new a(bounds));
                aVarD.getClass();
                return new WindowInsetsAnimation.Bounds(aVarD.f82809a.c(), aVarD.f82810b.c());
            }
        }

        public c(WindowInsetsAnimation windowInsetsAnimation) {
            this.f82812a = windowInsetsAnimation;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p272n2.b f82809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p272n2.b f82810b;

        public a(p272n2.b bVar, p272n2.b bVar2) {
            this.f82809a = bVar;
            this.f82810b = bVar2;
        }

        public final String toString() {
            return "Bounds{lower=" + this.f82809a + " upper=" + this.f82810b + "}";
        }

        public a(WindowInsetsAnimation.Bounds bounds) {
            this.f82809a = p272n2.b.b(bounds.getLowerBound());
            this.f82810b = p272n2.b.b(bounds.getUpperBound());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82811a;

        public b(int i10) {
            this.f82811a = i10;
        }

        public abstract V c(V v9, List<U> list);

        public abstract a d(U u9, a aVar);

        public void b() {
        }

        public void a(U u9) {
        }
    }
}
