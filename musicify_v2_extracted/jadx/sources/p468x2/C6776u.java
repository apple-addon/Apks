package p468x2;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: renamed from: x2.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6776u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f82882a;

    /* JADX INFO: renamed from: x2.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ScrollFeedbackProvider f82883a;

        public a(NestedScrollView nestedScrollView) {
            this.f82883a = ScrollFeedbackProvider.createProvider(nestedScrollView);
        }

        @Override // p468x2.C6776u.c
        public final void a(int i10, int i11, int i12, boolean z10) {
            this.f82883a.onScrollLimit(i10, i11, i12, z10);
        }

        @Override // p468x2.C6776u.c
        public final void b(int i10, int i11, int i12, int i13) {
            this.f82883a.onScrollProgress(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: x2.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(int i10, int i11, int i12, boolean z10);

        void b(int i10, int i11, int i12, int i13);
    }

    public C6776u(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f82882a = new a(nestedScrollView);
        } else {
            this.f82882a = new b();
        }
    }

    /* JADX INFO: renamed from: x2.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements c {
        @Override // p468x2.C6776u.c
        public final void a(int i10, int i11, int i12, boolean z10) {
        }

        @Override // p468x2.C6776u.c
        public final void b(int i10, int i11, int i12, int i13) {
        }
    }
}
