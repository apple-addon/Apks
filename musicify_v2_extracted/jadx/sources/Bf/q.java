package Bf;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends o {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            q qVar = q.this;
            if (qVar.f1418e.isEmpty()) {
                return;
            }
            outline.setPath(qVar.f1418e);
        }
    }

    public q(NavigationView navigationView) {
        d(navigationView);
    }

    private void d(View view) {
        view.setOutlineProvider(new a());
    }

    @Override // Bf.o
    public final void a(NavigationView navigationView) {
        navigationView.setClipToOutline(!this.f1414a);
        if (this.f1414a) {
            navigationView.invalidate();
        } else {
            navigationView.invalidateOutline();
        }
    }

    @Override // Bf.o
    public final boolean b() {
        return this.f1414a;
    }
}
