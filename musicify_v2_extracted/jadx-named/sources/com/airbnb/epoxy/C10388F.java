package com.airbnb.epoxy;

import android.view.View;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10469w;
import de.AbstractC18125f;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.airbnb.epoxy.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10388F<U extends AbstractC10469w> {

    /* JADX INFO: renamed from: a */
    public final AbstractC10449r f37976a;

    /* JADX INFO: renamed from: b */
    public final RecyclerView f37977b;

    /* JADX INFO: renamed from: c */
    public final int f37978c;

    /* JADX INFO: renamed from: d */
    public final Class<U> f37979d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f37980e;

    /* JADX INFO: renamed from: com.airbnb.epoxy.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10378C<AbstractC10469w> {

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AbstractC18125f f37981h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC10449r abstractC10449r, Class cls, AbstractC18125f abstractC18125f) {
            super(abstractC10449r, cls);
            this.f37981h = abstractC18125f;
        }

        @Override // com.airbnb.epoxy.AbstractC10378C
        /* JADX INFO: renamed from: A */
        public final void mo14877A() {
            this.f37981h.getClass();
        }

        @Override // com.airbnb.epoxy.AbstractC10378C
        /* JADX INFO: renamed from: B */
        public final void mo14878B() {
            this.f37981h.getClass();
        }

        @Override // com.airbnb.epoxy.AbstractC10378C
        /* JADX INFO: renamed from: C */
        public final void mo14879C(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
            this.f37981h.mo15505Z0(i10, i11, view, abstractC10469w);
        }

        @Override // com.airbnb.epoxy.AbstractC10378C
        /* JADX INFO: renamed from: x */
        public final void mo3718x(AbstractC10469w abstractC10469w, View view) {
            this.f37981h.getClass();
        }

        @Override // com.airbnb.epoxy.AbstractC10378C
        /* JADX INFO: renamed from: y */
        public final boolean mo3719y(AbstractC10469w<?> abstractC10469w) {
            C10388F c10388f = C10388F.this;
            return (c10388f.f37980e.size() == 1 ? this.f37948e.isInstance(abstractC10469w) : c10388f.f37980e.contains(abstractC10469w.getClass())) && this.f37981h.mo15504X0(abstractC10469w);
        }

        @Override // com.airbnb.epoxy.InterfaceC10422g
        /* JADX INFO: renamed from: z */
        public final int mo3720z() {
            return C10388F.this.f37978c;
        }
    }

    public C10388F(AbstractC10449r abstractC10449r, RecyclerView recyclerView, int i10, Class cls, ArrayList arrayList) {
        this.f37976a = abstractC10449r;
        this.f37977b = recyclerView;
        this.f37978c = i10;
        this.f37979d = cls;
        this.f37980e = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final C9447p m14894a(AbstractC18125f abstractC18125f) {
        C9447p c9447p = new C9447p(new a(this.f37976a, this.f37979d, abstractC18125f));
        c9447p.m13752i(this.f37977b);
        return c9447p;
    }
}
