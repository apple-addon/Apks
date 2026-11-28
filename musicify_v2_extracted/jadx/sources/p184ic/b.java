package p184ic;

import Hd.a;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T extends StoreResponseViewModel> implements e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PageRenderEvent f59775a;

    public b(PageRenderEvent pageRenderEvent) {
        this.f59775a = pageRenderEvent;
    }

    @Override // androidx.lifecycle.e0.c
    public final <T extends b0> T a(Class<T> cls) {
        try {
            return cls.getConstructor(PageRenderEvent.class).newInstance(this.f59775a);
        } catch (Exception e10) {
            throw new RuntimeException(a.c(cls, "Cannot create an instance of "), e10);
        }
    }
}
