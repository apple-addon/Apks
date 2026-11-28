package bf;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: renamed from: bf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10018b extends FloatingActionButton.AbstractC17624a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36665a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BottomAppBar f36666b;

    /* JADX INFO: renamed from: bf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends FloatingActionButton.AbstractC17624a {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC17624a
        /* JADX INFO: renamed from: b */
        public final void mo14259b() {
            BottomAppBar bottomAppBar = C10018b.this.f36666b;
            int i10 = BottomAppBar.f55778W0;
        }
    }

    public C10018b(BottomAppBar bottomAppBar, int i10) {
        this.f36666b = bottomAppBar;
        this.f36665a = i10;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC17624a
    /* JADX INFO: renamed from: a */
    public final void mo14258a(FloatingActionButton floatingActionButton) {
        int i10 = BottomAppBar.f55778W0;
        floatingActionButton.setTranslationX(this.f36666b.m22220F(this.f36665a));
        floatingActionButton.m22419m(new a(), true);
    }
}
