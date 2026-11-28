package p322pc;

import O1.f;
import O1.h;
import X2.j;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import p020ai.n;
import p302oc.b;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68350b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68351a;

        static {
            int[] iArr = new int[F.values().length];
            try {
                iArr[F.Row.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[F.RowNoText.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[F.RowSmaller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[F.RowSmallerNoText.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[F.RowSmallest.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[F.ScrollingGrid.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[F.ScrollingGridSmaller.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[F.ScrollingList.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f68351a = iArr;
        }
    }

    public D(String str, ArrayList arrayList) {
        this.f68349a = str;
        this.f68350b = arrayList;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        F f10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else if (this.f68349a == null) {
            F.Companion.getClass();
            interfaceC6988n2.P(1750971603);
            long j10 = ((h) interfaceC6988n2.y(j.f25516a)).f14399a;
            if (f.a(h.c(j10), F.minWidthRow) >= 0 && f.a(h.b(j10), F.minHeightRow) >= 0) {
                f10 = f.a(h.b(j10), F.minHeightRowWithText) >= 0 ? F.Row : F.RowNoText;
            } else if (f.a(h.c(j10), F.minWidthRowSmaller) >= 0 && f.a(h.b(j10), F.minHeightRowSmaller) >= 0) {
                f10 = f.a(h.b(j10), F.minHeightRowSmallerWithText) >= 0 ? F.RowSmaller : F.RowSmallerNoText;
            } else if (f.a(h.c(j10), F.minWidthGrid) >= 0 && f.a(h.b(j10), F.minHeightGrid) >= 0) {
                f10 = F.ScrollingGrid;
            } else if (f.a(h.c(j10), F.minWidthGridSmaller) < 0 || f.a(h.b(j10), F.minHeightSmaller) < 0) {
                f10 = (f.a(h.c(j10), F.minWidthRowSmallest) < 0 || f.a(h.b(j10), F.minHeightRowSmallest) < 0) ? F.ScrollingList : F.RowSmallest;
            } else {
                f10 = F.ScrollingGridSmaller;
            }
            interfaceC6988n2.J();
            ArrayList arrayList = this.f68350b;
            int iMin = Math.min(arrayList != null ? arrayList.size() : 6, 6);
            if (iMin < 1) {
                iMin = 1;
            }
            switch (a.f68351a[f10.ordinal()]) {
                case 1:
                    interfaceC6988n2.P(143873449);
                    E.b(arrayList, b.f67307C, true, Integer.valueOf(iMin), interfaceC6988n2, BR.textColorOverride, 0);
                    interfaceC6988n2.J();
                    break;
                case 2:
                    interfaceC6988n2.P(143878570);
                    E.b(arrayList, b.f67307C, false, Integer.valueOf(iMin), interfaceC6988n2, BR.textColorOverride, 0);
                    interfaceC6988n2.J();
                    break;
                case 3:
                    interfaceC6988n2.P(143883758);
                    E.b(arrayList, b.f67308D, true, Integer.valueOf(iMin), interfaceC6988n2, BR.textColorOverride, 0);
                    interfaceC6988n2.J();
                    break;
                case 4:
                    interfaceC6988n2.P(143889263);
                    E.b(arrayList, b.f67308D, false, Integer.valueOf(iMin), interfaceC6988n2, BR.textColorOverride, 0);
                    interfaceC6988n2.J();
                    break;
                case 5:
                    interfaceC6988n2.P(143894636);
                    E.b(arrayList, b.f67355z, false, Integer.valueOf(iMin), interfaceC6988n2, BR.textColorOverride, 0);
                    interfaceC6988n2.J();
                    break;
                case 6:
                    interfaceC6988n2.P(143902204);
                    E.b(arrayList, b.f67307C, true, null, interfaceC6988n2, BR.textColorOverride, 8);
                    interfaceC6988n2.J();
                    break;
                case 7:
                    interfaceC6988n2.P(143907265);
                    E.b(arrayList, b.f67308D, true, null, interfaceC6988n2, BR.textColorOverride, 8);
                    interfaceC6988n2.J();
                    break;
                case 8:
                    interfaceC6988n2.P(143912223);
                    E.c(arrayList, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                    break;
                default:
                    interfaceC6988n2.P(143869829);
                    interfaceC6988n2.J();
                    throw new n();
            }
        }
        return Unit.f62964a;
    }
}
