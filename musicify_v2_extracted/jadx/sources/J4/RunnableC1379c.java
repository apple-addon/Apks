package J4;

import android.net.Uri;
import android.os.Trace;
import android.view.MotionEvent;
import com.apple.android.music.player.fragment.Z.a;
import kotlin.Unit;

/* JADX INFO: renamed from: J4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1379c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8449b;

    public /* synthetic */ RunnableC1379c(Object obj, int i10) {
        this.f8448a = i10;
        this.f8449b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        int i10 = 0;
        boolean z11 = true;
        Object obj = this.f8449b;
        switch (this.f8448a) {
            case 0:
                Uri uri = C1384d.f8466g;
                ((C1384d) obj).a();
                return;
            case 1:
                C1441o1 c1441o1 = (C1441o1) obj;
                if (c1441o1.f8852k || c1441o1.f8850i.f10650a.f10663e.a() != null) {
                    return;
                }
                c1441o1.s0();
                return;
            case 2:
                Q0.a aVar = (Q0.a) obj;
                boolean zE = aVar.e();
                androidx.compose.ui.platform.a aVar2 = aVar.f15586a;
                if (zE) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        aVar2.x(true);
                        F.B<p312p1.X0> b10 = aVar.f15596x;
                        int[] iArr = b10.f3640b;
                        long[] jArr = b10.f3639a;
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
                                            if (!aVar.d().a(i14)) {
                                                aVar.f15589d.add(new Q0.d(i14, aVar.l, Q0.e.VIEW_DISAPPEAR, null));
                                                aVar.f15593h.e(Unit.f62964a);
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
                            aVar.g(aVar2.getSemanticsOwner().a(), aVar.f15597y);
                            Unit unit = Unit.f62964a;
                            Trace.endSection();
                            aVar.b(aVar.d());
                            aVar.k();
                            aVar.f15584H = false;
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
                com.apple.android.music.player.fragment.Z z12 = (com.apple.android.music.player.fragment.Z) obj;
                z12.f46724a.f46567l1.setOnDismissListener(z12.new a());
                return;
            default:
                androidx.compose.ui.platform.a aVar3 = (androidx.compose.ui.platform.a) obj;
                aVar3.f30046d1 = false;
                MotionEvent motionEvent = aVar3.f30029V0;
                kotlin.jvm.internal.l.d(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                aVar3.N(motionEvent);
                return;
        }
    }
}
