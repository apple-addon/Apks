package D1;

import android.graphics.Typeface;
import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface A extends D1<Object> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f2492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2493b = true;

        public a(Typeface typeface) {
            this.f2492a = typeface;
        }

        @Override // D1.A
        public final boolean c() {
            return this.f2493b;
        }

        @Override // p506z0.D1
        public final Object getValue() {
            return this.f2492a;
        }
    }

    boolean c();
}
