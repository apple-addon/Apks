package com.airbnb.epoxy;

import com.airbnb.epoxy.AbstractC3245w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class C<T extends com.airbnb.epoxy.AbstractC3245w> extends com.airbnb.epoxy.I implements com.airbnb.epoxy.InterfaceC3230g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.epoxy.r f37363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Class<T> f37364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.airbnb.epoxy.J f37365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.airbnb.epoxy.J f37366g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f37367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.C f37368b;

        public a(com.airbnb.epoxy.C r1, androidx.recyclerview.widget.RecyclerView r2) {
                r0 = this;
                r0.<init>()
                r0.f37368b = r1
                r0.f37367a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                com.airbnb.epoxy.C r0 = r2.f37368b
                r0.getClass()
                r0 = 2131362663(0x7f0a0367, float:1.8345113E38)
                r1 = 0
                androidx.recyclerview.widget.RecyclerView r2 = r2.f37367a
                r2.setTag(r0, r1)
                return
        }
    }

    public C(com.airbnb.epoxy.r r1, java.lang.Class<T> r2) {
            r0 = this;
            r0.<init>()
            r0.f37363d = r1
            r0.f37364e = r2
            return
    }

    public void A() {
            r0 = this;
            return
    }

    public void B() {
            r0 = this;
            return
    }

    public void C(int r1, int r2, android.view.View r3, com.airbnb.epoxy.AbstractC3245w r4) {
            r0 = this;
            return
    }

    public void D(int r1, int r2, android.view.View r3, com.airbnb.epoxy.AbstractC3245w r4) {
            r0 = this;
            return
    }

    public void E(T r1, android.view.View r2, float r3, android.graphics.Canvas r4) {
            r0 = this;
            return
    }

    public void F() {
            r0 = this;
            return
    }

    public void G(T r1, android.view.View r2, int r3) {
            r0 = this;
            return
    }

    @Override // com.airbnb.epoxy.I
    public final void u(androidx.recyclerview.widget.RecyclerView r3, com.airbnb.epoxy.J r4) {
            r2 = this;
            super.u(r3, r4)
            r4.s()
            com.airbnb.epoxy.w r0 = r4.f37401u
            android.view.View r4 = r4.f33215a
            r2.x(r0, r4)
            com.airbnb.epoxy.C$a r4 = new com.airbnb.epoxy.C$a
            r4.<init>(r2, r3)
            r0 = 300(0x12c, double:1.48E-321)
            r3.postDelayed(r4, r0)
            return
    }

    @Override // com.airbnb.epoxy.I
    public final void w(android.graphics.Canvas r1, androidx.recyclerview.widget.RecyclerView r2, com.airbnb.epoxy.J r3, float r4, float r5, int r6, boolean r7) {
            r0 = this;
            super.w(r1, r2, r3, r4, r5, r6, r7)
            r3.s()     // Catch: java.lang.IllegalStateException -> L52
            com.airbnb.epoxy.w r2 = r3.f37401u     // Catch: java.lang.IllegalStateException -> L52
            boolean r6 = r0.y(r2)
            if (r6 == 0) goto L3a
            float r6 = java.lang.Math.abs(r4)
            float r7 = java.lang.Math.abs(r5)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            android.view.View r3 = r3.f33215a
            if (r6 <= 0) goto L23
            int r5 = r3.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            goto L2a
        L23:
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r4 = r5 / r4
        L2a:
            r5 = 1065353216(0x3f800000, float:1.0)
            float r4 = java.lang.Math.min(r5, r4)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = java.lang.Math.max(r5, r4)
            r0.E(r2, r3, r4, r1)
            return
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "A model was selected that is not a valid target: "
            r1.<init>(r3)
            java.lang.Class r2 = r2.getClass()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L52:
            return
    }

    public abstract void x(T r1, android.view.View r2);

    public abstract boolean y(com.airbnb.epoxy.AbstractC3245w<?> r1);
}
