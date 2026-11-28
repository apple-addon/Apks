package p670h9;

import android.util.Pair;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: h9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18890e implements InterfaceC0873e<C10530b<CollectionItemView>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18889d.a f60668a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivity f60669b;

    public C18890e(C18889d.a aVar, BaseActivity baseActivity) {
        this.f60668a = aVar;
        this.f60669b = baseActivity;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(C10530b<CollectionItemView> c10530b) throws Throwable {
        C10530b<CollectionItemView> c10530b2 = c10530b;
        boolean zM15175b = c10530b2.m15175b();
        C18889d.a aVar = this.f60668a;
        if (zM15175b) {
            aVar.accept(Boolean.FALSE);
            return;
        }
        CollectionItemView collectionItemViewM15174a = c10530b2.m15174a();
        C11931r.m16058h0(collectionItemViewM15174a);
        C13606L0.m17246u(collectionItemViewM15174a, this.f60669b, new Pair[0]);
        aVar.accept(Boolean.TRUE);
    }
}
