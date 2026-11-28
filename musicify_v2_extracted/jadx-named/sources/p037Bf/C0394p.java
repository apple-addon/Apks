package p037Bf;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: renamed from: Bf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0394p extends AbstractC0393o {

    /* JADX INFO: renamed from: f */
    public boolean f1407f = false;

    /* JADX INFO: renamed from: g */
    public float f1408g = 0.0f;

    /* JADX INFO: renamed from: Bf.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            C0394p c0394p = C0394p.this;
            if (c0394p.f1404c == null || c0394p.f1405d.isEmpty()) {
                return;
            }
            RectF rectF = c0394p.f1405d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, c0394p.f1408g);
        }
    }

    public C0394p(NavigationView navigationView) {
        m704d(navigationView);
    }

    /* JADX INFO: renamed from: d */
    private void m704d(View view) {
        view.setOutlineProvider(new a());
    }

    @Override // p037Bf.AbstractC0393o
    /* JADX INFO: renamed from: a */
    public final void mo701a(NavigationView navigationView) {
        C0388j c0388j;
        C0388j c0388j2;
        RectF rectF;
        C0388j c0388j3 = this.f1404c;
        this.f1408g = (c0388j3 == null || (rectF = this.f1405d) == null) ? 0.0f : c0388j3.f1338f.mo650a(rectF);
        boolean z10 = false;
        if ((this.f1405d.isEmpty() || (c0388j2 = this.f1404c) == null) ? false : c0388j2.m681f(this.f1405d)) {
            z10 = true;
        } else if (!this.f1405d.isEmpty() && (c0388j = this.f1404c) != null && this.f1403b && !c0388j.m681f(this.f1405d)) {
            C0388j c0388j4 = this.f1404c;
            if ((c0388j4.f1333a instanceof C0387i) && (c0388j4.f1334b instanceof C0387i) && (c0388j4.f1336d instanceof C0387i) && (c0388j4.f1335c instanceof C0387i)) {
                float fMo650a = c0388j4.f1337e.mo650a(this.f1405d);
                float fMo650a2 = this.f1404c.f1338f.mo650a(this.f1405d);
                float fMo650a3 = this.f1404c.f1340h.mo650a(this.f1405d);
                float fMo650a4 = this.f1404c.f1339g.mo650a(this.f1405d);
                if (fMo650a == 0.0f && fMo650a3 == 0.0f && fMo650a2 == fMo650a4) {
                    RectF rectF2 = this.f1405d;
                    rectF2.set(rectF2.left - fMo650a2, rectF2.top, rectF2.right, rectF2.bottom);
                    this.f1408g = fMo650a2;
                } else if (fMo650a == 0.0f && fMo650a2 == 0.0f && fMo650a3 == fMo650a4) {
                    RectF rectF3 = this.f1405d;
                    rectF3.set(rectF3.left, rectF3.top - fMo650a3, rectF3.right, rectF3.bottom);
                    this.f1408g = fMo650a3;
                } else if (fMo650a2 == 0.0f && fMo650a4 == 0.0f && fMo650a == fMo650a3) {
                    RectF rectF4 = this.f1405d;
                    rectF4.set(rectF4.left, rectF4.top, rectF4.right + fMo650a, rectF4.bottom);
                    this.f1408g = fMo650a;
                } else if (fMo650a3 == 0.0f && fMo650a4 == 0.0f && fMo650a == fMo650a2) {
                    RectF rectF5 = this.f1405d;
                    rectF5.set(rectF5.left, rectF5.top, rectF5.right, rectF5.bottom + fMo650a);
                    this.f1408g = fMo650a;
                }
                z10 = true;
            }
        }
        this.f1407f = z10;
        navigationView.setClipToOutline(!mo702b());
        if (mo702b()) {
            navigationView.invalidate();
        } else {
            navigationView.invalidateOutline();
        }
    }

    @Override // p037Bf.AbstractC0393o
    /* JADX INFO: renamed from: b */
    public final boolean mo702b() {
        return !this.f1407f || this.f1402a;
    }
}
