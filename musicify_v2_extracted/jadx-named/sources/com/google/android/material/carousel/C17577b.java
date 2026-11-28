package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p195J3.C2533x;

/* JADX INFO: renamed from: com.google.android.material.carousel.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17577b {

    /* JADX INFO: renamed from: a */
    public final float f55969a;

    /* JADX INFO: renamed from: b */
    public final List<b> f55970b;

    /* JADX INFO: renamed from: c */
    public final int f55971c;

    /* JADX INFO: renamed from: d */
    public final int f55972d;

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final float f55973a;

        /* JADX INFO: renamed from: b */
        public final float f55974b;

        /* JADX INFO: renamed from: d */
        public b f55976d;

        /* JADX INFO: renamed from: e */
        public b f55977e;

        /* JADX INFO: renamed from: c */
        public final ArrayList f55975c = new ArrayList();

        /* JADX INFO: renamed from: f */
        public int f55978f = -1;

        /* JADX INFO: renamed from: g */
        public int f55979g = -1;

        /* JADX INFO: renamed from: h */
        public float f55980h = 0.0f;

        /* JADX INFO: renamed from: i */
        public int f55981i = -1;

        public a(float f10, float f11) {
            this.f55973a = f10;
            this.f55974b = f11;
        }

        /* JADX INFO: renamed from: a */
        public final void m22304a(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f55974b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            m22305b(f10, f11, f12, z10, z11, fAbs, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: b */
        public final void m22305b(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return;
            }
            ArrayList arrayList = this.f55975c;
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f55981i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f55981i = arrayList.size();
            }
            b bVar = new b(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f55976d == null) {
                    this.f55976d = bVar;
                    this.f55978f = arrayList.size();
                }
                if (this.f55979g != -1 && arrayList.size() - this.f55979g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f55976d.f55985d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f55977e = bVar;
                this.f55979g = arrayList.size();
            } else {
                if (this.f55976d == null && f12 < this.f55980h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f55977e != null && f12 > this.f55980h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f55980h = f12;
            arrayList.add(bVar);
        }

        /* JADX INFO: renamed from: c */
        public final void m22306c(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 <= 0 || f12 <= 0.0f) {
                return;
            }
            int i11 = 0;
            while (i11 < i10) {
                a aVar = this;
                float f13 = f11;
                float f14 = f12;
                boolean z11 = z10;
                aVar.m22304a((i11 * f12) + f10, f13, f14, z11, false);
                i11++;
                this = aVar;
                f11 = f13;
                f12 = f14;
                z10 = z11;
            }
        }

        /* JADX INFO: renamed from: d */
        public final C17577b m22307d() {
            if (this.f55976d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList2 = this.f55975c;
                int size = arrayList2.size();
                float f10 = this.f55973a;
                if (i10 >= size) {
                    return new C17577b(f10, arrayList, this.f55978f, this.f55979g);
                }
                b bVar = (b) arrayList2.get(i10);
                arrayList.add(new b((i10 * f10) + (this.f55976d.f55983b - (this.f55978f * f10)), bVar.f55983b, bVar.f55984c, bVar.f55985d, bVar.f55986e, bVar.f55987f, bVar.f55988g, bVar.f55989h));
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final float f55982a;

        /* JADX INFO: renamed from: b */
        public final float f55983b;

        /* JADX INFO: renamed from: c */
        public final float f55984c;

        /* JADX INFO: renamed from: d */
        public final float f55985d;

        /* JADX INFO: renamed from: e */
        public final boolean f55986e;

        /* JADX INFO: renamed from: f */
        public final float f55987f;

        /* JADX INFO: renamed from: g */
        public final float f55988g;

        /* JADX INFO: renamed from: h */
        public final float f55989h;

        public b(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f55982a = f10;
            this.f55983b = f11;
            this.f55984c = f12;
            this.f55985d = f13;
            this.f55986e = z10;
            this.f55987f = f14;
            this.f55988g = f15;
            this.f55989h = f16;
        }
    }

    public C17577b(float f10, ArrayList arrayList, int i10, int i11) {
        this.f55969a = f10;
        this.f55970b = Collections.unmodifiableList(arrayList);
        this.f55971c = i10;
        this.f55972d = i11;
    }

    /* JADX INFO: renamed from: a */
    public final b m22300a() {
        return this.f55970b.get(this.f55971c);
    }

    /* JADX INFO: renamed from: b */
    public final b m22301b() {
        return this.f55970b.get(0);
    }

    /* JADX INFO: renamed from: c */
    public final b m22302c() {
        return this.f55970b.get(this.f55972d);
    }

    /* JADX INFO: renamed from: d */
    public final b m22303d() {
        return (b) C2533x.m4042b(1, this.f55970b);
    }
}
