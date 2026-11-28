package Af;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f475i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f476j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f477k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f484g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f485h;

    public a() {
        Paint paint = new Paint();
        this.f485h = paint;
        this.f478a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f479b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f480c = new Paint(paint2);
    }

    public final void a(int i10) {
        this.f481d = p272n2.a.i(i10, 68);
        this.f482e = p272n2.a.i(i10, 20);
        this.f483f = p272n2.a.i(i10, 0);
        this.f478a.setColor(this.f481d);
    }
}
