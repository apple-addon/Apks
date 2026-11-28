package com.google.android.material.carousel;

import J3.C1366x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f54515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<C0633b> f54516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54518d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f54519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f54520b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C0633b f54522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C0633b f54523e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f54521c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f54524f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f54525g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f54526h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f54527i = -1;

        public a(float f10, float f11) {
            this.f54519a = f10;
            this.f54520b = f11;
        }

        public final void a(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f54520b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            b(f10, f11, f12, z10, z11, fAbs, 0.0f, 0.0f);
        }

        public final void b(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return;
            }
            ArrayList arrayList = this.f54521c;
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f54527i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f54527i = arrayList.size();
            }
            C0633b c0633b = new C0633b(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f54522d == null) {
                    this.f54522d = c0633b;
                    this.f54524f = arrayList.size();
                }
                if (this.f54525g != -1 && arrayList.size() - this.f54525g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f54522d.f54531d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f54523e = c0633b;
                this.f54525g = arrayList.size();
            } else {
                if (this.f54522d == null && f12 < this.f54526h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f54523e != null && f12 > this.f54526h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f54526h = f12;
            arrayList.add(c0633b);
        }

        public final void c(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 <= 0 || f12 <= 0.0f) {
                return;
            }
            int i11 = 0;
            while (i11 < i10) {
                a aVar = this;
                float f13 = f11;
                float f14 = f12;
                boolean z11 = z10;
                aVar.a((i11 * f12) + f10, f13, f14, z11, false);
                i11++;
                this = aVar;
                f11 = f13;
                f12 = f14;
                z10 = z11;
            }
        }

        public final b d() {
            if (this.f54522d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList2 = this.f54521c;
                int size = arrayList2.size();
                float f10 = this.f54519a;
                if (i10 >= size) {
                    return new b(f10, arrayList, this.f54524f, this.f54525g);
                }
                C0633b c0633b = (C0633b) arrayList2.get(i10);
                arrayList.add(new C0633b((i10 * f10) + (this.f54522d.f54529b - (this.f54524f * f10)), c0633b.f54529b, c0633b.f54530c, c0633b.f54531d, c0633b.f54532e, c0633b.f54533f, c0633b.f54534g, c0633b.f54535h));
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0633b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f54528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f54529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f54530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f54531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f54532e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f54533f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f54534g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f54535h;

        public C0633b(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f54528a = f10;
            this.f54529b = f11;
            this.f54530c = f12;
            this.f54531d = f13;
            this.f54532e = z10;
            this.f54533f = f14;
            this.f54534g = f15;
            this.f54535h = f16;
        }
    }

    public b(float f10, ArrayList arrayList, int i10, int i11) {
        this.f54515a = f10;
        this.f54516b = Collections.unmodifiableList(arrayList);
        this.f54517c = i10;
        this.f54518d = i11;
    }

    public final C0633b a() {
        return this.f54516b.get(this.f54517c);
    }

    public final C0633b b() {
        return this.f54516b.get(0);
    }

    public final C0633b c() {
        return this.f54516b.get(this.f54518d);
    }

    public final C0633b d() {
        return (C0633b) C1366x.b(1, this.f54516b);
    }
}
