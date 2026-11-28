package p067D1;

import android.graphics.Typeface;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: D1.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0745A extends InterfaceC25516D1<Object> {

    /* JADX INFO: renamed from: D1.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0745A {

        /* JADX INFO: renamed from: a */
        public final Object f2491a;

        /* JADX INFO: renamed from: b */
        public final boolean f2492b = true;

        public a(Typeface typeface) {
            this.f2491a = typeface;
        }

        @Override // p067D1.InterfaceC0745A
        /* JADX INFO: renamed from: c */
        public final boolean mo1358c() {
            return this.f2492b;
        }

        @Override // p984z0.InterfaceC25516D1
        public final Object getValue() {
            return this.f2491a;
        }
    }

    /* JADX INFO: renamed from: c */
    boolean mo1358c();
}
