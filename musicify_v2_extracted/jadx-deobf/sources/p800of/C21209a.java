package p800of;

import android.content.Context;
import android.graphics.Color;
import com.apple.android.music.R;
import p111F2.C1236a;
import p771n2.C20727a;
import p956xf.C25115b;

/* JADX INFO: renamed from: of.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21209a {

    /* JADX INFO: renamed from: f */
    public static final int f69095f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    public final boolean f69096a;

    /* JADX INFO: renamed from: b */
    public final int f69097b;

    /* JADX INFO: renamed from: c */
    public final int f69098c;

    /* JADX INFO: renamed from: d */
    public final int f69099d;

    /* JADX INFO: renamed from: e */
    public final float f69100e;

    public C21209a(Context context) {
        boolean zM31230b = C25115b.m31230b(R.attr.elevationOverlayEnabled, context, false);
        int iM2154f = C1236a.m2154f(context, R.attr.elevationOverlayColor, 0);
        int iM2154f2 = C1236a.m2154f(context, R.attr.elevationOverlayAccentColor, 0);
        int iM2154f3 = C1236a.m2154f(context, R.attr.colorSurface, 0);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f69096a = zM31230b;
        this.f69097b = iM2154f;
        this.f69098c = iM2154f2;
        this.f69099d = iM2154f3;
        this.f69100e = f10;
    }

    /* JADX INFO: renamed from: a */
    public final int m28009a(float f10, int i10) {
        int i11;
        if (!this.f69096a || C20727a.m27293i(i10, 255) != this.f69099d) {
            return i10;
        }
        float f11 = this.f69100e;
        float fMin = (f11 <= 0.0f || f10 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i10);
        int iM2158j = C1236a.m2158j(fMin, C20727a.m27293i(i10, 255), this.f69097b);
        if (fMin > 0.0f && (i11 = this.f69098c) != 0) {
            iM2158j = C20727a.m27291g(C20727a.m27293i(i11, f69095f), iM2158j);
        }
        return C20727a.m27293i(iM2158j, iAlpha);
    }
}
