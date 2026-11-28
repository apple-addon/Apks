package p943x2;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p771n2.C20728b;

/* JADX INFO: renamed from: x2.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24876U {

    /* JADX INFO: renamed from: a */
    public c f84656a;

    /* JADX INFO: renamed from: x2.U$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends d {

        /* JADX INFO: renamed from: a */
        public final WindowInsetsAnimation f84660a;

        /* JADX INFO: renamed from: x2.U$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends WindowInsetsAnimation.Callback {

            /* JADX INFO: renamed from: a */
            public final b f84661a;

            /* JADX INFO: renamed from: b */
            public List<C24876U> f84662b;

            /* JADX INFO: renamed from: c */
            public ArrayList<C24876U> f84663c;

            /* JADX INFO: renamed from: d */
            public final HashMap<WindowInsetsAnimation, C24876U> f84664d;

            public a(b bVar) {
                super(bVar.f84659a);
                this.f84664d = new HashMap<>();
                this.f84661a = bVar;
            }

            /* JADX INFO: renamed from: a */
            public final C24876U m30976a(WindowInsetsAnimation windowInsetsAnimation) {
                HashMap<WindowInsetsAnimation, C24876U> map = this.f84664d;
                C24876U c24876u = map.get(windowInsetsAnimation);
                if (c24876u != null) {
                    return c24876u;
                }
                C24876U c24876u2 = new C24876U();
                c24876u2.f84656a = new c(new WindowInsetsAnimation(0, null, 0L));
                c24876u2.f84656a = new c(windowInsetsAnimation);
                map.put(windowInsetsAnimation, c24876u2);
                return c24876u2;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f84661a.mo8220a(m30976a(windowInsetsAnimation));
                this.f84664d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                m30976a(windowInsetsAnimation);
                this.f84661a.mo8221b();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<C24876U> arrayList = this.f84663c;
                if (arrayList == null) {
                    ArrayList<C24876U> arrayList2 = new ArrayList<>(list.size());
                    this.f84663c = arrayList2;
                    this.f84662b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimation = list.get(size);
                    C24876U c24876uM30976a = m30976a(windowInsetsAnimation);
                    c24876uM30976a.f84656a.f84660a.setFraction(windowInsetsAnimation.getFraction());
                    this.f84663c.add(c24876uM30976a);
                }
                return this.f84661a.mo7167c(C24877V.m30978h(null, windowInsets), this.f84662b).m30984g();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                a aVarMo7168d = this.f84661a.mo7168d(m30976a(windowInsetsAnimation), new a(bounds));
                aVarMo7168d.getClass();
                return new WindowInsetsAnimation.Bounds(aVarMo7168d.f84657a.m27296c(), aVarMo7168d.f84658b.m27296c());
            }
        }

        public c(WindowInsetsAnimation windowInsetsAnimation) {
            this.f84660a = windowInsetsAnimation;
        }
    }

    /* JADX INFO: renamed from: x2.U$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: renamed from: x2.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C20728b f84657a;

        /* JADX INFO: renamed from: b */
        public final C20728b f84658b;

        public a(C20728b c20728b, C20728b c20728b2) {
            this.f84657a = c20728b;
            this.f84658b = c20728b2;
        }

        public final String toString() {
            return "Bounds{lower=" + this.f84657a + " upper=" + this.f84658b + "}";
        }

        public a(WindowInsetsAnimation.Bounds bounds) {
            this.f84657a = C20728b.m27295b(bounds.getLowerBound());
            this.f84658b = C20728b.m27295b(bounds.getUpperBound());
        }
    }

    /* JADX INFO: renamed from: x2.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final int f84659a;

        public b(int i10) {
            this.f84659a = i10;
        }

        /* JADX INFO: renamed from: c */
        public abstract C24877V mo7167c(C24877V c24877v, List<C24876U> list);

        /* JADX INFO: renamed from: d */
        public abstract a mo7168d(C24876U c24876u, a aVar);

        /* JADX INFO: renamed from: b */
        public void mo8221b() {
        }

        /* JADX INFO: renamed from: a */
        public void mo8220a(C24876U c24876u) {
        }
    }
}
