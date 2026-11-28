package p075D9;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.activity.C11760F;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import java.util.Collections;
import p083Dh.InterfaceC0873e;
import p097E9.C1039a;
import p118F9.C1369o;
import p259M6.C3651d;
import p324P9.C4591c;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p465W7.C7422d;
import p753lh.C20390b;

/* JADX INFO: renamed from: D9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0839p extends AbstractC0828e {

    /* JADX INFO: renamed from: c */
    public final String f2826c;

    /* JADX INFO: renamed from: d */
    public final int f2827d;

    /* JADX INFO: renamed from: e */
    public final MediaLibrary.EnumC10501f f2828e;

    /* JADX INFO: renamed from: f */
    public final int f2829f;

    /* JADX INFO: renamed from: g */
    public final boolean f2830g;

    /* JADX INFO: renamed from: h */
    public final BaseContentItem f2831h;

    /* JADX INFO: renamed from: i */
    public boolean f2832i;

    public C0839p(BaseContentItem baseContentItem, MediaLibrary.EnumC10501f enumC10501f, int i10) {
        this.f2830g = false;
        this.f2826c = baseContentItem.getId();
        this.f2828e = enumC10501f;
        this.f2827d = baseContentItem.getContentType();
        this.f2831h = baseContentItem;
        this.f2829f = i10;
        if (!((baseContentItem instanceof BasePlaybackItem) && ((BasePlaybackItem) baseContentItem).getPlaybackEndpointType() == 2) && (baseContentItem.getContentType() != 6 || baseContentItem.getPersistentId() <= 0)) {
            return;
        }
        this.f2830g = true;
        this.f2826c = String.valueOf(baseContentItem.getPersistentId());
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: e */
    public final void mo1480e(InterfaceC0873e<SVMediaError> interfaceC0873e) {
        String str = this.f2826c;
        boolean z10 = this.f2830g;
        int i10 = this.f2827d;
        BaseContentItem baseContentItem = this.f2831h;
        C3651d c3651dM2314k = C1369o.m2314k(str, i10, z10, baseContentItem);
        if (c3651dM2314k != null) {
            c3651dM2314k.f12459a.get().setLikeState(this.f2828e.m15110e());
        }
        ((C10503a) C10503a.m15114d0()).mo15079b(Collections.singletonList(c3651dM2314k), Collections.singletonList(baseContentItem)).m32295j(new C0838o(this, 0), new C11497D0().m15767a());
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: f */
    public final Object mo1481f() {
        return new C1039a(this.f2826c);
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: h */
    public final Object mo1483h() {
        BaseContentItem baseContentItem = this.f2831h;
        baseContentItem.getTitle();
        baseContentItem.getId();
        int i10 = this.f2829f;
        baseContentItem.setLikeState(i10);
        if (i10 == 1) {
            if (this.f2832i) {
                C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.UNDO_FAVORITE, baseContentItem.getContentType()));
            }
            C11954v0 c11954v0 = new C11954v0(baseContentItem.getId(), 1);
            C4873k0 c4873k0 = C11760F.f42404a;
            C4594f.m6896a(new C4591c(c11954v0));
        } else if (i10 == 2) {
            C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.FAVORITE, baseContentItem.getContentType()));
            C11954v0 c11954v1 = new C11954v0(baseContentItem.getId(), 2);
            C4873k0 c4873k1 = C11760F.f42404a;
            C4594f.m6896a(new C4591c(c11954v1));
        } else if (i10 == 3) {
            C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.SUGGEST_LESS, baseContentItem.getContentType()));
            C11954v0 c11954v2 = new C11954v0(baseContentItem.getId(), 3);
            C4873k0 c4873k2 = C11760F.f42404a;
            C4594f.m6896a(new C4591c(c11954v2));
        }
        return new ItemLoveSuccessMLEvent(this.f2826c, this.f2828e);
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: i */
    public final int mo1484i() {
        return 86;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: k */
    public final int mo1486k() {
        return 33;
    }
}
