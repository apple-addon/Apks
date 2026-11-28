package com.airbnb.epoxy;

import android.graphics.Rect;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f37405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f37413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f37414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f37415k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f37416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f37417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f37418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f37419p;

    public K(Integer num) {
        this.f37405a = new Rect();
        this.f37406b = -1;
        this.f37416m = 8;
        if (num != null) {
            int iIntValue = num.intValue();
            this.f37414j = false;
            this.f37415k = false;
            this.l = false;
            this.f37406b = iIntValue;
            this.f37417n = null;
            this.f37418o = null;
            this.f37419p = null;
        }
    }

    public K() {
        this(null);
    }
}
