package Bf;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1419f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1420g = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            p pVar = p.this;
            if (pVar.f1416c == null || pVar.f1417d.isEmpty()) {
                return;
            }
            RectF rectF = pVar.f1417d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, pVar.f1420g);
        }
    }

    public p(NavigationView navigationView) {
        d(navigationView);
    }

    private void d(View view) {
        view.setOutlineProvider(new a());
    }

    @Override // Bf.o
    public final void a(NavigationView navigationView) {
        j jVar;
        j jVar2;
        RectF rectF;
        j jVar3 = this.f1416c;
        this.f1420g = (jVar3 == null || (rectF = this.f1417d) == null) ? 0.0f : jVar3.f1353f.a(rectF);
        boolean z10 = false;
        if ((this.f1417d.isEmpty() || (jVar2 = this.f1416c) == null) ? false : jVar2.f(this.f1417d)) {
            z10 = true;
        } else if (!this.f1417d.isEmpty() && (jVar = this.f1416c) != null && this.f1415b && !jVar.f(this.f1417d)) {
            j jVar4 = this.f1416c;
            if ((jVar4.f1348a instanceof i) && (jVar4.f1349b instanceof i) && (jVar4.f1351d instanceof i) && (jVar4.f1350c instanceof i)) {
                float fA = jVar4.f1352e.a(this.f1417d);
                float fA2 = this.f1416c.f1353f.a(this.f1417d);
                float fA3 = this.f1416c.f1355h.a(this.f1417d);
                float fA4 = this.f1416c.f1354g.a(this.f1417d);
                if (fA == 0.0f && fA3 == 0.0f && fA2 == fA4) {
                    RectF rectF2 = this.f1417d;
                    rectF2.set(rectF2.left - fA2, rectF2.top, rectF2.right, rectF2.bottom);
                    this.f1420g = fA2;
                } else if (fA == 0.0f && fA2 == 0.0f && fA3 == fA4) {
                    RectF rectF3 = this.f1417d;
                    rectF3.set(rectF3.left, rectF3.top - fA3, rectF3.right, rectF3.bottom);
                    this.f1420g = fA3;
                } else if (fA2 == 0.0f && fA4 == 0.0f && fA == fA3) {
                    RectF rectF4 = this.f1417d;
                    rectF4.set(rectF4.left, rectF4.top, rectF4.right + fA, rectF4.bottom);
                    this.f1420g = fA;
                } else if (fA3 == 0.0f && fA4 == 0.0f && fA == fA2) {
                    RectF rectF5 = this.f1417d;
                    rectF5.set(rectF5.left, rectF5.top, rectF5.right, rectF5.bottom + fA);
                    this.f1420g = fA;
                }
                z10 = true;
            }
        }
        this.f1419f = z10;
        navigationView.setClipToOutline(!b());
        if (b()) {
            navigationView.invalidate();
        } else {
            navigationView.invalidateOutline();
        }
    }

    @Override // Bf.o
    public final boolean b() {
        return !this.f1419f || this.f1414a;
    }
}
