package F7;

import Sa.O;
import Sb.C2223k0;
import Sb.C2305w;
import Ta.a0;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import p242la.C5328d;
import p331q0.E0;
import p331q0.U;
import p506z0.InterfaceC7000t0;
import p506z0.Q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4048c;

    public /* synthetic */ z(Object obj, int i10, Object obj2) {
        this.f4046a = i10;
        this.f4047b = obj;
        this.f4048c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f4046a) {
            case 0:
                ConcurrentHashMap.KeySetView<p398t8.c, Boolean> keySetView = ((x) this.f4047b).f4036k;
                A.a aVar = (A.a) this.f4048c;
                keySetView.remove(aVar);
                com.apple.android.music.download.controller.a.u(aVar);
                return Unit.f62964a;
            case 1:
                ((InterfaceC7000t0) this.f4048c).setValue(Boolean.FALSE);
                ((p308oi.a) this.f4047b).invoke();
                return Unit.f62964a;
            case 2:
                String str = ((O) this.f4047b).f19223a;
                if (str != null) {
                    ((C2305w) this.f4048c).invoke(str);
                }
                return Unit.f62964a;
            case 3:
                String value = ((PlaylistEditViewModel) this.f4047b).getLoadingText().getValue();
                return Boolean.valueOf(a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) ((InterfaceC7000t0) this.f4048c).getValue()) ? true : !(value == null || value.length() == 0));
            case 4:
                ((C5328d) this.f4047b).f63896e.invoke((MediaEntity) this.f4048c);
                return Unit.f62964a;
            case 5:
                U u9 = (U) this.f4048c;
                Object obj = u9.f69025a;
                E0 e10 = (E0) this.f4047b;
                if (!kotlin.jvm.internal.l.c(e10, obj)) {
                    p042bi.s.K(u9.f69026b, new C2223k0(e10, 7));
                    Q0 q2 = u9.f69027c;
                    if (q2 != null) {
                        q2.invalidate();
                    }
                }
                return Unit.f62964a;
            default:
                ((DelegatingCollectionItemView) this.f4047b).getLiveImageUrls().removeObserver((p493y7.I) this.f4048c);
                return Unit.f62964a;
        }
    }
}
