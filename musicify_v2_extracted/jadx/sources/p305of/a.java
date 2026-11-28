package p305of;

import android.content.Context;
import android.graphics.Color;
import com.apple.android.music.R;
import p480xf.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f67417f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f67418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f67419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f67421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f67422e;

    public a(Context context) {
        boolean zB = b.b(R.attr.elevationOverlayEnabled, context, false);
        int iF = F2.a.f(context, R.attr.elevationOverlayColor, 0);
        int iF2 = F2.a.f(context, R.attr.elevationOverlayAccentColor, 0);
        int iF3 = F2.a.f(context, R.attr.colorSurface, 0);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f67418a = zB;
        this.f67419b = iF;
        this.f67420c = iF2;
        this.f67421d = iF3;
        this.f67422e = f10;
    }

    public final int a(float f10, int i10) {
        int i11;
        if (!this.f67418a || p272n2.a.i(i10, 255) != this.f67421d) {
            return i10;
        }
        float f11 = this.f67422e;
        float fMin = (f11 <= 0.0f || f10 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i10);
        int iJ = F2.a.j(fMin, p272n2.a.i(i10, 255), this.f67419b);
        if (fMin > 0.0f && (i11 = this.f67420c) != 0) {
            iJ = p272n2.a.g(p272n2.a.i(i11, f67417f), iJ);
        }
        return p272n2.a.i(iJ, iAlpha);
    }
}
