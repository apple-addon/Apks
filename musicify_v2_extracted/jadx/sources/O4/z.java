package O4;

import I.C1231c;
import Sb.P1;
import android.net.Uri;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.ui.modal.EnumC4126u0;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p446w0.B3;
import p453w7.i0;
import p507z1.C7031t;
import p507z1.C7033v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14748b;

    public /* synthetic */ z(Object obj, int i10) {
        this.f14747a = i10;
        this.f14748b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = null;
        Object obj2 = this.f14748b;
        switch (this.f14747a) {
            case 0:
                String str = ((E) obj2).f14607a;
                if (str == null) {
                    return null;
                }
                Uri uri = Uri.parse(str);
                kotlin.jvm.internal.l.f(uri, "parse(...)");
                if (uri.getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Uri uri2 = Uri.parse(str);
                kotlin.jvm.internal.l.f(uri2, "parse(...)");
                String fragment = uri2.getFragment();
                StringBuilder sb2 = new StringBuilder();
                kotlin.jvm.internal.l.d(fragment);
                E.a(fragment, arrayList, sb2);
                return new Pair(arrayList, sb2.toString());
            case 1:
                p308oi.l lVar = (p308oi.l) obj2;
                if (lVar != null) {
                    lVar.invoke(P1.Start);
                }
                return Unit.f62964a;
            case 2:
                return Float.valueOf(((Number) ((C1231c) obj2).d()).floatValue());
            case 3:
                return new O1.j(((O1.k) obj2).c());
            case 4:
                int i10 = AlbumPageFragment.f39671k;
                ((AlbumPageFragment) obj2).y1().consumeAutoPlay();
                return Unit.f62964a;
            case 5:
                return (EnumC4126u0) ((p482xh.Q) obj2).b();
            case 6:
                Error error = (Error) obj2;
                return "createProfile(): rejected status=" + (error != null ? error.getStatus() : null) + " code=" + (error != null ? error.getCode() : null) + " detail=" + (error != null ? error.getDetail() : null);
            case 7:
                return B3.f77995a;
            case 8:
                int i11 = i0.f80492a;
                ((p308oi.a) obj2).invoke();
                return Unit.f62964a;
            default:
                ArrayList arrayList2 = ((C7031t) obj2).f86409e;
                if (!arrayList2.isEmpty()) {
                    obj = arrayList2.get(0);
                    float fC = ((C7033v) obj).f86417a.c();
                    int iS = p042bi.o.s(arrayList2);
                    if (1 <= iS) {
                        int i12 = 1;
                        while (true) {
                            Object obj3 = arrayList2.get(i12);
                            float fC2 = ((C7033v) obj3).f86417a.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj = obj3;
                                fC = fC2;
                            }
                            if (i12 != iS) {
                                i12++;
                            }
                        }
                    }
                }
                C7033v c7033v = (C7033v) obj;
                return Float.valueOf(c7033v != null ? c7033v.f86417a.c() : 0.0f);
        }
    }
}
