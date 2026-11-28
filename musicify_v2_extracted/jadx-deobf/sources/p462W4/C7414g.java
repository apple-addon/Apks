package p462W4;

import android.os.Bundle;
import android.view.View;
import androidx.preference.C9371c;
import androidx.recyclerview.widget.C9382D;
import androidx.recyclerview.widget.RecyclerView;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: W4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C7414g extends C9382D {

    /* JADX INFO: renamed from: f */
    public final RecyclerView f25098f;

    /* JADX INFO: renamed from: g */
    public final C9382D.a f25099g;

    /* JADX INFO: renamed from: h */
    public final a f25100h;

    /* JADX INFO: renamed from: W4.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C24879a {
        public a() {
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            C7414g c7414g = C7414g.this;
            c7414g.f25099g.mo1513d(view, c25281j);
            RecyclerView recyclerView = c7414g.f25098f;
            recyclerView.getClass();
            int iM13434M = RecyclerView.m13434M(view);
            RecyclerView.AbstractC9405f adapter = recyclerView.getAdapter();
            if (adapter instanceof C9371c) {
                ((C9371c) adapter).m13272y(iM13434M);
            }
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: g */
        public final boolean mo1514g(View view, int i10, Bundle bundle) {
            return C7414g.this.f25099g.mo1514g(view, i10, bundle);
        }
    }

    public C7414g(RecyclerView recyclerView) {
        super(recyclerView);
        this.f25099g = this.f33549e;
        this.f25100h = new a();
        this.f25098f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.C9382D
    /* JADX INFO: renamed from: j */
    public final C24879a mo9856j() {
        return this.f25100h;
    }
}
