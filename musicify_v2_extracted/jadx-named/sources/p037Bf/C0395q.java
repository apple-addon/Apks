package p037Bf;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: renamed from: Bf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0395q extends AbstractC0393o {

    /* JADX INFO: renamed from: Bf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            C0395q c0395q = C0395q.this;
            if (c0395q.f1406e.isEmpty()) {
                return;
            }
            outline.setPath(c0395q.f1406e);
        }
    }

    public C0395q(NavigationView navigationView) {
        m705d(navigationView);
    }

    /* JADX INFO: renamed from: d */
    private void m705d(View view) {
        view.setOutlineProvider(new a());
    }

    @Override // p037Bf.AbstractC0393o
    /* JADX INFO: renamed from: a */
    public final void mo701a(NavigationView navigationView) {
        navigationView.setClipToOutline(!this.f1402a);
        if (this.f1402a) {
            navigationView.invalidate();
        } else {
            navigationView.invalidateOutline();
        }
    }

    @Override // p037Bf.AbstractC0393o
    /* JADX INFO: renamed from: b */
    public final boolean mo702b() {
        return this.f1402a;
    }
}
