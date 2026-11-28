package com.apple.android.music.ui.modal;

import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4087a0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50842b;

    public /* synthetic */ C4087a0(C4091c0 c4091c0, int i10) {
        this.f50841a = 0;
        this.f50842b = c4091c0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[LOOP:0: B:9:0x0024->B:23:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0098 A[SYNTHETIC] */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50841a) {
            case 0:
                ((Integer) obj2).getClass();
                C4089b0.b((C4091c0) this.f50842b, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 1:
                return UIKitNavigationBarKt.NavigationBarContent_ikp_DcA$lambda$10$lambda$9$lambda$8$lambda$7((AnimationSpec) this.f50842b, (Pair) obj, (Pair) obj2);
            default:
                Set set = (Set) obj;
                if (set instanceof B0.e) {
                    F.X<T> x10 = ((B0.e) set).f764a;
                    Object[] objArr = x10.f3555b;
                    long[] jArr = x10.f3554a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                int i12 = 0;
                                while (true) {
                                    if (i12 < i11) {
                                        if ((255 & j10) < 128) {
                                            Object obj3 = objArr[(i10 << 3) + i12];
                                            if (!(obj3 instanceof M0.x) || ((M0.x) obj3).h(4)) {
                                            }
                                        }
                                        j10 >>= 8;
                                        i12++;
                                    } else if (i11 == 8) {
                                        if (i10 != length) {
                                            i10++;
                                        }
                                    }
                                }
                            } else if (i10 != length) {
                                i10++;
                            }
                        }
                        ((Pj.c) this.f50842b).e(set);
                    }
                } else {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        for (Object obj4 : set2) {
                            if (!(obj4 instanceof M0.x) || ((M0.x) obj4).h(4)) {
                                ((Pj.c) this.f50842b).e(set);
                            }
                        }
                    }
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C4087a0(Object obj, int i10) {
        this.f50841a = i10;
        this.f50842b = obj;
    }
}
