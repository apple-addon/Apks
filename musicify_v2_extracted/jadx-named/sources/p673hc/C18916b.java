package p673hc;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import p524Z6.C8236c;

/* JADX INFO: renamed from: hc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18916b extends C8236c {

    /* JADX INFO: renamed from: a */
    public final CollectionItemView f60750a;

    /* JADX INFO: renamed from: b */
    public final PageModule f60751b;

    public C18916b(CollectionItemView collectionItemView, PageModule pageModule) {
        this.f60750a = collectionItemView;
        this.f60751b = pageModule;
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        if (i10 == 0) {
            return this.f60750a;
        }
        return this.f60751b.getItemAtIndex(i10 - 1);
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f60751b.getItemCount() + 1;
    }
}
