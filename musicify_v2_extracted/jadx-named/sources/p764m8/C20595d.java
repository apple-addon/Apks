package p764m8;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.FollowsResponse;
import p083Dh.InterfaceC0875g;

/* JADX INFO: renamed from: m8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20595d implements InterfaceC0875g<FollowsResponse, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CollectionItemView f66816a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20596e f66817b;

    public C20595d(C20596e c20596e, CollectionItemView collectionItemView) {
        this.f66817b = c20596e;
        this.f66816a = collectionItemView;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final Boolean mo32311apply(FollowsResponse followsResponse) throws Throwable {
        return Boolean.valueOf(this.f66817b.f66819a.contains(this.f66816a.getId()));
    }
}
