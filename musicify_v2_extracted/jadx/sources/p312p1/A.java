package p312p1;

import F.AbstractC1103k;
import android.view.View;
import android.view.translation.ViewTranslationCallback;
import kotlin.jvm.internal.l;
import p308oi.a;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.D;
import p447w1.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f67746a = new A();

    public final boolean onClearTranslation(View view) {
        C6546a c6546a;
        a aVar;
        l.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        Q0.a contentCaptureManager$ui = ((androidx.compose.ui.platform.a) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f15591f = Q0.a.EnumC0163a.SHOW_ORIGINAL;
        AbstractC1103k<p447w1.A> abstractC1103kD = contentCaptureManager$ui.d();
        Object[] objArr = abstractC1103kD.f3641c;
        long[] jArr = abstractC1103kD.f3639a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C6562q c6562q = ((p447w1.A) objArr[(i10 << 3) + i12]).f80043a.f80189d;
                        if (r.a(c6562q, D.f80053D) != null && (c6546a = (C6546a) r.a(c6562q, C6561p.f80165n)) != null && (aVar = (a) c6546a.f80128b) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }

    public final boolean onHideTranslation(View view) {
        C6546a c6546a;
        p308oi.l lVar;
        l.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        Q0.a contentCaptureManager$ui = ((androidx.compose.ui.platform.a) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f15591f = Q0.a.EnumC0163a.SHOW_ORIGINAL;
        AbstractC1103k<p447w1.A> abstractC1103kD = contentCaptureManager$ui.d();
        Object[] objArr = abstractC1103kD.f3641c;
        long[] jArr = abstractC1103kD.f3639a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C6562q c6562q = ((p447w1.A) objArr[(i10 << 3) + i12]).f80043a.f80189d;
                        if (l.c(r.a(c6562q, D.f80053D), Boolean.TRUE) && (c6546a = (C6546a) r.a(c6562q, C6561p.f80164m)) != null && (lVar = (p308oi.l) c6546a.f80128b) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }

    public final boolean onShowTranslation(View view) {
        C6546a c6546a;
        p308oi.l lVar;
        l.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        Q0.a contentCaptureManager$ui = ((androidx.compose.ui.platform.a) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f15591f = Q0.a.EnumC0163a.SHOW_TRANSLATED;
        AbstractC1103k<p447w1.A> abstractC1103kD = contentCaptureManager$ui.d();
        Object[] objArr = abstractC1103kD.f3641c;
        long[] jArr = abstractC1103kD.f3639a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C6562q c6562q = ((p447w1.A) objArr[(i10 << 3) + i12]).f80043a.f80189d;
                        if (l.c(r.a(c6562q, D.f80053D), Boolean.FALSE) && (c6546a = (C6546a) r.a(c6562q, C6561p.f80164m)) != null && (lVar = (p308oi.l) c6546a.f80128b) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }
}
