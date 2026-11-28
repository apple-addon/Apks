package F7;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import p242la.C5328d;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3976c;

    public /* synthetic */ G(Object obj, int i10, Object obj2) {
        this.f3974a = i10;
        this.f3975b = obj;
        this.f3976c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f3974a) {
            case 0:
                ConcurrentHashMap.KeySetView<p398t8.c, Boolean> keySetView = ((x) this.f3975b).f4036k;
                H.a aVar = (H.a) this.f3976c;
                keySetView.remove(aVar);
                com.apple.android.music.download.controller.a.u(aVar);
                break;
            case 1:
                ((InterfaceC7000t0) this.f3976c).setValue(Boolean.FALSE);
                ((PlaylistEditFragment) this.f3975b).onBackPressed();
                break;
            default:
                ((C5328d) this.f3975b).f63897f.invoke((MediaEntity) this.f3976c);
                break;
        }
        return Unit.f62964a;
    }
}
