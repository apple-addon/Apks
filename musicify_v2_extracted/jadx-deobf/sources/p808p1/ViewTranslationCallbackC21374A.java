package p808p1;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.jvm.internal.C19981l;
import p108F.AbstractC1216k;
import p336Q0.ViewOnAttachStateChangeListenerC4713a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p921w1.C24242A;
import p921w1.C24245D;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.C24277r;

/* JADX INFO: renamed from: p1.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTranslationCallbackC21374A implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a */
    public static final ViewTranslationCallbackC21374A f69429a = new ViewTranslationCallbackC21374A();

    public final boolean onClearTranslation(View view) {
        C24260a c24260a;
        InterfaceC21222a interfaceC21222a;
        C19981l.m26523e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC4713a contentCaptureManager$ui = ((ViewTreeObserverOnGlobalLayoutListenerC8824a) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f15785f = ViewOnAttachStateChangeListenerC4713a.a.SHOW_ORIGINAL;
        AbstractC1216k<C24242A> abstractC1216kM6991d = contentCaptureManager$ui.m6991d();
        Object[] objArr = abstractC1216kM6991d.f3651c;
        long[] jArr = abstractC1216kM6991d.f3649a;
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
                        C24276q c24276q = ((C24242A) objArr[(i10 << 3) + i12]).f81866a.f82016d;
                        if (C24277r.m30491a(c24276q, C24245D.f81876D) != null && (c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81991n)) != null && (interfaceC21222a = (InterfaceC21222a) c24260a.f81953b) != null) {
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
        C24260a c24260a;
        InterfaceC21233l interfaceC21233l;
        C19981l.m26523e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC4713a contentCaptureManager$ui = ((ViewTreeObserverOnGlobalLayoutListenerC8824a) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f15785f = ViewOnAttachStateChangeListenerC4713a.a.SHOW_ORIGINAL;
        AbstractC1216k<C24242A> abstractC1216kM6991d = contentCaptureManager$ui.m6991d();
        Object[] objArr = abstractC1216kM6991d.f3651c;
        long[] jArr = abstractC1216kM6991d.f3649a;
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
                        C24276q c24276q = ((C24242A) objArr[(i10 << 3) + i12]).f81866a.f82016d;
                        if (C19981l.m26521c(C24277r.m30491a(c24276q, C24245D.f81876D), Boolean.TRUE) && (c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81990m)) != null && (interfaceC21233l = (InterfaceC21233l) c24260a.f81953b) != null) {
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
        C24260a c24260a;
        InterfaceC21233l interfaceC21233l;
        C19981l.m26523e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC4713a contentCaptureManager$ui = ((ViewTreeObserverOnGlobalLayoutListenerC8824a) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f15785f = ViewOnAttachStateChangeListenerC4713a.a.SHOW_TRANSLATED;
        AbstractC1216k<C24242A> abstractC1216kM6991d = contentCaptureManager$ui.m6991d();
        Object[] objArr = abstractC1216kM6991d.f3651c;
        long[] jArr = abstractC1216kM6991d.f3649a;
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
                        C24276q c24276q = ((C24242A) objArr[(i10 << 3) + i12]).f81866a.f82016d;
                        if (C19981l.m26521c(C24277r.m30491a(c24276q, C24245D.f81876D), Boolean.FALSE) && (c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81990m)) != null && (interfaceC21233l = (InterfaceC21233l) c24260a.f81953b) != null) {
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
