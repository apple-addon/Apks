package p817pc;

import ai.C8537n;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Unit;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7607j;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21573D implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70038a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f70039b;

    /* JADX INFO: renamed from: pc.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70040a;

        static {
            int[] iArr = new int[EnumC21575F.values().length];
            try {
                iArr[EnumC21575F.Row.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21575F.RowNoText.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC21575F.RowSmaller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC21575F.RowSmallerNoText.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC21575F.RowSmallest.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC21575F.ScrollingGrid.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC21575F.ScrollingGridSmaller.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC21575F.ScrollingList.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f70040a = iArr;
        }
    }

    public C21573D(String str, ArrayList arrayList) {
        this.f70038a = str;
        this.f70039b = arrayList;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        EnumC21575F enumC21575F;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else if (this.f70038a == null) {
            EnumC21575F.Companion.getClass();
            interfaceC25604n2.mo31810P(1750971603);
            long j10 = ((C4294h) interfaceC25604n2.mo31835y(C7607j.f25861a)).f14582a;
            if (C4292f.m6471a(C4294h.m6477c(j10), EnumC21575F.minWidthRow) >= 0 && C4292f.m6471a(C4294h.m6476b(j10), EnumC21575F.minHeightRow) >= 0) {
                enumC21575F = C4292f.m6471a(C4294h.m6476b(j10), EnumC21575F.minHeightRowWithText) >= 0 ? EnumC21575F.Row : EnumC21575F.RowNoText;
            } else if (C4292f.m6471a(C4294h.m6477c(j10), EnumC21575F.minWidthRowSmaller) >= 0 && C4292f.m6471a(C4294h.m6476b(j10), EnumC21575F.minHeightRowSmaller) >= 0) {
                enumC21575F = C4292f.m6471a(C4294h.m6476b(j10), EnumC21575F.minHeightRowSmallerWithText) >= 0 ? EnumC21575F.RowSmaller : EnumC21575F.RowSmallerNoText;
            } else if (C4292f.m6471a(C4294h.m6477c(j10), EnumC21575F.minWidthGrid) >= 0 && C4292f.m6471a(C4294h.m6476b(j10), EnumC21575F.minHeightGrid) >= 0) {
                enumC21575F = EnumC21575F.ScrollingGrid;
            } else if (C4292f.m6471a(C4294h.m6477c(j10), EnumC21575F.minWidthGridSmaller) < 0 || C4292f.m6471a(C4294h.m6476b(j10), EnumC21575F.minHeightSmaller) < 0) {
                enumC21575F = (C4292f.m6471a(C4294h.m6477c(j10), EnumC21575F.minWidthRowSmallest) < 0 || C4292f.m6471a(C4294h.m6476b(j10), EnumC21575F.minHeightRowSmallest) < 0) ? EnumC21575F.ScrollingList : EnumC21575F.RowSmallest;
            } else {
                enumC21575F = EnumC21575F.ScrollingGridSmaller;
            }
            interfaceC25604n2.mo31804J();
            ArrayList arrayList = this.f70039b;
            int iMin = Math.min(arrayList != null ? arrayList.size() : 6, 6);
            if (iMin < 1) {
                iMin = 1;
            }
            switch (a.f70040a[enumC21575F.ordinal()]) {
                case 1:
                    interfaceC25604n2.mo31810P(143873449);
                    C21574E.m28267b(arrayList, C21181b.f68982C, true, Integer.valueOf(iMin), interfaceC25604n2, C13449BR.textColorOverride, 0);
                    interfaceC25604n2.mo31804J();
                    break;
                case 2:
                    interfaceC25604n2.mo31810P(143878570);
                    C21574E.m28267b(arrayList, C21181b.f68982C, false, Integer.valueOf(iMin), interfaceC25604n2, C13449BR.textColorOverride, 0);
                    interfaceC25604n2.mo31804J();
                    break;
                case 3:
                    interfaceC25604n2.mo31810P(143883758);
                    C21574E.m28267b(arrayList, C21181b.f68983D, true, Integer.valueOf(iMin), interfaceC25604n2, C13449BR.textColorOverride, 0);
                    interfaceC25604n2.mo31804J();
                    break;
                case 4:
                    interfaceC25604n2.mo31810P(143889263);
                    C21574E.m28267b(arrayList, C21181b.f68983D, false, Integer.valueOf(iMin), interfaceC25604n2, C13449BR.textColorOverride, 0);
                    interfaceC25604n2.mo31804J();
                    break;
                case 5:
                    interfaceC25604n2.mo31810P(143894636);
                    C21574E.m28267b(arrayList, C21181b.f69032z, false, Integer.valueOf(iMin), interfaceC25604n2, C13449BR.textColorOverride, 0);
                    interfaceC25604n2.mo31804J();
                    break;
                case 6:
                    interfaceC25604n2.mo31810P(143902204);
                    C21574E.m28267b(arrayList, C21181b.f68982C, true, null, interfaceC25604n2, C13449BR.textColorOverride, 8);
                    interfaceC25604n2.mo31804J();
                    break;
                case 7:
                    interfaceC25604n2.mo31810P(143907265);
                    C21574E.m28267b(arrayList, C21181b.f68983D, true, null, interfaceC25604n2, C13449BR.textColorOverride, 8);
                    interfaceC25604n2.mo31804J();
                    break;
                case 8:
                    interfaceC25604n2.mo31810P(143912223);
                    C21574E.m28268c(arrayList, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                    break;
                default:
                    interfaceC25604n2.mo31810P(143869829);
                    interfaceC25604n2.mo31804J();
                    throw new C8537n();
            }
        }
        return Unit.f64582a;
    }
}
