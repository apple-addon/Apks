package p196J4;

import android.net.Uri;
import android.os.Trace;
import android.view.MotionEvent;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.apple.android.music.player.fragment.ViewOnClickListenerC13765Z;
import com.apple.android.music.player.fragment.ViewOnClickListenerC13765Z.a;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1175B;
import p336Q0.C4716d;
import p336Q0.EnumC4717e;
import p336Q0.ViewOnAttachStateChangeListenerC4713a;
import p808p1.C21423X0;

/* JADX INFO: renamed from: J4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2680c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8543a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8544b;

    public /* synthetic */ RunnableC2680c(Object obj, int i10) {
        this.f8543a = i10;
        this.f8544b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        int i10 = 0;
        boolean z11 = true;
        Object obj = this.f8544b;
        switch (this.f8543a) {
            case 0:
                Uri uri = C2686d.f8561g;
                ((C2686d) obj).m4320a();
                return;
            case 1:
                C2754o1 c2754o1 = (C2754o1) obj;
                if (c2754o1.f8957k || c2754o1.f8955i.f10772a.f10785e.m5050a() != null) {
                    return;
                }
                c2754o1.m4537s0();
                return;
            case 2:
                ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a = (ViewOnAttachStateChangeListenerC4713a) obj;
                boolean zM6992e = viewOnAttachStateChangeListenerC4713a.m6992e();
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = viewOnAttachStateChangeListenerC4713a.f15780a;
                if (zM6992e) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        viewTreeObserverOnGlobalLayoutListenerC8824a.m11485x(true);
                        C1175B<C21423X0> c1175b = viewOnAttachStateChangeListenerC4713a.f15791x;
                        int[] iArr = c1175b.f3650b;
                        long[] jArr = c1175b.f3649a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i11 = 0;
                            while (true) {
                                long j10 = jArr[i11];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                                    int i13 = i10;
                                    while (i13 < i12) {
                                        if ((255 & j10) < 128) {
                                            int i14 = iArr[(i11 << 3) + i13];
                                            if (!viewOnAttachStateChangeListenerC4713a.m6991d().m2117a(i14)) {
                                                viewOnAttachStateChangeListenerC4713a.f15783d.add(new C4716d(i14, viewOnAttachStateChangeListenerC4713a.f15790l, EnumC4717e.VIEW_DISAPPEAR, null));
                                                viewOnAttachStateChangeListenerC4713a.f15787h.mo6950e(Unit.f64582a);
                                            }
                                        }
                                        j10 >>= 8;
                                        i13++;
                                        z11 = z11;
                                    }
                                    z10 = z11;
                                    if (i12 == 8) {
                                    }
                                } else {
                                    z10 = z11;
                                }
                                if (i11 != length) {
                                    i11++;
                                    z11 = z10;
                                    i10 = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            viewOnAttachStateChangeListenerC4713a.m6994g(viewTreeObserverOnGlobalLayoutListenerC8824a.getSemanticsOwner().m30456a(), viewOnAttachStateChangeListenerC4713a.f15792y);
                            Unit unit = Unit.f64582a;
                            Trace.endSection();
                            viewOnAttachStateChangeListenerC4713a.m6989b(viewOnAttachStateChangeListenerC4713a.m6991d());
                            viewOnAttachStateChangeListenerC4713a.m6997k();
                            viewOnAttachStateChangeListenerC4713a.f15778H = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                return;
            case 3:
                ViewOnClickListenerC13765Z viewOnClickListenerC13765Z = (ViewOnClickListenerC13765Z) obj;
                viewOnClickListenerC13765Z.f47996a.f47838l1.setOnDismissListener(viewOnClickListenerC13765Z.new a());
                return;
            default:
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a2 = (ViewTreeObserverOnGlobalLayoutListenerC8824a) obj;
                viewTreeObserverOnGlobalLayoutListenerC8824a2.f30484d1 = false;
                MotionEvent motionEvent = viewTreeObserverOnGlobalLayoutListenerC8824a2.f30467V0;
                C19981l.m26522d(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                viewTreeObserverOnGlobalLayoutListenerC8824a2.m11469N(motionEvent);
                return;
        }
    }
}
