package p289o;

import P0.o;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseInterpolator f66303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f66304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66305e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f66302b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f66306f = new a(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<Q> f66301a = new ArrayList<>();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f66307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f66308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h f66309d;

        public a(h hVar) {
            super(11);
            this.f66309d = hVar;
            this.f66307b = false;
            this.f66308c = 0;
        }

        @Override // p468x2.S
        public final void b() {
            int i10 = this.f66308c + 1;
            this.f66308c = i10;
            h hVar = this.f66309d;
            if (i10 == hVar.f66301a.size()) {
                o oVar = hVar.f66304d;
                if (oVar != null) {
                    oVar.b();
                }
                this.f66308c = 0;
                this.f66307b = false;
                hVar.f66305e = false;
            }
        }

        @Override // P0.o, p468x2.S
        public final void d() {
            if (this.f66307b) {
                return;
            }
            this.f66307b = true;
            o oVar = this.f66309d.f66304d;
            if (oVar != null) {
                oVar.d();
            }
        }
    }

    public final void a() {
        if (this.f66305e) {
            Iterator<Q> it = this.f66301a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f66305e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f66305e) {
            return;
        }
        for (Q q2 : this.f66301a) {
            long j10 = this.f66302b;
            if (j10 >= 0) {
                q2.c(j10);
            }
            BaseInterpolator baseInterpolator = this.f66303c;
            if (baseInterpolator != null && (view = q2.f82807a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.f66304d != null) {
                q2.d(this.f66306f);
            }
            View view2 = q2.f82807a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f66305e = true;
    }
}
