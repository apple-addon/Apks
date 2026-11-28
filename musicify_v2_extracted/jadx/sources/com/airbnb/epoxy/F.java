package com.airbnb.epoxy;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import java.util.ArrayList;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F<U extends AbstractC3245w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f37390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f37391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class<U> f37393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f37394e;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends C<AbstractC3245w> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ AbstractC4927f f37395h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r rVar, Class cls, AbstractC4927f abstractC4927f) {
            super(rVar, cls);
            this.f37395h = abstractC4927f;
        }

        @Override // com.airbnb.epoxy.C
        public final void A() {
            this.f37395h.getClass();
        }

        @Override // com.airbnb.epoxy.C
        public final void B() {
            this.f37395h.getClass();
        }

        @Override // com.airbnb.epoxy.C
        public final void C(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
            this.f37395h.Z0(i10, i11, view, abstractC3245w);
        }

        @Override // com.airbnb.epoxy.C
        public final void x(AbstractC3245w abstractC3245w, View view) {
            this.f37395h.getClass();
        }

        @Override // com.airbnb.epoxy.C
        public final boolean y(AbstractC3245w<?> abstractC3245w) {
            F f10 = F.this;
            return (f10.f37394e.size() == 1 ? this.f37364e.isInstance(abstractC3245w) : f10.f37394e.contains(abstractC3245w.getClass())) && this.f37395h.X0(abstractC3245w);
        }

        @Override // com.airbnb.epoxy.InterfaceC3230g
        public final int z() {
            return F.this.f37392c;
        }
    }

    public F(r rVar, RecyclerView recyclerView, int i10, Class cls, ArrayList arrayList) {
        this.f37390a = rVar;
        this.f37391b = recyclerView;
        this.f37392c = i10;
        this.f37393d = cls;
        this.f37394e = arrayList;
    }

    public final androidx.recyclerview.widget.p a(AbstractC4927f abstractC4927f) {
        androidx.recyclerview.widget.p pVar = new androidx.recyclerview.widget.p(new a(this.f37390a, this.f37393d, abstractC4927f));
        pVar.i(this.f37391b);
        return pVar;
    }
}
