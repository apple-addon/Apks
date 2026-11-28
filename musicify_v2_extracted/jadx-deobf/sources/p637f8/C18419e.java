package p637f8;

import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.model.CollectionItemView;
import p524Z6.C8237d;
import p524Z6.InterfaceC8239f;
import p638f9.C18428g;

/* JADX INFO: renamed from: f8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18419e extends C18415a {

    /* JADX INFO: renamed from: e */
    public C18428g f59551e;

    public C18419e(C8237d c8237d, SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager, InterfaceC11571R0 interfaceC11571R0) {
        super(c8237d, spaceItemDecorationGridLayoutManager, interfaceC11571R0);
        this.f59551e = null;
    }

    @Override // p637f8.C18415a, p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: a */
    public final void mo8623a(int i10, int i11) {
        this.f59542c.f33741a.m13545e(i10, i11);
    }

    @Override // p637f8.C18415a, p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: b */
    public final void mo8624b(int i10, int i11) {
        this.f59542c.m13535i(i10, i11);
    }

    @Override // p637f8.C18415a, p637f8.InterfaceC18421g
    /* JADX INFO: renamed from: g */
    public final void mo24572g(InterfaceC8239f interfaceC8239f, boolean z10) {
        super.mo24572g(interfaceC8239f, z10);
        this.f59551e = (C18428g) interfaceC8239f;
    }

    @Override // p637f8.C18415a, com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: k */
    public final void mo15850k(int i10, CollectionItemView collectionItemView) {
        if (i10 != -1) {
            this.f59551e.removeItemAt(i10);
            mo24572g(this.f59551e, true);
        }
    }

    @Override // p637f8.C18415a, com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: o */
    public final void mo15473o(int i10, CollectionItemView collectionItemView) {
        this.f59551e.mo16047k(i10, collectionItemView);
        this.f59542c.m13534h(i10);
    }
}
