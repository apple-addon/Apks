package p039bf;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends FloatingActionButton.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f36105b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends FloatingActionButton.a {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public final void b() {
            BottomAppBar bottomAppBar = b.this.f36105b;
            int i10 = BottomAppBar.f54330W0;
        }
    }

    public b(BottomAppBar bottomAppBar, int i10) {
        this.f36105b = bottomAppBar;
        this.f36104a = i10;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public final void a(FloatingActionButton floatingActionButton) {
        int i10 = BottomAppBar.f54330W0;
        floatingActionButton.setTranslationX(this.f36105b.F(this.f36104a));
        floatingActionButton.m(new a(), true);
    }
}
