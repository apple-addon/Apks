package p943x2;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: renamed from: x2.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24899u {

    /* JADX INFO: renamed from: a */
    public final c f84731a;

    /* JADX INFO: renamed from: x2.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        public final ScrollFeedbackProvider f84732a;

        public a(NestedScrollView nestedScrollView) {
            this.f84732a = ScrollFeedbackProvider.createProvider(nestedScrollView);
        }

        @Override // p943x2.C24899u.c
        /* JADX INFO: renamed from: a */
        public final void mo31048a(int i10, int i11, int i12, boolean z10) {
            this.f84732a.onScrollLimit(i10, i11, i12, z10);
        }

        @Override // p943x2.C24899u.c
        /* JADX INFO: renamed from: b */
        public final void mo31049b(int i10, int i11, int i12, int i13) {
            this.f84732a.onScrollProgress(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: x2.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo31048a(int i10, int i11, int i12, boolean z10);

        /* JADX INFO: renamed from: b */
        void mo31049b(int i10, int i11, int i12, int i13);
    }

    public C24899u(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f84731a = new a(nestedScrollView);
        } else {
            this.f84731a = new b();
        }
    }

    /* JADX INFO: renamed from: x2.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements c {
        @Override // p943x2.C24899u.c
        /* JADX INFO: renamed from: a */
        public final void mo31048a(int i10, int i11, int i12, boolean z10) {
        }

        @Override // p943x2.C24899u.c
        /* JADX INFO: renamed from: b */
        public final void mo31049b(int i10, int i11, int i12, int i13) {
        }
    }
}
