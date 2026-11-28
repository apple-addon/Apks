package p784o;

import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p315P0.C4569o;
import p943x2.C24873Q;

/* JADX INFO: renamed from: o.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20929h {

    /* JADX INFO: renamed from: c */
    public BaseInterpolator f67968c;

    /* JADX INFO: renamed from: d */
    public C4569o f67969d;

    /* JADX INFO: renamed from: e */
    public boolean f67970e;

    /* JADX INFO: renamed from: b */
    public long f67967b = -1;

    /* JADX INFO: renamed from: f */
    public final a f67971f = new a(this);

    /* JADX INFO: renamed from: a */
    public final ArrayList<C24873Q> f67966a = new ArrayList<>();

    /* JADX INFO: renamed from: o.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C4569o {

        /* JADX INFO: renamed from: b */
        public boolean f67972b;

        /* JADX INFO: renamed from: c */
        public int f67973c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20929h f67974d;

        public a(C20929h c20929h) {
            super(11);
            this.f67974d = c20929h;
            this.f67972b = false;
            this.f67973c = 0;
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: b */
        public final void mo11379b() {
            int i10 = this.f67973c + 1;
            this.f67973c = i10;
            C20929h c20929h = this.f67974d;
            if (i10 == c20929h.f67966a.size()) {
                C4569o c4569o = c20929h.f67969d;
                if (c4569o != null) {
                    c4569o.mo11379b();
                }
                this.f67973c = 0;
                this.f67972b = false;
                c20929h.f67970e = false;
            }
        }

        @Override // p315P0.C4569o, p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: d */
        public final void mo6878d() {
            if (this.f67972b) {
                return;
            }
            this.f67972b = true;
            C4569o c4569o = this.f67974d.f67969d;
            if (c4569o != null) {
                c4569o.mo6878d();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27511a() {
        if (this.f67970e) {
            Iterator<C24873Q> it = this.f67966a.iterator();
            while (it.hasNext()) {
                it.next().m30971b();
            }
            this.f67970e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27512b() {
        View view;
        if (this.f67970e) {
            return;
        }
        for (C24873Q c24873q : this.f67966a) {
            long j10 = this.f67967b;
            if (j10 >= 0) {
                c24873q.m30972c(j10);
            }
            BaseInterpolator baseInterpolator = this.f67968c;
            if (baseInterpolator != null && (view = c24873q.f84655a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.f67969d != null) {
                c24873q.m30973d(this.f67971f);
            }
            View view2 = c24873q.f84655a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f67970e = true;
    }
}
