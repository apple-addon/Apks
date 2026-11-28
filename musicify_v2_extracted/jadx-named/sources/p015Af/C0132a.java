package p015Af;

import android.graphics.Paint;
import android.graphics.Path;
import p771n2.C20727a;

/* JADX INFO: renamed from: Af.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0132a {

    /* JADX INFO: renamed from: i */
    public static final int[] f446i = new int[3];

    /* JADX INFO: renamed from: j */
    public static final float[] f447j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    public static final int[] f448k = new int[4];

    /* JADX INFO: renamed from: l */
    public static final float[] f449l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final Paint f450a;

    /* JADX INFO: renamed from: b */
    public final Paint f451b;

    /* JADX INFO: renamed from: c */
    public final Paint f452c;

    /* JADX INFO: renamed from: d */
    public int f453d;

    /* JADX INFO: renamed from: e */
    public int f454e;

    /* JADX INFO: renamed from: f */
    public int f455f;

    /* JADX INFO: renamed from: g */
    public final Path f456g = new Path();

    /* JADX INFO: renamed from: h */
    public final Paint f457h;

    public C0132a() {
        Paint paint = new Paint();
        this.f457h = paint;
        this.f450a = new Paint();
        m306a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f451b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f452c = new Paint(paint2);
    }

    /* JADX INFO: renamed from: a */
    public final void m306a(int i10) {
        this.f453d = C20727a.m27293i(i10, 68);
        this.f454e = C20727a.m27293i(i10, 20);
        this.f455f = C20727a.m27293i(i10, 0);
        this.f450a.setColor(this.f453d);
    }
}
