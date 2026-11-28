package p694ic;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import p163Hd.C1938a;

/* JADX INFO: renamed from: ic.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19138b<T extends StoreResponseViewModel> implements C9165e0.c {

    /* JADX INFO: renamed from: a */
    public final PageRenderEvent f61343a;

    public C19138b(PageRenderEvent pageRenderEvent) {
        this.f61343a = pageRenderEvent;
    }

    @Override // androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
        try {
            return cls.getConstructor(PageRenderEvent.class).newInstance(this.f61343a);
        } catch (Exception e10) {
            throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e10);
        }
    }
}
