package p116F7;

import bi.C10080s;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p388Sa.C5778O;
import p389Sb.C6081k0;
import p389Sb.C6164w;
import p408Ta.C6398a0;
import p803oi.InterfaceC21222a;
import p822q0.C21768U;
import p822q0.InterfaceC21738E0;
import p881t8.InterfaceC23302c;
import p970y7.C25298I;
import p984z0.InterfaceC25547Q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: F7.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1343z implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4060a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4061b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4062c;

    public /* synthetic */ C1343z(Object obj, int i10, Object obj2) {
        this.f4060a = i10;
        this.f4061b = obj;
        this.f4062c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f4060a) {
            case 0:
                ConcurrentHashMap.KeySetView<InterfaceC23302c, Boolean> keySetView = ((C1341x) this.f4061b).f4049k;
                C1307A.a aVar = (C1307A.a) this.f4062c;
                keySetView.remove(aVar);
                C12357a.m16325u(aVar);
                return Unit.f64582a;
            case 1:
                ((InterfaceC25623t0) this.f4062c).setValue(Boolean.FALSE);
                ((InterfaceC21222a) this.f4061b).invoke();
                return Unit.f64582a;
            case 2:
                String str = ((C5778O) this.f4061b).f19470a;
                if (str != null) {
                    ((C6164w) this.f4062c).invoke(str);
                }
                return Unit.f64582a;
            case 3:
                String value = ((PlaylistEditViewModel) this.f4061b).getLoadingText().getValue();
                return Boolean.valueOf(C6398a0.m8657d((EnumC11156j) ((InterfaceC25623t0) this.f4062c).getValue()) ? true : !(value == null || value.length() == 0));
            case 4:
                ((C20227d) this.f4061b).f65530e.invoke((MediaEntity) this.f4062c);
                return Unit.f64582a;
            case 5:
                C21768U c21768u = (C21768U) this.f4062c;
                Object obj = c21768u.f70722a;
                InterfaceC21738E0 interfaceC21738E0 = (InterfaceC21738E0) this.f4061b;
                if (!C19981l.m26521c(interfaceC21738E0, obj)) {
                    C10080s.m14407K(c21768u.f70723b, new C6081k0(interfaceC21738E0, 7));
                    InterfaceC25547Q0 interfaceC25547Q0 = c21768u.f70724c;
                    if (interfaceC25547Q0 != null) {
                        interfaceC25547Q0.invalidate();
                    }
                }
                return Unit.f64582a;
            default:
                ((DelegatingCollectionItemView) this.f4061b).getLiveImageUrls().removeObserver((C25298I) this.f4062c);
                return Unit.f64582a;
        }
    }
}
