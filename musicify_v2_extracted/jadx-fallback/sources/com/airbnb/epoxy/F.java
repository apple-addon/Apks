package com.airbnb.epoxy;

import com.airbnb.epoxy.AbstractC3245w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F<U extends com.airbnb.epoxy.AbstractC3245w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.r f37390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView f37391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Class<U> f37393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f37394e;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.airbnb.epoxy.C<com.airbnb.epoxy.AbstractC3245w> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p082de.AbstractC4927f f37395h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.F f37396j;

        public a(com.airbnb.epoxy.F r1, com.airbnb.epoxy.r r2, java.lang.Class r3, p082de.AbstractC4927f r4) {
                r0 = this;
                r0.f37396j = r1
                r0.f37395h = r4
                r0.<init>(r2, r3)
                return
        }

        @Override // com.airbnb.epoxy.C
        public final void A() {
                r0 = this;
                de.f r0 = r0.f37395h
                r0.getClass()
                return
        }

        @Override // com.airbnb.epoxy.C
        public final void B() {
                r0 = this;
                de.f r0 = r0.f37395h
                r0.getClass()
                return
        }

        @Override // com.airbnb.epoxy.C
        public final void C(int r1, int r2, android.view.View r3, com.airbnb.epoxy.AbstractC3245w r4) {
                r0 = this;
                de.f r0 = r0.f37395h
                r0.Z0(r1, r2, r3, r4)
                return
        }

        @Override // com.airbnb.epoxy.C
        public final void x(com.airbnb.epoxy.AbstractC3245w r1, android.view.View r2) {
                r0 = this;
                de.f r0 = r0.f37395h
                r0.getClass()
                return
        }

        @Override // com.airbnb.epoxy.C
        public final boolean y(com.airbnb.epoxy.AbstractC3245w<?> r4) {
                r3 = this;
                com.airbnb.epoxy.F r0 = r3.f37396j
                java.util.ArrayList r1 = r0.f37394e
                int r1 = r1.size()
                r2 = 1
                if (r1 != r2) goto L12
                java.lang.Class<T extends com.airbnb.epoxy.w> r0 = r3.f37364e
                boolean r0 = r0.isInstance(r4)
                goto L1c
            L12:
                java.util.ArrayList r0 = r0.f37394e
                java.lang.Class r1 = r4.getClass()
                boolean r0 = r0.contains(r1)
            L1c:
                if (r0 == 0) goto L27
                de.f r3 = r3.f37395h
                boolean r3 = r3.X0(r4)
                if (r3 == 0) goto L27
                return r2
            L27:
                r3 = 0
                return r3
        }

        @Override // com.airbnb.epoxy.InterfaceC3230g
        public final int z() {
                r0 = this;
                com.airbnb.epoxy.F r0 = r0.f37396j
                int r0 = r0.f37392c
                return r0
        }
    }

    public F(com.airbnb.epoxy.r r1, androidx.recyclerview.widget.RecyclerView r2, int r3, java.lang.Class r4, java.util.ArrayList r5) {
            r0 = this;
            r0.<init>()
            r0.f37390a = r1
            r0.f37391b = r2
            r0.f37392c = r3
            r0.f37393d = r4
            r0.f37394e = r5
            return
    }

    public final androidx.recyclerview.widget.p a(p082de.AbstractC4927f r5) {
            r4 = this;
            androidx.recyclerview.widget.p r0 = new androidx.recyclerview.widget.p
            com.airbnb.epoxy.F$a r1 = new com.airbnb.epoxy.F$a
            com.airbnb.epoxy.r r2 = r4.f37390a
            java.lang.Class<U extends com.airbnb.epoxy.w> r3 = r4.f37393d
            r1.<init>(r4, r2, r3, r5)
            r0.<init>(r1)
            androidx.recyclerview.widget.RecyclerView r4 = r4.f37391b
            r0.i(r4)
            return r0
    }
}
